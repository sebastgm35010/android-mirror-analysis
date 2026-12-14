package org.wlf.filedownloader.file_download;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.FailReason;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_download.base.DownloadRecorder;
import org.wlf.filedownloader.file_download.base.DownloadTask;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.file_download.base.OnTaskRunFinishListener;
import org.wlf.filedownloader.file_download.file_saver.FileSaver;
import org.wlf.filedownloader.file_download.http_downloader.ContentLengthInputStream;
import org.wlf.filedownloader.file_download.http_downloader.HttpDownloader;
import org.wlf.filedownloader.file_download.http_downloader.Range;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;
import org.wlf.filedownloader.util.DownloadFileUtil;
import org.wlf.filedownloader.util.UrlUtil;
import org.wlf.filedownloader.util.WLF_FileUtil;

/* JADX INFO: loaded from: classes8.dex */
class DownloadTaskImpl implements DownloadTask, HttpDownloader.OnHttpDownloadListener, FileSaver.OnFileSaveListener, HttpDownloader.OnRangeChangeListener {
    private static final String TAG = "DownloadTaskImpl";
    private ExecutorService mCloseConnectionEngine;
    private Thread mCurrentTaskThread;
    private DownloadRecorder mDownloadRecorder;
    private HttpDownloader mDownloader;

    @Nullable
    private FinishState mFinishState;
    private OnFileDownloadStatusListener mOnFileDownloadStatusListener;

    @Nullable
    private OnStopFileDownloadTaskListener mOnStopFileDownloadTaskListener;
    private OnTaskRunFinishListener mOnTaskRunFinishListener;
    private FileSaver mSaver;
    private FileDownloadTaskParam mTaskParamInfo;
    private boolean mIsTaskStop = false;
    private boolean mIsRunning = false;
    private long mLastDownloadingTime = -1;

    @NonNull
    private AtomicBoolean mIsNotifyTaskFinish = new AtomicBoolean(false);
    private int mConnectTimeout = 15000;

    public DownloadTaskImpl(FileDownloadTaskParam fileDownloadTaskParam, DownloadRecorder downloadRecorder, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        this.mTaskParamInfo = fileDownloadTaskParam;
        init();
        this.mDownloadRecorder = downloadRecorder;
        this.mOnFileDownloadStatusListener = onFileDownloadStatusListener;
        if (!checkTaskCanExecute()) {
            stop();
            notifyTaskFinish();
            return;
        }
        if (!notifyStatusWaiting()) {
            stop();
            notifyTaskFinish();
            return;
        }
        FileSaver fileSaver = this.mSaver;
        if (fileSaver == null || fileSaver.isStopped()) {
            stop();
            notifyTaskFinish();
        } else if (this.mIsTaskStop) {
            stopInternalImpl();
            notifyTaskFinish();
        }
    }

