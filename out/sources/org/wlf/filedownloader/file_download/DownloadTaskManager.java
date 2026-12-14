package org.wlf.filedownloader.file_download;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.wlf.filedownloader.DownloadConfiguration;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.DownloadStatusConfiguration;
import org.wlf.filedownloader.FileDownloadConfiguration;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_download.base.DownloadRecorder;
import org.wlf.filedownloader.file_download.base.DownloadTask;
import org.wlf.filedownloader.file_download.base.HttpFailReason;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.file_download.base.OnTaskRunFinishListener;
import org.wlf.filedownloader.file_download.base.Pauseable;
import org.wlf.filedownloader.listener.OnDetectBigUrlFileListener;
import org.wlf.filedownloader.listener.OnDetectUrlFileListener;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.DownloadFileUtil;
import org.wlf.filedownloader.util.UrlUtil;
import org.wlf.filedownloader.util.WLF_FileUtil;

/* JADX INFO: loaded from: classes8.dex */
public class DownloadTaskManager implements Pauseable {
    private static final String TAG = "DownloadTaskManager";
    private FileDownloadConfiguration mConfiguration;
    private DownloadRecorder mDownloadRecorder;

    @NonNull
    private Map<String, DownloadTask> mRunningDownloadTaskMap = new ConcurrentHashMap();

    @NonNull
    private final Object mDownloadTaskLock = new Object();
    private DetectUrlFileCacher mDetectUrlFileCacher = new DetectUrlFileCacher();
    private DownloadStatusObserver mDownloadStatusObserver = new DownloadStatusObserver();

    public interface OnReleaseListener {
        void onReleased();
    }

    public DownloadTaskManager(FileDownloadConfiguration fileDownloadConfiguration, DownloadRecorder downloadRecorder) {
        this.mConfiguration = fileDownloadConfiguration;
        this.mDownloadRecorder = downloadRecorder;
    }

    private void addAndRunDetectUrlFileTask(String str, boolean z6, OnDetectBigUrlFileListener onDetectBigUrlFileListener, @Nullable DownloadConfiguration downloadConfiguration) {
        OnDetectUrlFileListener.DetectUrlFileFailReason detectUrlFileFailReason = !UrlUtil.isUrl(str) ? new OnDetectUrlFileListener.DetectUrlFileFailReason(str, "url illegal !", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_URL_ILLEGAL) : null;
        if (detectUrlFileFailReason == null && !isOpenNetWork(this.mConfiguration.getContext())) {
            detectUrlFileFailReason = new OnDetectUrlFileListener.DetectUrlFileFailReason(str, "network not available !", HttpFailReason.TYPE_NETWORK_DENIED);
        }
        if (detectUrlFileFailReason != null) {
            notifyDetectUrlFileFailed(str, detectUrlFileFailReason, onDetectBigUrlFileListener);
            return;
        }
        DetectUrlFileTask detectUrlFileTask = new DetectUrlFileTask(str, this.mConfiguration.getFileDownloadDir(), this.mDetectUrlFileCacher, this.mDownloadRecorder);
        detectUrlFileTask.setOnDetectBigUrlFileListener(onDetectBigUrlFileListener);
        detectUrlFileTask.setCloseConnectionEngine(this.mConfiguration.getFileOperationEngine());
        detectUrlFileTask.setConnectTimeout(this.mConfiguration.getConnectTimeout());
        if (downloadConfiguration != null) {
            detectUrlFileTask.setRequestMethod(downloadConfiguration.getRequestMethod(str));
            detectUrlFileTask.setHeaders(downloadConfiguration.getHeaders(str));
        }
        if (z6) {
            detectUrlFileTask.enableForceDetect();
        }
        this.mConfiguration.getFileDetectEngine().execute(detectUrlFileTask);
    }