    private boolean checkTaskCanExecute() {
        DownloadFileInfo downloadFile;
        String url = getUrl();
        OnFileDownloadStatusListener.OnFileDownloadStatusFailReason onFileDownloadStatusFailReason = this.mTaskParamInfo == null ? new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "init param is null pointer !", FailReason.TYPE_NULL_POINTER) : null;
        if (onFileDownloadStatusFailReason == null && !UrlUtil.isUrl(url)) {
            onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "url illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_URL_ILLEGAL);
        }
        if (onFileDownloadStatusFailReason == null && !WLF_FileUtil.isFilePath(this.mTaskParamInfo.getFilePath())) {
            onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "saveDir illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_FILE_SAVE_PATH_ILLEGAL);
        }
        if (onFileDownloadStatusFailReason == null && (!WLF_FileUtil.canWrite(this.mTaskParamInfo.getTempFilePath()) || !WLF_FileUtil.canWrite(this.mTaskParamInfo.getFilePath()))) {
            onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "savePath can not write !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_STORAGE_SPACE_CAN_NOT_WRITE);
        }
        if (onFileDownloadStatusFailReason == null && (downloadFile = getDownloadFile()) != null) {
            if (downloadFile.getStatus() == 5) {
                this.mFinishState = new FinishState(5);
                return false;
            }
            if (downloadFile.getDownloadedSizeLong() == downloadFile.getFileSizeLong() && DownloadFileUtil.tryToRenameTempFileToSaveFile(downloadFile)) {
                this.mFinishState = new FinishState(5);
                return false;
            }
        }
        if (onFileDownloadStatusFailReason == null) {
            try {
                String absolutePath = new File(this.mTaskParamInfo.getFilePath()).getParentFile().getAbsolutePath();
                if (WLF_FileUtil.isFilePath(absolutePath)) {
                    long availableSpace = WLF_FileUtil.getAvailableSpace(absolutePath);
                    long fileTotalSize = this.mTaskParamInfo.getFileTotalSize() - this.mTaskParamInfo.getStartPosInTotal();
                    if (availableSpace == -1 || fileTotalSize > availableSpace) {
                        onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "storage space is full or storage can not write !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_STORAGE_SPACE_IS_FULL);
                    }
                } else {
                    onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "file save path illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_FILE_SAVE_PATH_ILLEGAL);
                }
            } catch (Exception e7) {
                WLFLog.e(TAG, e7);
                onFileDownloadStatusFailReason = new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, e7);
            }
        }
        if (onFileDownloadStatusFailReason == null) {
            return true;
        }
        this.mFinishState = new FinishState(7, onFileDownloadStatusFailReason);
        return false;
    }

    private DownloadFileInfo getDownloadFile() {
        DownloadRecorder downloadRecorder = this.mDownloadRecorder;
        if (downloadRecorder == null) {
            return null;
        }
        return downloadRecorder.getDownloadFile(getUrl());
    }

    private DownloadFileInfo getDownloadFileBySavePath() {
        DownloadRecorder downloadRecorder = this.mDownloadRecorder;
        if (downloadRecorder == null) {
            return null;
        }
        return downloadRecorder.getDownloadFileBySavePath(getSavePath());
    }

    private void init() {
        String str = TAG;
        WLFLog.d(str, str + ".init 1 , url: " + getUrl());
        HttpDownloader httpDownloader = new HttpDownloader(getUrl(), new Range(this.mTaskParamInfo.getStartPosInTotal(), this.mTaskParamInfo.getFileTotalSize() - 1), this.mTaskParamInfo.getAcceptRangeType(), this.mTaskParamInfo.getETag(), this.mTaskParamInfo.getLastModified());
        this.mDownloader = httpDownloader;
        httpDownloader.setOnHttpDownloadListener(this);
        this.mDownloader.setCloseConnectionEngine(this.mCloseConnectionEngine);
        this.mDownloader.setConnectTimeout(this.mConnectTimeout);
        this.mDownloader.setOnRangeChangeListener(this);
        this.mDownloader.setRequestMethod(this.mTaskParamInfo.getRequestMethod());
        this.mDownloader.setHeaders(this.mTaskParamInfo.getHeaders());
        FileSaver fileSaver = new FileSaver(getUrl(), this.mTaskParamInfo.getTempFilePath(), this.mTaskParamInfo.getFilePath(), this.mTaskParamInfo.getFileTotalSize());
        this.mSaver = fileSaver;
        fileSaver.setOnFileSaveListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    private boolean notifyStatusDownloading(int i7) {
        long j7;
        try {
            this.mDownloadRecorder.recordStatus(getUrl(), 4, i7);
            DownloadFileInfo downloadFile = getDownloadFile();
            if (downloadFile == null) {
                downloadFile = getDownloadFileBySavePath();
            }
            if (downloadFile == null) {
                this.mFinishState = new FinishState(7, 0, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), "the DownloadFile is null!", FailReason.TYPE_NULL_POINTER));
                return false;
            }
            if (this.mOnFileDownloadStatusListener != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j8 = this.mLastDownloadingTime;
                double d7 = j8 != -1 ? (((double) i7) / 1024.0d) / ((jElapsedRealtime - j8) / 1000.0d) : 0.0d;
                if (d7 > 0.0d) {
                    long fileSizeLong = downloadFile.getFileSizeLong() - downloadFile.getDownloadedSizeLong();
                    if (fileSizeLong > 0) {
                        j7 = (long) ((fileSizeLong / 1024.0d) / d7);
                    } else {
                        j7 = -1;
                    }
                } else {
                    j7 = -1;
                }
                this.mLastDownloadingTime = jElapsedRealtime;
                OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
                if (onFileDownloadStatusListener != null) {
                    onFileDownloadStatusListener.onFileDownloadStatusDownloading(downloadFile, (float) d7, j7);
                }
            }
            WLFLog.i(TAG, "file-downloader-status 记录【正在下载状态】成功，url：" + getUrl());
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            this.mFinishState = new FinishState(7, 0, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
            return false;
        }
    }

    private boolean notifyStatusPrepared() {
        try {
            this.mDownloadRecorder.recordStatus(getUrl(), 3, 0);
            OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
            if (onFileDownloadStatusListener != null) {
                onFileDownloadStatusListener.onFileDownloadStatusPrepared(getDownloadFile());
            }
            WLFLog.i(TAG, "file-downloader-status 记录【已准备状态】成功，url：" + getUrl());
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
            return false;
        }
    }

    private boolean notifyStatusPreparing() {
        try {
            this.mDownloadRecorder.recordStatus(getUrl(), 2, 0);
            OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
            if (onFileDownloadStatusListener != null) {
                onFileDownloadStatusListener.onFileDownloadStatusPreparing(getDownloadFile());
            }
            WLFLog.i(TAG, "file-downloader-status notifyStatusPreparing, url:" + getUrl());
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
            return false;
        }
    }

    private boolean notifyStatusWaiting() {
        try {
            this.mDownloadRecorder.recordStatus(getUrl(), 1, 0);
            OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
            if (onFileDownloadStatusListener != null) {
                onFileDownloadStatusListener.onFileDownloadStatusWaiting(getDownloadFile());
            }
            WLFLog.i(TAG, "file-downloader-status notifyStatusWaiting, url: " + getUrl());
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
            return false;
        }
    }

    private void notifyStopTaskFailedIfNecessary(OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason) {
        OnStopFileDownloadTaskListener onStopFileDownloadTaskListener = this.mOnStopFileDownloadTaskListener;
        if (onStopFileDownloadTaskListener != null) {
            onStopFileDownloadTaskListener.onStopFileDownloadTaskFailed(getUrl(), stopDownloadFileTaskFailReason);
            this.mOnStopFileDownloadTaskListener = null;
            WLFLog.e(TAG, "file-downloader-status 通知【暂停任务】失败，url：" + getUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyStopTaskSucceedIfNecessary() {
        OnStopFileDownloadTaskListener onStopFileDownloadTaskListener = this.mOnStopFileDownloadTaskListener;
        if (onStopFileDownloadTaskListener != null) {
            onStopFileDownloadTaskListener.onStopFileDownloadTaskSucceed(getUrl());
            this.mOnStopFileDownloadTaskListener = null;
            WLFLog.i(TAG, "file-downloader-status 通知【暂停任务】成功，url：" + getUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyTaskFinish() {
        String str;
        StringBuilder sb;
        if (this.mFinishState == null) {
            this.mFinishState = new FinishState(6);
        }
        FinishState finishState = this.mFinishState;
        int i7 = finishState.status;
        int i8 = finishState.increaseSize;
        OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason = finishState.failReason;
        if ((i7 != 5 && i7 != 6 && i7 != 7 && i7 != 8) || this.mIsNotifyTaskFinish.get()) {
            return;
        }
        try {
            try {
                this.mDownloadRecorder.recordStatus(getUrl(), i7, i8);
                if (i7 != 5) {
                    if (i7 != 6) {
                        if (i7 != 7) {
                            if (i7 == 8 && this.mOnFileDownloadStatusListener != null && this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                                this.mOnFileDownloadStatusListener.onFileDownloadStatusFailed(getUrl(), getDownloadFile(), fileDownloadStatusFailReason);
                                WLFLog.i(TAG, "file-downloader-status 记录【文件不存在状态】成功，url：" + getUrl());
                            }
                        } else if (this.mOnFileDownloadStatusListener != null && this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                            this.mOnFileDownloadStatusListener.onFileDownloadStatusFailed(getUrl(), getDownloadFile(), fileDownloadStatusFailReason);
                            WLFLog.i(TAG, "file-downloader-status 记录【错误状态】成功，url：" + getUrl());
                        }
                    } else if (this.mOnFileDownloadStatusListener != null && this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                        this.mOnFileDownloadStatusListener.onFileDownloadStatusPaused(getDownloadFile());
                        WLFLog.i(TAG, "file-downloader-status 记录【暂停状态】成功，url：" + getUrl());
                    }
                } else if (this.mOnFileDownloadStatusListener != null && this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                    this.mOnFileDownloadStatusListener.onFileDownloadStatusCompleted(getDownloadFile());
                    WLFLog.i(TAG, "file-downloader-status 记录【完成状态】成功，url：" + getUrl());
                }
                if (this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                    try {
                        this.mDownloadRecorder.recordStatus(getUrl(), 6, 0);
                    } catch (Exception e7) {
                        WLFLog.e(TAG, e7);
                    }
                    OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
                    if (onFileDownloadStatusListener != null) {
                        onFileDownloadStatusListener.onFileDownloadStatusPaused(getDownloadFile());
                    }
                    str = TAG;
                    sb = new StringBuilder();
                    sb.append("file-downloader-status 记录【暂停状态】成功，url：");
                    sb.append(getUrl());
                    WLFLog.i(str, sb.toString());
                }
            } catch (Exception e8) {
                WLFLog.e(TAG, e8);
                if (this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                    try {
                        this.mDownloadRecorder.recordStatus(getUrl(), 7, 0);
                    } catch (Exception e9) {
                        WLFLog.e(TAG, e9);
                    }
                    OnFileDownloadStatusListener onFileDownloadStatusListener2 = this.mOnFileDownloadStatusListener;
                    if (onFileDownloadStatusListener2 != null) {
                        onFileDownloadStatusListener2.onFileDownloadStatusFailed(getUrl(), getDownloadFile(), new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e8));
                        WLFLog.e(TAG, "file-downloader-status 记录【暂停/完成/出错状态】失败，url：" + getUrl());
                    }
                }
                if (!this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                    return;
                }
                try {
                    this.mDownloadRecorder.recordStatus(getUrl(), 6, 0);
                } catch (Exception e10) {
                    WLFLog.e(TAG, e10);
                }
                OnFileDownloadStatusListener onFileDownloadStatusListener3 = this.mOnFileDownloadStatusListener;
                if (onFileDownloadStatusListener3 != null) {
                    onFileDownloadStatusListener3.onFileDownloadStatusPaused(getDownloadFile());
                }
                str = TAG;
                sb = new StringBuilder();
            }
        } catch (Throwable th) {
            if (this.mIsNotifyTaskFinish.compareAndSet(false, true)) {
                try {
                    this.mDownloadRecorder.recordStatus(getUrl(), 6, 0);
                } catch (Exception e11) {
                    WLFLog.e(TAG, e11);
                }
                OnFileDownloadStatusListener onFileDownloadStatusListener4 = this.mOnFileDownloadStatusListener;
                if (onFileDownloadStatusListener4 != null) {
                    onFileDownloadStatusListener4.onFileDownloadStatusPaused(getDownloadFile());
                }
                WLFLog.i(TAG, "file-downloader-status 记录【暂停状态】成功，url：" + getUrl());
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopInternalImpl() {
        WLFLog.logStack(TAG, "stopInternalImpl");
        if (Thread.currentThread() == this.mCurrentTaskThread) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.file_download.DownloadTaskImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!DownloadTaskImpl.this.mSaver.isStopped()) {
                        DownloadTaskImpl.this.mSaver.stop();
                    }
                    if (DownloadTaskImpl.this.mIsRunning) {
                        return;
                    }
                    DownloadTaskImpl.this.notifyTaskFinish();
                    DownloadTaskImpl.this.notifyStopTaskSucceedIfNecessary();
                }
            });
            return;
        }
        if (!this.mSaver.isStopped()) {
            this.mSaver.stop();
        }
        if (this.mIsRunning) {
            return;
        }
        notifyTaskFinish();
        notifyStopTaskSucceedIfNecessary();
    }

    @Nullable
    public FinishState getFinishState() {
        return this.mFinishState;
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadTask
    @Nullable
    public String getSavePath() {
        FileDownloadTaskParam fileDownloadTaskParam = this.mTaskParamInfo;
        if (fileDownloadTaskParam == null) {
            return null;
        }
        return fileDownloadTaskParam.getFilePath();
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadTask
    @Nullable
    public String getUrl() {
        FileDownloadTaskParam fileDownloadTaskParam = this.mTaskParamInfo;
        if (fileDownloadTaskParam == null) {
            return null;
        }
        return fileDownloadTaskParam.getUrl();
    }

    @Override // org.wlf.filedownloader.base.Stoppable
    public boolean isStopped() {
        if (this.mIsTaskStop && !this.mSaver.isStopped()) {
            stopInternalImpl();
        }
        return this.mIsTaskStop;
    }

    @Override // org.wlf.filedownloader.file_download.http_downloader.HttpDownloader.OnHttpDownloadListener
    public void onDownloadConnected(@NonNull ContentLengthInputStream contentLengthInputStream, long j7) throws Throwable {
        if (this.mIsTaskStop) {
            stopInternalImpl();
            return;
        }
        String str = TAG;
        WLFLog.d(str, str + ".run 3 connected, url:" + getUrl());
        if (!notifyStatusPrepared()) {
            stopInternalImpl();
            return;
        }
        try {
            this.mSaver.saveData(contentLengthInputStream, j7);
        } catch (FileSaver.FileSaveException e7) {
            WLFLog.e(TAG, e7);
            this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
        }
    }

    @Override // org.wlf.filedownloader.file_download.http_downloader.HttpDownloader.OnRangeChangeListener
    public boolean onRangeChanged(@NonNull Range range, @NonNull Range range2) {
        if (!Range.isLegal(range2)) {
            return true;
        }
        long j7 = range2.startPos;
        long j8 = range.startPos;
        if (j7 > j8 && j8 >= 0) {
            return false;
        }
        try {
            this.mDownloadRecorder.resetDownloadSize(getUrl(), range2.startPos);
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            return false;
        }
    }

    @Override // org.wlf.filedownloader.file_download.file_saver.FileSaver.OnFileSaveListener
    public void onSaveDataEnd(int i7, boolean z6) {
        if (z6) {
            this.mFinishState = new FinishState(5, i7);
            String str = TAG;
            WLFLog.d(str, str + ".run 6 doanload completed, url:" + getUrl());
            return;
        }
        this.mFinishState = new FinishState(6, i7);
        String str2 = TAG;
        WLFLog.d(str2, str2 + ".run 6 doanload paused, url:" + getUrl());
    }

    @Override // org.wlf.filedownloader.file_download.file_saver.FileSaver.OnFileSaveListener
    public void onSaveDataStart() {
        if (this.mIsTaskStop) {
            stopInternalImpl();
            return;
        }
        String str = TAG;
        WLFLog.d(str, str + ".run 4 onSaveDataStart ,url:" + getUrl());
        if (notifyStatusDownloading(0)) {
            return;
        }
        stopInternalImpl();
    }

    @Override // org.wlf.filedownloader.file_download.file_saver.FileSaver.OnFileSaveListener
    public void onSavingData(int i7, long j7) {
        if (this.mIsTaskStop) {
            stopInternalImpl();
            return;
        }
        String str = TAG;
        WLFLog.d(str, str + ".run 5 onSavingData ,url:" + getUrl());
        if (notifyStatusDownloading(i7)) {
            return;
        }
        stopInternalImpl();
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        StringBuilder sb;
        String url = getUrl();
        boolean z6 = false;
        try {
            try {
                this.mIsRunning = true;
                this.mCurrentTaskThread = Thread.currentThread();
                if (this.mIsTaskStop) {
                    stopInternalImpl();
                    DownloadFileInfo downloadFile = getDownloadFile();
                    if (downloadFile == null) {
                        this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the DownloadFile is null, may be not deleted ?", FailReason.TYPE_NULL_POINTER));
                    } else {
                        long downloadedSizeLong = downloadFile.getDownloadedSizeLong();
                        long fileSizeLong = downloadFile.getFileSizeLong();
                        if (downloadedSizeLong == fileSizeLong) {
                            FinishState finishState = this.mFinishState;
                            if (finishState == null || finishState.status != 5) {
                                this.mFinishState = new FinishState(5);
                            }
                        } else if (downloadedSizeLong < fileSizeLong) {
                            FinishState finishState2 = this.mFinishState;
                            if (finishState2 == null) {
                                this.mFinishState = new FinishState(6);
                            } else if (finishState2.failReason == null && !DownloadFileUtil.hasException(finishState2.status)) {
                                this.mFinishState = new FinishState(6);
                            }
                        } else {
                            this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the download file size error !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR));
                        }
                    }
                    stopInternalImpl();
                    this.mIsTaskStop = true;
                    this.mIsRunning = false;
                    notifyTaskFinish();
                    notifyStopTaskSucceedIfNecessary();
                    OnTaskRunFinishListener onTaskRunFinishListener = this.mOnTaskRunFinishListener;
                    if (onTaskRunFinishListener != null) {
                        onTaskRunFinishListener.onTaskRunFinish();
                    }
                    FinishState finishState3 = this.mFinishState;
                    if (finishState3 != null && finishState3.failReason != null && DownloadFileUtil.hasException(finishState3.status)) {
                        z6 = true;
                    }
                    str = TAG;
                    sb = new StringBuilder();
                } else {
                    FileSaver fileSaver = this.mSaver;
                    if (fileSaver == null || fileSaver.isStopped()) {
                        init();
                    }
                    FileSaver fileSaver2 = this.mSaver;
                    if (fileSaver2 == null || fileSaver2.isStopped()) {
                        stopInternalImpl();
                        DownloadFileInfo downloadFile2 = getDownloadFile();
                        if (downloadFile2 == null) {
                            this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the DownloadFile is null, may be not deleted ?", FailReason.TYPE_NULL_POINTER));
                        } else {
                            long downloadedSizeLong2 = downloadFile2.getDownloadedSizeLong();
                            long fileSizeLong2 = downloadFile2.getFileSizeLong();
                            if (downloadedSizeLong2 == fileSizeLong2) {
                                FinishState finishState4 = this.mFinishState;
                                if (finishState4 == null || finishState4.status != 5) {
                                    this.mFinishState = new FinishState(5);
                                }
                            } else if (downloadedSizeLong2 < fileSizeLong2) {
                                FinishState finishState5 = this.mFinishState;
                                if (finishState5 == null) {
                                    this.mFinishState = new FinishState(6);
                                } else if (finishState5.failReason == null && !DownloadFileUtil.hasException(finishState5.status)) {
                                    this.mFinishState = new FinishState(6);
                                }
                            } else {
                                this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the download file size error !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR));
                            }
                        }
                        stopInternalImpl();
                        this.mIsTaskStop = true;
                        this.mIsRunning = false;
                        notifyTaskFinish();
                        notifyStopTaskSucceedIfNecessary();
                        OnTaskRunFinishListener onTaskRunFinishListener2 = this.mOnTaskRunFinishListener;
                        if (onTaskRunFinishListener2 != null) {
                            onTaskRunFinishListener2.onTaskRunFinish();
                        }
                        FinishState finishState6 = this.mFinishState;
                        if (finishState6 != null && finishState6.failReason != null && DownloadFileUtil.hasException(finishState6.status)) {
                            z6 = true;
                        }
                        str = TAG;
                        sb = new StringBuilder();
                    } else {
                        str = TAG;
                        WLFLog.d(str, str + ".run 2 task running，url:" + url);
                        if (!UrlUtil.isUrl(url)) {
                            this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "url illegal !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_URL_ILLEGAL));
                            DownloadFileInfo downloadFile3 = getDownloadFile();
                            if (downloadFile3 == null) {
                                this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the DownloadFile is null, may be not deleted ?", FailReason.TYPE_NULL_POINTER));
                            } else {
                                long downloadedSizeLong3 = downloadFile3.getDownloadedSizeLong();
                                long fileSizeLong3 = downloadFile3.getFileSizeLong();
                                if (downloadedSizeLong3 == fileSizeLong3) {
                                    FinishState finishState7 = this.mFinishState;
                                    if (finishState7 == null || finishState7.status != 5) {
                                        this.mFinishState = new FinishState(5);
                                    }
                                } else if (downloadedSizeLong3 < fileSizeLong3) {
                                    FinishState finishState8 = this.mFinishState;
                                    if (finishState8 == null) {
                                        this.mFinishState = new FinishState(6);
                                    } else if (finishState8.failReason == null && !DownloadFileUtil.hasException(finishState8.status)) {
                                        this.mFinishState = new FinishState(6);
                                    }
                                } else {
                                    this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the download file size error !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR));
                                }
                            }
                            stopInternalImpl();
                            this.mIsTaskStop = true;
                            this.mIsRunning = false;
                            notifyTaskFinish();
                            notifyStopTaskSucceedIfNecessary();
                            OnTaskRunFinishListener onTaskRunFinishListener3 = this.mOnTaskRunFinishListener;
                            if (onTaskRunFinishListener3 != null) {
                                onTaskRunFinishListener3.onTaskRunFinish();
                            }
                            FinishState finishState9 = this.mFinishState;
                            if (finishState9 != null && finishState9.failReason != null && DownloadFileUtil.hasException(finishState9.status)) {
                                z6 = true;
                            }
                            sb = new StringBuilder();
                        } else {
                            if (notifyStatusPreparing()) {
                                this.mFinishState = null;
                                this.mDownloader.download();
                                DownloadFileInfo downloadFile4 = getDownloadFile();
                                if (downloadFile4 == null) {
                                    this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the DownloadFile is null, may be not deleted ?", FailReason.TYPE_NULL_POINTER));
                                } else {
                                    long downloadedSizeLong4 = downloadFile4.getDownloadedSizeLong();
                                    long fileSizeLong4 = downloadFile4.getFileSizeLong();
                                    if (downloadedSizeLong4 == fileSizeLong4) {
                                        FinishState finishState10 = this.mFinishState;
                                        if (finishState10 == null || finishState10.status != 5) {
                                            this.mFinishState = new FinishState(5);
                                        }
                                    } else if (downloadedSizeLong4 < fileSizeLong4) {
                                        FinishState finishState11 = this.mFinishState;
                                        if (finishState11 == null) {
                                            this.mFinishState = new FinishState(6);
                                        } else if (finishState11.failReason == null && !DownloadFileUtil.hasException(finishState11.status)) {
                                            this.mFinishState = new FinishState(6);
                                        }
                                    } else {
                                        this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the download file size error !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR));
                                    }
                                }
                                stopInternalImpl();
                                this.mIsTaskStop = true;
                                this.mIsRunning = false;
                                notifyTaskFinish();
                                notifyStopTaskSucceedIfNecessary();
                                OnTaskRunFinishListener onTaskRunFinishListener4 = this.mOnTaskRunFinishListener;
                                if (onTaskRunFinishListener4 != null) {
                                    onTaskRunFinishListener4.onTaskRunFinish();
                                }
                                FinishState finishState12 = this.mFinishState;
                                if (finishState12 != null && finishState12.failReason != null && DownloadFileUtil.hasException(finishState12.status)) {
                                    z6 = true;
                                }
                                WLFLog.d(str, str + ".run 7 download complete, exception:" + z6 + ", url:" + url);
                                return;
                            }
                            stopInternalImpl();
                            DownloadFileInfo downloadFile5 = getDownloadFile();
                            if (downloadFile5 == null) {
                                this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the DownloadFile is null, may be not deleted ?", FailReason.TYPE_NULL_POINTER));
                            } else {
                                long downloadedSizeLong5 = downloadFile5.getDownloadedSizeLong();
                                long fileSizeLong5 = downloadFile5.getFileSizeLong();
                                if (downloadedSizeLong5 == fileSizeLong5) {
                                    FinishState finishState13 = this.mFinishState;
                                    if (finishState13 == null || finishState13.status != 5) {
                                        this.mFinishState = new FinishState(5);
                                    }
                                } else if (downloadedSizeLong5 < fileSizeLong5) {
                                    FinishState finishState14 = this.mFinishState;
                                    if (finishState14 == null) {
                                        this.mFinishState = new FinishState(6);
                                    } else if (finishState14.failReason == null && !DownloadFileUtil.hasException(finishState14.status)) {
                                        this.mFinishState = new FinishState(6);
                                    }
                                } else {
                                    this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the download file size error !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR));
                                }
                            }
                            stopInternalImpl();
                            this.mIsTaskStop = true;
                            this.mIsRunning = false;
                            notifyTaskFinish();
                            notifyStopTaskSucceedIfNecessary();
                            OnTaskRunFinishListener onTaskRunFinishListener5 = this.mOnTaskRunFinishListener;
                            if (onTaskRunFinishListener5 != null) {
                                onTaskRunFinishListener5.onTaskRunFinish();
                            }
                            FinishState finishState15 = this.mFinishState;
                            if (finishState15 != null && finishState15.failReason != null && DownloadFileUtil.hasException(finishState15.status)) {
                                z6 = true;
                            }
                            sb = new StringBuilder();
                        }
                    }
                }
                sb.append(str);
                sb.append(".run 7 download complete, exception:");
                sb.append(z6);
                sb.append(", url:");
                sb.append(url);
                WLFLog.d(str, sb.toString());
            } catch (Exception e7) {
                String str2 = TAG;
                WLFLog.e(str2, e7);
                this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, e7));
                DownloadFileInfo downloadFile6 = getDownloadFile();
                if (downloadFile6 == null) {
                    this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the DownloadFile is null, may be not deleted ?", FailReason.TYPE_NULL_POINTER));
                } else {
                    long downloadedSizeLong6 = downloadFile6.getDownloadedSizeLong();
                    long fileSizeLong6 = downloadFile6.getFileSizeLong();
                    if (downloadedSizeLong6 == fileSizeLong6) {
                        FinishState finishState16 = this.mFinishState;
                        if (finishState16 == null || finishState16.status != 5) {
                            this.mFinishState = new FinishState(5);
                        }
                    } else if (downloadedSizeLong6 < fileSizeLong6) {
                        FinishState finishState17 = this.mFinishState;
                        if (finishState17 == null) {
                            this.mFinishState = new FinishState(6);
                        } else if (finishState17.failReason == null && !DownloadFileUtil.hasException(finishState17.status)) {
                            this.mFinishState = new FinishState(6);
                        }
                    } else {
                        this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the download file size error !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR));
                    }
                }
                stopInternalImpl();
                this.mIsTaskStop = true;
                this.mIsRunning = false;
                notifyTaskFinish();
                notifyStopTaskSucceedIfNecessary();
                OnTaskRunFinishListener onTaskRunFinishListener6 = this.mOnTaskRunFinishListener;
                if (onTaskRunFinishListener6 != null) {
                    onTaskRunFinishListener6.onTaskRunFinish();
                }
                FinishState finishState18 = this.mFinishState;
                if (finishState18 != null && finishState18.failReason != null && DownloadFileUtil.hasException(finishState18.status)) {
                    z6 = true;
                }
                WLFLog.d(str2, str2 + ".run 7 download complete, exception:" + z6 + ", url:" + url);
            }
        } catch (Throwable th) {
            DownloadFileInfo downloadFile7 = getDownloadFile();
            if (downloadFile7 == null) {
                this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the DownloadFile is null, may be not deleted ?", FailReason.TYPE_NULL_POINTER));
            } else {
                long downloadedSizeLong7 = downloadFile7.getDownloadedSizeLong();
                long fileSizeLong7 = downloadFile7.getFileSizeLong();
                if (downloadedSizeLong7 == fileSizeLong7) {
                    FinishState finishState19 = this.mFinishState;
                    if (finishState19 == null || finishState19.status != 5) {
                        this.mFinishState = new FinishState(5);
                    }
                } else if (downloadedSizeLong7 < fileSizeLong7) {
                    FinishState finishState20 = this.mFinishState;
                    if (finishState20 == null) {
                        this.mFinishState = new FinishState(6);
                    } else if (finishState20.failReason == null && !DownloadFileUtil.hasException(finishState20.status)) {
                        this.mFinishState = new FinishState(6);
                    }
                } else {
                    this.mFinishState = new FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(url, "the download file size error !", OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_DOWNLOAD_FILE_ERROR));
                }
            }
            stopInternalImpl();
            this.mIsTaskStop = true;
            this.mIsRunning = false;
            notifyTaskFinish();
            notifyStopTaskSucceedIfNecessary();
            OnTaskRunFinishListener onTaskRunFinishListener7 = this.mOnTaskRunFinishListener;
            if (onTaskRunFinishListener7 != null) {
                onTaskRunFinishListener7.onTaskRunFinish();
            }
            FinishState finishState21 = this.mFinishState;
            if (finishState21 != null && finishState21.failReason != null && DownloadFileUtil.hasException(finishState21.status)) {
                z6 = true;
            }
            String str3 = TAG;
            WLFLog.d(str3, str3 + ".run 7 download complete, exception:" + z6 + ", url:" + url);
            throw th;
        }
    }

    public void setCloseConnectionEngine(ExecutorService executorService) {
        this.mCloseConnectionEngine = executorService;
        HttpDownloader httpDownloader = this.mDownloader;
        if (httpDownloader != null) {
            httpDownloader.setCloseConnectionEngine(executorService);
        }
    }

    public void setConnectTimeout(int i7) {
        this.mConnectTimeout = i7;
        HttpDownloader httpDownloader = this.mDownloader;
        if (httpDownloader != null) {
            httpDownloader.setConnectTimeout(i7);
        }
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadTask
    public void setOnStopFileDownloadTaskListener(OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        this.mOnStopFileDownloadTaskListener = onStopFileDownloadTaskListener;
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadTask
    public void setOnTaskRunFinishListener(OnTaskRunFinishListener onTaskRunFinishListener) {
        this.mOnTaskRunFinishListener = onTaskRunFinishListener;
    }

    @Override // org.wlf.filedownloader.base.Stoppable
    public void stop() {
        String str = TAG;
        WLFLog.d(str, str + ".stop 结束任务执行，url：" + getUrl() + ",是否已经暂停：" + this.mIsTaskStop);
        if (isStopped()) {
            notifyStopTaskFailedIfNecessary(new OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason(getUrl(), "the task has been stopped!", OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason.TYPE_TASK_HAS_BEEN_STOPPED));
            return;
        }
        if (Thread.currentThread() == this.mCurrentTaskThread) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.file_download.DownloadTaskImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    DownloadTaskImpl.this.mIsTaskStop = true;
                    WLFLog.d(DownloadTaskImpl.TAG, DownloadTaskImpl.TAG + ".stop 结束任务执行(主线程发起)，url：" + DownloadTaskImpl.this.getUrl() + ",是否已经暂停：" + DownloadTaskImpl.this.mIsTaskStop);
                    DownloadTaskImpl.this.stopInternalImpl();
                }
            });
            return;
        }
        this.mIsTaskStop = true;
        WLFLog.d(str, str + ".stop 结束任务执行(其它线程发起)，url：" + getUrl() + ",是否已经暂停：" + this.mIsTaskStop);
        stopInternalImpl();
    }

    static class FinishState {

        @Nullable
        public final OnFileDownloadStatusListener.FileDownloadStatusFailReason failReason;
        public final int increaseSize;
        public final int status;

        public FinishState(int i7) {
            this.status = i7;
            this.increaseSize = 0;
            this.failReason = null;
        }

        @Nullable
        public OnFileDownloadStatusListener.FileDownloadStatusFailReason getFailReason() {
            return this.failReason;
        }

        public int getIncreaseSize() {
            return this.increaseSize;
        }

        public int getStatus() {
            return this.status;
        }

        public FinishState(int i7, int i8) {
            this.status = i7;
            this.increaseSize = i8;
            this.failReason = null;
        }

        public FinishState(int i7, @Nullable OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason) {
            this.status = i7;
            this.increaseSize = 0;
            this.failReason = fileDownloadStatusFailReason;
        }

        public FinishState(int i7, int i8, @Nullable OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason) {
            this.status = i7;
            this.increaseSize = i8;
            this.failReason = fileDownloadStatusFailReason;
        }
    }
}