    private void addAndRunDownloadTask(@NonNull String str, @NonNull DownloadFileInfo downloadFileInfo, @Nullable DownloadConfiguration downloadConfiguration) {
        Map<String, String> headers = null;
        OnFileDownloadStatusListener.OnFileDownloadStatusFailReason onFileDownloadStatusFailReason = !UrlUtil.isUrl(str) ? new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, "url illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_URL_ILLEGAL) : null;
        if (onFileDownloadStatusFailReason == null && !isOpenNetWork(this.mConfiguration.getContext())) {
            onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, "network not available !", HttpFailReason.TYPE_NETWORK_DENIED);
        }
        if (onFileDownloadStatusFailReason == null) {
            if (!DownloadFileUtil.isLegal(downloadFileInfo)) {
                onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, "the download file does not exist or illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR);
            }
            if (onFileDownloadStatusFailReason == null && TextUtils.isEmpty(str)) {
                onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, "the download file does not exist or illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR);
            }
        }
        if (onFileDownloadStatusFailReason == null && downloadFileInfo.getDownloadedSizeLong() > downloadFileInfo.getFileSizeLong()) {
            onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, "download size illegal, please delete or re-download !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR);
        }
        if (onFileDownloadStatusFailReason != null) {
            notifyDownloadStatusFailed(str, onFileDownloadStatusFailReason, downloadFileInfo != null);
            return;
        }
        synchronized (this.mDownloadTaskLock) {
            try {
                DownloadTask downloadTask = this.mRunningDownloadTaskMap.get(str);
                if (downloadTask != null) {
                    Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
                    WLFLog.d(TAG, "mRunningDownloadTaskMap，忽略1：" + str + "，old task：" + downloadTask.hashCode() + "，线程数：" + allStackTraces.size());
                    return;
                }
                int retryDownloadTimes = this.mConfiguration.getRetryDownloadTimes();
                int connectTimeout = this.mConfiguration.getConnectTimeout();
                String str2 = "GET";
                if (downloadConfiguration != null) {
                    int retryDownloadTimes2 = downloadConfiguration.getRetryDownloadTimes(str);
                    if (retryDownloadTimes2 != 0) {
                        retryDownloadTimes = retryDownloadTimes2;
                    }
                    int connectTimeout2 = downloadConfiguration.getConnectTimeout(str);
                    if (connectTimeout2 != 15000) {
                        connectTimeout = connectTimeout2;
                    }
                    String requestMethod = downloadConfiguration.getRequestMethod(str);
                    if (TextUtils.isEmpty(requestMethod)) {
                        requestMethod = "GET";
                    }
                    str2 = TextUtils.isEmpty(requestMethod) ? "GET" : requestMethod;
                    headers = downloadConfiguration.getHeaders(str);
                }
                final RetryableDownloadTaskImpl retryableDownloadTaskImpl = new RetryableDownloadTaskImpl(FileDownloadTaskParam.createByDownloadFile(downloadFileInfo, str2, headers), this.mDownloadRecorder, this.mDownloadStatusObserver);
                retryableDownloadTaskImpl.setCloseConnectionEngine(this.mConfiguration.getFileOperationEngine());
                retryableDownloadTaskImpl.setRetryDownloadTimes(retryDownloadTimes);
                retryableDownloadTaskImpl.setConnectTimeout(connectTimeout);
                retryableDownloadTaskImpl.setOnTaskRunFinishListener(new OnTaskRunFinishListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.2
                    @Override // org.wlf.filedownloader.file_download.base.OnTaskRunFinishListener
                    public void onTaskRunFinish() {
                        synchronized (DownloadTaskManager.this.mDownloadTaskLock) {
                            DownloadTaskManager.this.mRunningDownloadTaskMap.remove(retryableDownloadTaskImpl.getUrl());
                            Map<Thread, StackTraceElement[]> allStackTraces2 = Thread.getAllStackTraces();
                            WLFLog.e(DownloadTaskManager.TAG, "mRunningDownloadTaskMap，--移除--：" + retryableDownloadTaskImpl.getUrl() + "，task：" + retryableDownloadTaskImpl.hashCode() + "，线程数：" + allStackTraces2.size());
                        }
                    }
                });
                synchronized (this.mDownloadTaskLock) {
                    try {
                        DownloadTask downloadTask2 = this.mRunningDownloadTaskMap.get(retryableDownloadTaskImpl.getUrl());
                        if (downloadTask2 != null) {
                            Map<Thread, StackTraceElement[]> allStackTraces2 = Thread.getAllStackTraces();
                            WLFLog.d(TAG, "mRunningDownloadTaskMap，忽略2：" + retryableDownloadTaskImpl.getUrl() + "，old task：" + downloadTask2.hashCode() + "，线程数：" + allStackTraces2.size());
                            return;
                        }
                        this.mRunningDownloadTaskMap.put(retryableDownloadTaskImpl.getUrl(), retryableDownloadTaskImpl);
                        Map<Thread, StackTraceElement[]> allStackTraces3 = Thread.getAllStackTraces();
                        WLFLog.d(TAG, "mRunningDownloadTaskMap，--增加--：" + retryableDownloadTaskImpl.getUrl() + "，task：" + retryableDownloadTaskImpl.hashCode() + "，线程数：" + allStackTraces3.size());
                        this.mConfiguration.getFileDownloadEngine().execute(retryableDownloadTaskImpl);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private int checkFileName(String str) {
        return checkFileNameInternal(str, 0);
    }

    private int checkFileNameInternal(String str, int i7) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i7 > 0 ? Integer.valueOf(i7) : "");
        String string = sb.toString();
        if (!TextUtils.isEmpty(string)) {
            List<DownloadFileInfo> downloadFiles = this.mDownloadRecorder.getDownloadFiles();
            if (!CollectionUtil.isEmpty(downloadFiles)) {
                for (DownloadFileInfo downloadFileInfo : downloadFiles) {
                    if (downloadFileInfo != null && string.equals(downloadFileInfo.getFilePath())) {
                        return checkFileNameInternal(str, i7 + 1);
                    }
                }
            }
        }
        return i7;
    }

    private void createAndStartByDetectUrlFile(@NonNull String str, @NonNull DetectUrlFileInfo detectUrlFileInfo, DownloadConfiguration downloadConfiguration) {
        OnFileDownloadStatusListener.OnFileDownloadStatusFailReason onFileDownloadStatusFailReason = !DownloadFileUtil.isLegal(detectUrlFileInfo) ? new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, "detect file does not exist, please use detect(String,OnDetectBigUrlFileListener) first !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_FILE_NOT_DETECT) : null;
        if (onFileDownloadStatusFailReason != null) {
            notifyDownloadStatusFailed(str, onFileDownloadStatusFailReason, getDownloadFile(str) != null);
            return;
        }
        DownloadFileInfo downloadFileInfoCreateDownloadFileInfo = this.mDownloadRecorder.createDownloadFileInfo(detectUrlFileInfo);
        if (DownloadFileUtil.isLegal(downloadFileInfoCreateDownloadFileInfo)) {
            removeDetectUrlFile(detectUrlFileInfo.getUrl());
        }
        if (downloadFileInfoCreateDownloadFileInfo != null) {
            startInternal(str, downloadFileInfoCreateDownloadFileInfo, downloadConfiguration);
        }
    }

    private void detectInternal(String str, boolean z6, OnDetectBigUrlFileListener onDetectBigUrlFileListener, DownloadConfiguration downloadConfiguration) {
        addAndRunDetectUrlFileTask(str, z6, onDetectBigUrlFileListener, downloadConfiguration);
    }

    private static int getConnectionType(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return 0;
        }
        if (networkCapabilities.hasTransport(1)) {
            return 2;
        }
        if (networkCapabilities.hasTransport(0)) {
            return 1;
        }
        return networkCapabilities.hasTransport(4) ? 3 : 0;
    }

    @Nullable
    private DetectUrlFileInfo getDetectUrlFile(String str) {
        return this.mDetectUrlFileCacher.getDetectUrlFile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public DownloadFileInfo getDownloadFile(String str) {
        return this.mDownloadRecorder.getDownloadFile(str);
    }

    @Nullable
    private DownloadFileInfo getDownloadFileBySavePath(String str) {
        return this.mDownloadRecorder.getDownloadFileBySavePath(str);
    }

    @Nullable
    private DownloadTask getRunningDownloadTask(String str) {
        return getRunningDownloadTask(str, false);
    }

    private static boolean isOpenNetWork(@NonNull Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return getConnectionType(context) > 0;
        }
        return networkCapabilities.hasCapability(16);
    }

    private void notifyDetectUrlFileFailed(String str, OnDetectBigUrlFileListener.DetectBigUrlFileFailReason detectBigUrlFileFailReason, OnDetectBigUrlFileListener onDetectBigUrlFileListener) {
        WLFLog.d(TAG, "探测文件失败，url：" + str);
        OnDetectBigUrlFileListener.MainThreadHelper.onDetectUrlFileFailed(str, detectBigUrlFileFailReason, onDetectBigUrlFileListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean notifyDownloadStatusFailed(@NonNull final String str, @Nullable final OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason, final boolean z6) {
        if (!isDownloading(str)) {
            return notifyDownloadStatusFailedInternal(str, fileDownloadStatusFailReason, z6);
        }
        pause(str, new OnStopFileDownloadTaskListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.3
            @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
            public void onStopFileDownloadTaskFailed(@NonNull String str2, OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason) {
                OnFileDownloadStatusListener.FileDownloadStatusFailReason onFileDownloadStatusFailReason = fileDownloadStatusFailReason;
                if (onFileDownloadStatusFailReason == null) {
                    onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, stopDownloadFileTaskFailReason);
                }
                DownloadTaskManager.this.notifyDownloadStatusFailedInternal(str2, onFileDownloadStatusFailReason, z6);
            }

            @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
            public void onStopFileDownloadTaskSucceed(String str2) {
                DownloadTaskManager.this.notifyDownloadStatusFailedInternal(str, fileDownloadStatusFailReason, z6);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean notifyDownloadStatusFailedInternal(@NonNull String str, OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason, boolean z6) {
        if (!z6) {
            this.mDownloadStatusObserver.onFileDownloadStatusFailed(str, getDownloadFile(str), fileDownloadStatusFailReason);
            return true;
        }
        try {
            this.mDownloadRecorder.recordStatus(str, 7, 0);
            this.mDownloadStatusObserver.onFileDownloadStatusFailed(str, getDownloadFile(str), fileDownloadStatusFailReason);
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyReleased(@Nullable OnReleaseListener onReleaseListener) {
        this.mDetectUrlFileCacher.release();
        this.mDownloadStatusObserver.release();
        if (onReleaseListener != null) {
            onReleaseListener.onReleased();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyStopDownloadTaskFailed(String str, OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason, @Nullable OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        if (onStopFileDownloadTaskListener != null) {
            onStopFileDownloadTaskListener.onStopFileDownloadTaskFailed(str, stopDownloadFileTaskFailReason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyStopDownloadTaskSucceed(String str, @Nullable OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        if (onStopFileDownloadTaskListener != null) {
            onStopFileDownloadTaskListener.onStopFileDownloadTaskSucceed(str);
        }
    }

    private void pauseInternal(final String str, final OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        DownloadTask runningDownloadTask = getRunningDownloadTask(str);
        String str2 = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("pauseInternal fileDownloadTask是否已经停止：");
        sb.append(runningDownloadTask == null || runningDownloadTask.isStopped());
        sb.append(",url：");
        sb.append(str);
        WLFLog.d(str2, sb.toString());
        if (runningDownloadTask != null && !runningDownloadTask.isStopped()) {
            runningDownloadTask.setOnStopFileDownloadTaskListener(new OnStopFileDownloadTaskListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.6
                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskFailed(String str3, @NonNull OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason) {
                    WLFLog.d(DownloadTaskManager.TAG, "pauseInternal 暂停失败，url：" + str + ",failReason:" + stopDownloadFileTaskFailReason.getType());
                    DownloadTaskManager.this.notifyStopDownloadTaskFailed(str, stopDownloadFileTaskFailReason, onStopFileDownloadTaskListener);
                }

                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskSucceed(String str3) {
                    WLFLog.d(DownloadTaskManager.TAG, "pauseInternal 暂停成功，url：" + str);
                    DownloadTaskManager.this.notifyStopDownloadTaskSucceed(str, onStopFileDownloadTaskListener);
                }
            });
            runningDownloadTask.stop();
            return;
        }
        OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason = new OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason(str, "the download task has been paused !", OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason.TYPE_TASK_HAS_BEEN_STOPPED);
        WLFLog.d(str2, "pauseInternal 任务已经被暂停，url：" + str + ",failReason:" + stopDownloadFileTaskFailReason.getType());
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (downloadFile != null && DownloadFileUtil.isDownloadingStatus(downloadFile)) {
            try {
                this.mDownloadRecorder.recordStatus(str, 6, 0);
            } catch (Exception e7) {
                WLFLog.e(TAG, e7);
            }
        }
        notifyStopDownloadTaskFailed(str, stopDownloadFileTaskFailReason, onStopFileDownloadTaskListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reStartInternal(@NonNull final String str, final boolean z6, final DownloadConfiguration downloadConfiguration) {
        if (!UrlUtil.isUrl(str)) {
            notifyDownloadStatusFailed(str, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, "url illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_URL_ILLEGAL), getDownloadFile(str) != null);
            return;
        }
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (!DownloadFileUtil.isLegal(downloadFile)) {
            start(str, downloadConfiguration);
            return;
        }
        final String fileName = downloadFile.getFileName();
        final String fileDir = downloadFile.getFileDir();
        detectInternal(str, true, new OnDetectBigUrlFileListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.7
            @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
            public void onDetectNewDownloadFile(String str2, String str3, String str4, long j7) {
                try {
                    DownloadTaskManager.this.mDownloadRecorder.resetDownloadFile(str, z6);
                    DownloadTaskManager.this.createAndStart(str, fileDir, fileName, downloadConfiguration);
                } catch (Exception e7) {
                    WLFLog.e(DownloadTaskManager.TAG, e7);
                    OnFileDownloadStatusListener.OnFileDownloadStatusFailReason onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, e7);
                    DownloadTaskManager downloadTaskManager = DownloadTaskManager.this;
                    String str5 = str;
                    downloadTaskManager.notifyDownloadStatusFailed(str5, onFileDownloadStatusFailReason, downloadTaskManager.getDownloadFile(str5) != null);
                }
            }

            @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
            public void onDetectUrlFileExist(@NonNull String str2) {
                try {
                    DownloadTaskManager.this.mDownloadRecorder.resetDownloadFile(str, z6);
                    DownloadTaskManager.this.start(str2, downloadConfiguration);
                } catch (Exception e7) {
                    WLFLog.e(DownloadTaskManager.TAG, e7);
                    OnFileDownloadStatusListener.OnFileDownloadStatusFailReason onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, e7);
                    DownloadTaskManager downloadTaskManager = DownloadTaskManager.this;
                    String str3 = str;
                    downloadTaskManager.notifyDownloadStatusFailed(str3, onFileDownloadStatusFailReason, downloadTaskManager.getDownloadFile(str3) != null);
                }
            }

            @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
            public void onDetectUrlFileFailed(String str2, OnDetectBigUrlFileListener.DetectBigUrlFileFailReason detectBigUrlFileFailReason) {
                DownloadTaskManager.this.notifyDownloadStatusFailed(str, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, detectBigUrlFileFailReason), DownloadTaskManager.this.getDownloadFile(str) != null);
            }
        }, downloadConfiguration);
    }

    private void removeDetectUrlFile(String str) {
        this.mDetectUrlFileCacher.removeDetectUrlFile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startInternal(@NonNull String str, @NonNull DownloadFileInfo downloadFileInfo, DownloadConfiguration downloadConfiguration) {
        addAndRunDownloadTask(str, downloadFileInfo, downloadConfiguration);
    }

    public void createAndStart(@NonNull String str, @NonNull String str2, String str3, DownloadConfiguration downloadConfiguration) {
        DetectUrlFileInfo detectUrlFile = getDetectUrlFile(str);
        if (detectUrlFile != null) {
            if (WLF_FileUtil.isFilePath(str2)) {
                detectUrlFile.setFileDir(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                detectUrlFile.setFileName(str3);
            }
            int iCheckFileName = checkFileName(detectUrlFile.getFilePath());
            if (iCheckFileName > 0) {
                detectUrlFile.setFileName(detectUrlFile.getFileName() + iCheckFileName);
            }
        }
        if (detectUrlFile != null) {
            createAndStartByDetectUrlFile(str, detectUrlFile, downloadConfiguration);
        }
    }

    @Deprecated
    public void detect(final String str, @Nullable final OnDetectUrlFileListener onDetectUrlFileListener, DownloadConfiguration downloadConfiguration) {
        detect(str, new OnDetectBigUrlFileListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.4
            @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
            public void onDetectNewDownloadFile(String str2, String str3, String str4, long j7) {
                OnDetectUrlFileListener onDetectUrlFileListener2 = onDetectUrlFileListener;
                if (onDetectUrlFileListener2 != null) {
                    onDetectUrlFileListener2.onDetectNewDownloadFile(str, str3, str4, (int) j7);
                }
            }

            @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
            public void onDetectUrlFileExist(String str2) {
                OnDetectUrlFileListener onDetectUrlFileListener2 = onDetectUrlFileListener;
                if (onDetectUrlFileListener2 != null) {
                    onDetectUrlFileListener2.onDetectUrlFileExist(str);
                }
            }

            @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
            public void onDetectUrlFileFailed(String str2, OnDetectBigUrlFileListener.DetectBigUrlFileFailReason detectBigUrlFileFailReason) {
                OnDetectUrlFileListener onDetectUrlFileListener2 = onDetectUrlFileListener;
                if (onDetectUrlFileListener2 != null) {
                    onDetectUrlFileListener2.onDetectUrlFileFailed(str, new OnDetectUrlFileListener.DetectUrlFileFailReason(str, detectBigUrlFileFailReason));
                }
            }
        }, downloadConfiguration);
    }

    @Override // org.wlf.filedownloader.file_download.base.Pauseable
    public boolean isDownloading(String str) {
        return getRunningDownloadTask(str) != null;
    }

    @Override // org.wlf.filedownloader.file_download.base.Pauseable
    public void pause(String str, OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        pauseInternal(str, onStopFileDownloadTaskListener);
    }

    public void pauseAll(OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        pause(new ArrayList(this.mRunningDownloadTaskMap.keySet()), onStopFileDownloadTaskListener);
    }

    public void reStart(@NonNull final String str, final DownloadConfiguration downloadConfiguration) {
        if (isDownloading(str)) {
            pause(str, new OnStopFileDownloadTaskListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.8
                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskFailed(String str2, @Nullable OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason) {
                    if (stopDownloadFileTaskFailReason != null && OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason.TYPE_TASK_HAS_BEEN_STOPPED.equals(stopDownloadFileTaskFailReason.getType())) {
                        DownloadTaskManager.this.reStartInternal(str, true, downloadConfiguration);
                        return;
                    }
                    DownloadTaskManager downloadTaskManager = DownloadTaskManager.this;
                    String str3 = str;
                    downloadTaskManager.notifyDownloadStatusFailed(str3, stopDownloadFileTaskFailReason, downloadTaskManager.getDownloadFile(str3) != null);
                }

                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskSucceed(String str2) {
                    DownloadTaskManager.this.reStartInternal(str, true, downloadConfiguration);
                }
            });
        } else {
            reStartInternal(str, true, downloadConfiguration);
        }
    }

    public void registerDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener, DownloadStatusConfiguration downloadStatusConfiguration) {
        this.mDownloadStatusObserver.addOnFileDownloadStatusListener(onFileDownloadStatusListener, downloadStatusConfiguration);
    }

    public void release(final OnReleaseListener onReleaseListener) {
        final Set<String> setKeySet = this.mRunningDownloadTaskMap.keySet();
        pause(new ArrayList(setKeySet), new OnStopFileDownloadTaskListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.1

            @NonNull
            private List<String> mSucceed = new ArrayList();

            @NonNull
            private List<String> mFailed = new ArrayList();
            private boolean mIsNotify = false;

            @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
            public void onStopFileDownloadTaskFailed(String str, OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason) {
                this.mFailed.add(str);
                if (setKeySet.size() != this.mSucceed.size() + this.mFailed.size() || this.mIsNotify) {
                    return;
                }
                DownloadTaskManager.this.notifyReleased(onReleaseListener);
                this.mIsNotify = true;
            }

            @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
            public void onStopFileDownloadTaskSucceed(String str) {
                this.mSucceed.add(str);
                if (setKeySet.size() != this.mSucceed.size() + this.mFailed.size() || this.mIsNotify) {
                    return;
                }
                DownloadTaskManager.this.notifyReleased(onReleaseListener);
                this.mIsNotify = true;
            }
        });
    }

    public void start(@NonNull final String str, String str2, final DownloadConfiguration downloadConfiguration) {
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (!TextUtils.isEmpty(str2) && downloadFile == null) {
            downloadFile = getDownloadFileBySavePath(str2);
        }
        if (downloadFile != null) {
            String url = downloadFile.getUrl();
            downloadFile.setmUrl(str);
            this.mDownloadRecorder.updateDownloadFileInfo(url, downloadFile);
            startInternal(str, downloadFile, downloadConfiguration);
            return;
        }
        DetectUrlFileInfo detectUrlFile = getDetectUrlFile(str);
        if (detectUrlFile != null) {
            createAndStartByDetectUrlFile(str, detectUrlFile, downloadConfiguration);
        } else {
            detect(str, new OnDetectBigUrlFileListener() { // from class: org.wlf.filedownloader.file_download.DownloadTaskManager.5
                @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
                public void onDetectNewDownloadFile(String str3, String str4, @NonNull String str5, long j7) {
                    DownloadTaskManager.this.createAndStart(str, str5, str4, downloadConfiguration);
                }

                @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
                public void onDetectUrlFileExist(String str3) {
                    DownloadFileInfo downloadFile2 = DownloadTaskManager.this.getDownloadFile(str);
                    if (downloadFile2 != null) {
                        DownloadTaskManager.this.startInternal(str, downloadFile2, downloadConfiguration);
                    }
                }

                @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
                public void onDetectUrlFileFailed(String str3, OnDetectBigUrlFileListener.DetectBigUrlFileFailReason detectBigUrlFileFailReason) {
                    DownloadTaskManager.this.notifyDownloadStatusFailed(str, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(str, detectBigUrlFileFailReason), false);
                }
            }, downloadConfiguration);
        }
    }

    public void unregisterDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener) {
        this.mDownloadStatusObserver.removeOnFileDownloadStatusListener(onFileDownloadStatusListener);
    }

    private DownloadTask getRunningDownloadTask(String str, boolean z6) {
        DownloadTask downloadTask;
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (!DownloadFileUtil.isLegal(downloadFile)) {
            return this.mRunningDownloadTaskMap.get(str);
        }
        if (!DownloadFileUtil.isDownloadingStatus(downloadFile) || (downloadTask = this.mRunningDownloadTaskMap.get(str)) == null) {
            return null;
        }
        if (z6 || !downloadTask.isStopped()) {
            return downloadTask;
        }
        return null;
    }

    public void detect(String str, OnDetectBigUrlFileListener onDetectBigUrlFileListener, DownloadConfiguration downloadConfiguration) {
        detectInternal(str, false, onDetectBigUrlFileListener, downloadConfiguration);
    }

    public void pause(@NonNull List<String> list, OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            pause(it.next(), onStopFileDownloadTaskListener);
        }
    }

    public void reStart(@NonNull List<String> list, DownloadConfiguration downloadConfiguration) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            reStart(it.next(), downloadConfiguration);
        }
    }

    public void start(@NonNull String str, DownloadConfiguration downloadConfiguration) {
        start(str, null, downloadConfiguration);
    }

    public void start(@NonNull List<String> list, DownloadConfiguration downloadConfiguration) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            start(it.next(), downloadConfiguration);
        }
    }
}
