package org.wlf.filedownloader.file_download;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_download.base.DownloadRecorder;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.file_download.base.OnTaskRunFinishListener;
import org.wlf.filedownloader.file_download.base.RetryableDownloadTask;
import org.wlf.filedownloader.file_download.http_downloader.Range;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;
import org.wlf.filedownloader.listener.OnRetryableFileDownloadStatusListener;
import org.wlf.filedownloader.util.DownloadFileUtil;

/* JADX INFO: loaded from: classes8.dex */
class RetryableDownloadTaskImpl implements RetryableDownloadTask, OnFileDownloadStatusListener {
    private static final String TAG = "RetryableDownloadTaskImpl";
    private ExecutorService mCloseConnectionEngine;
    private Thread mCurrentTaskThread;
    private DownloadRecorder mDownloadRecorder;
    private DownloadTaskImpl mFileDownloadTaskImpl;

    @Nullable
    private DownloadTaskImpl.FinishState mFinishState;
    private boolean mIsTaskStop;
    private OnFileDownloadStatusListener mOnFileDownloadStatusListener;

    @Nullable
    private OnStopFileDownloadTaskListener mOnStopFileDownloadTaskListener;
    private OnTaskRunFinishListener mOnTaskRunFinishListener;
    private final FileDownloadTaskParam mOriginalTaskParamInfo;
    private Range mRecordedRange;
    private int mRetryDownloadTimes = 0;
    private int mHasRetriedTimes = 0;
    private boolean mIsRunning = false;

    @NonNull
    private AtomicBoolean mIsNotifyTaskFinish = new AtomicBoolean(false);
    private int mConnectTimeout = 15000;

    public RetryableDownloadTaskImpl(FileDownloadTaskParam fileDownloadTaskParam, DownloadRecorder downloadRecorder, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        this.mIsTaskStop = false;
        this.mOriginalTaskParamInfo = fileDownloadTaskParam;
        this.mDownloadRecorder = downloadRecorder;
        this.mOnFileDownloadStatusListener = onFileDownloadStatusListener;
        this.mIsTaskStop = false;
        init();
        DownloadTaskImpl downloadTaskImpl = this.mFileDownloadTaskImpl;
        if (downloadTaskImpl == null || downloadTaskImpl.isStopped()) {
            stop();
            DownloadTaskImpl.FinishState finishState = this.mFileDownloadTaskImpl.getFinishState();
            if (finishState != null) {
                this.mFinishState = new DownloadTaskImpl.FinishState(finishState.getStatus(), finishState.getFailReason());
            }
            notifyTaskFinish();
        }
    }

    private DownloadFileInfo getDownloadFile() {
        DownloadRecorder downloadRecorder = this.mDownloadRecorder;
        if (downloadRecorder == null) {
            return null;
        }
        return downloadRecorder.getDownloadFile(getUrl());
    }

    private void init() {
        if (this.mRecordedRange == null) {
            this.mRecordedRange = new Range(this.mOriginalTaskParamInfo.getStartPosInTotal(), this.mOriginalTaskParamInfo.getStartPosInTotal());
        }
        FileDownloadTaskParam fileDownloadTaskParam = new FileDownloadTaskParam(getUrl(), (this.mOriginalTaskParamInfo.getStartPosInTotal() + this.mRecordedRange.getLength()) - 1, this.mOriginalTaskParamInfo.getFileTotalSize(), this.mOriginalTaskParamInfo.getETag(), this.mOriginalTaskParamInfo.getLastModified(), this.mOriginalTaskParamInfo.getAcceptRangeType(), this.mOriginalTaskParamInfo.getTempFilePath(), this.mOriginalTaskParamInfo.getFilePath());
        fileDownloadTaskParam.setRequestMethod(this.mOriginalTaskParamInfo.getRequestMethod());
        fileDownloadTaskParam.setHeaders(this.mOriginalTaskParamInfo.getHeaders());
        DownloadTaskImpl downloadTaskImpl = new DownloadTaskImpl(fileDownloadTaskParam, this.mDownloadRecorder, this);
        this.mFileDownloadTaskImpl = downloadTaskImpl;
        downloadTaskImpl.setCloseConnectionEngine(this.mCloseConnectionEngine);
        this.mFileDownloadTaskImpl.setConnectTimeout(this.mConnectTimeout);
    }

    private boolean notifyStatusRetrying() {
        try {
            OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
            if (!(onFileDownloadStatusListener instanceof OnRetryableFileDownloadStatusListener)) {
                return notifyStatusWaiting();
            }
            this.mDownloadRecorder.recordStatus(getUrl(), 9, 0);
            ((OnRetryableFileDownloadStatusListener) onFileDownloadStatusListener).onFileDownloadStatusRetrying(getDownloadFile(), this.mHasRetriedTimes);
            WLFLog.i(TAG, "file-downloader-status 记录【重试状态】成功，url：" + getUrl());
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            this.mFinishState = new DownloadTaskImpl.FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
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
            WLFLog.i(TAG, "file-downloader-status 记录【等待状态】成功，url：" + getUrl());
            return true;
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            this.mFinishState = new DownloadTaskImpl.FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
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
            this.mFinishState = new DownloadTaskImpl.FinishState(6);
        }
        DownloadTaskImpl.FinishState finishState = this.mFinishState;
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
        if (Thread.currentThread() == this.mCurrentTaskThread) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.file_download.RetryableDownloadTaskImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!RetryableDownloadTaskImpl.this.mFileDownloadTaskImpl.isStopped()) {
                        RetryableDownloadTaskImpl.this.mFileDownloadTaskImpl.stop();
                    }
                    if (RetryableDownloadTaskImpl.this.mIsRunning) {
                        return;
                    }
                    RetryableDownloadTaskImpl.this.notifyTaskFinish();
                    RetryableDownloadTaskImpl.this.notifyStopTaskSucceedIfNecessary();
                }
            });
            return;
        }
        if (!this.mFileDownloadTaskImpl.isStopped()) {
            this.mFileDownloadTaskImpl.stop();
        }
        if (this.mIsRunning) {
            return;
        }
        notifyTaskFinish();
        notifyStopTaskSucceedIfNecessary();
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadTask
    @Nullable
    public String getSavePath() {
        FileDownloadTaskParam fileDownloadTaskParam = this.mOriginalTaskParamInfo;
        if (fileDownloadTaskParam == null) {
            return null;
        }
        return fileDownloadTaskParam.getFilePath();
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadTask
    @Nullable
    public String getUrl() {
        FileDownloadTaskParam fileDownloadTaskParam = this.mOriginalTaskParamInfo;
        if (fileDownloadTaskParam == null) {
            return null;
        }
        return fileDownloadTaskParam.getUrl();
    }

    @Override // org.wlf.filedownloader.base.Stoppable
    public boolean isStopped() {
        if (this.mIsTaskStop && !this.mFileDownloadTaskImpl.isStopped()) {
            stopInternalImpl();
        }
        return this.mIsTaskStop;
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusCompleted(@NonNull DownloadFileInfo downloadFileInfo) {
        this.mFinishState = new DownloadTaskImpl.FinishState(5);
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            this.mRecordedRange = new Range(this.mRecordedRange.startPos, downloadFileInfo.getDownloadedSizeLong());
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusDownloading(DownloadFileInfo downloadFileInfo, float f7, long j7) {
        if (this.mIsTaskStop) {
            stopInternalImpl();
            return;
        }
        OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
        if (onFileDownloadStatusListener != null) {
            onFileDownloadStatusListener.onFileDownloadStatusDownloading(downloadFileInfo, f7, j7);
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusFailed(String str, @NonNull DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            if (downloadFileInfo.getStatus() == 8) {
                this.mFinishState = new DownloadTaskImpl.FinishState(8, fileDownloadStatusFailReason);
            } else {
                this.mFinishState = new DownloadTaskImpl.FinishState(7, fileDownloadStatusFailReason);
            }
            this.mRecordedRange = new Range(this.mRecordedRange.startPos, downloadFileInfo.getDownloadedSizeLong());
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusPaused(@NonNull DownloadFileInfo downloadFileInfo) {
        this.mFinishState = new DownloadTaskImpl.FinishState(6);
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            this.mRecordedRange = new Range(this.mRecordedRange.startPos, downloadFileInfo.getDownloadedSizeLong());
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusPrepared(@NonNull DownloadFileInfo downloadFileInfo) {
        if (this.mIsTaskStop) {
            stopInternalImpl();
            return;
        }
        OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
        if (onFileDownloadStatusListener != null) {
            onFileDownloadStatusListener.onFileDownloadStatusPrepared(downloadFileInfo);
        }
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            this.mRecordedRange = new Range(downloadFileInfo.getDownloadedSizeLong(), this.mRecordedRange.endPos);
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusPreparing(DownloadFileInfo downloadFileInfo) {
        if (this.mIsTaskStop) {
            stopInternalImpl();
            return;
        }
        OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
        if (onFileDownloadStatusListener != null) {
            onFileDownloadStatusListener.onFileDownloadStatusPreparing(downloadFileInfo);
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusWaiting(DownloadFileInfo downloadFileInfo) {
        if (this.mIsTaskStop) {
            stopInternalImpl();
            return;
        }
        OnFileDownloadStatusListener onFileDownloadStatusListener = this.mOnFileDownloadStatusListener;
        if (onFileDownloadStatusListener != null) {
            onFileDownloadStatusListener.onFileDownloadStatusWaiting(downloadFileInfo);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        StringBuilder sb;
        boolean z6 = false;
        try {
            try {
                this.mIsRunning = true;
                this.mCurrentTaskThread = Thread.currentThread();
                if (this.mIsTaskStop) {
                    stopInternalImpl();
                    stopInternalImpl();
                    this.mIsTaskStop = true;
                    this.mIsRunning = false;
                    notifyTaskFinish();
                    notifyStopTaskSucceedIfNecessary();
                    OnTaskRunFinishListener onTaskRunFinishListener = this.mOnTaskRunFinishListener;
                    if (onTaskRunFinishListener != null) {
                        onTaskRunFinishListener.onTaskRunFinish();
                    }
                    DownloadTaskImpl.FinishState finishState = this.mFinishState;
                    if (finishState != null && finishState.failReason != null && DownloadFileUtil.hasException(finishState.status)) {
                        z6 = true;
                    }
                    str = TAG;
                    sb = new StringBuilder();
                } else {
                    DownloadTaskImpl downloadTaskImpl = this.mFileDownloadTaskImpl;
                    if (downloadTaskImpl == null || downloadTaskImpl.isStopped()) {
                        init();
                    }
                    DownloadTaskImpl downloadTaskImpl2 = this.mFileDownloadTaskImpl;
                    if (downloadTaskImpl2 != null && !downloadTaskImpl2.isStopped()) {
                        this.mFinishState = null;
                        this.mFileDownloadTaskImpl.run();
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        DownloadFileInfo downloadFile = getDownloadFile();
                        if (downloadFile != null) {
                            while (DownloadFileUtil.isTempFileExist(downloadFile) && !this.mIsTaskStop) {
                                int i7 = this.mHasRetriedTimes;
                                int i8 = this.mRetryDownloadTimes;
                                if (i7 >= i8 || i8 <= 0 || this.mFinishState.status != 7) {
                                    break;
                                }
                                atomicBoolean.set(this.mFileDownloadTaskImpl.isStopped());
                                if (atomicBoolean.get()) {
                                    init();
                                    DownloadTaskImpl downloadTaskImpl3 = this.mFileDownloadTaskImpl;
                                    if (downloadTaskImpl3 == null || downloadTaskImpl3.isStopped()) {
                                        stopInternalImpl();
                                        stopInternalImpl();
                                        this.mIsTaskStop = true;
                                        this.mIsRunning = false;
                                        notifyTaskFinish();
                                        notifyStopTaskSucceedIfNecessary();
                                        OnTaskRunFinishListener onTaskRunFinishListener2 = this.mOnTaskRunFinishListener;
                                        if (onTaskRunFinishListener2 != null) {
                                            onTaskRunFinishListener2.onTaskRunFinish();
                                        }
                                        DownloadTaskImpl.FinishState finishState2 = this.mFinishState;
                                        if (finishState2 != null && finishState2.failReason != null && DownloadFileUtil.hasException(finishState2.status)) {
                                            z6 = true;
                                        }
                                        str = TAG;
                                        sb = new StringBuilder();
                                    } else {
                                        atomicBoolean.set(false);
                                        this.mHasRetriedTimes++;
                                        if (notifyStatusRetrying()) {
                                            String str2 = TAG;
                                            WLFLog.d(str2, str2 + ".run 正在重试，url：" + getUrl());
                                            try {
                                                Thread.sleep(2000L);
                                            } catch (Exception unused) {
                                            }
                                            if (this.mIsTaskStop) {
                                                stopInternalImpl();
                                                this.mFinishState = new DownloadTaskImpl.FinishState(6);
                                                stopInternalImpl();
                                                this.mIsTaskStop = true;
                                                this.mIsRunning = false;
                                                notifyTaskFinish();
                                                notifyStopTaskSucceedIfNecessary();
                                                OnTaskRunFinishListener onTaskRunFinishListener3 = this.mOnTaskRunFinishListener;
                                                if (onTaskRunFinishListener3 != null) {
                                                    onTaskRunFinishListener3.onTaskRunFinish();
                                                }
                                                DownloadTaskImpl.FinishState finishState3 = this.mFinishState;
                                                if (finishState3 != null && finishState3.failReason != null && DownloadFileUtil.hasException(finishState3.status)) {
                                                    z6 = true;
                                                }
                                                str = TAG;
                                                sb = new StringBuilder();
                                            } else {
                                                DownloadTaskImpl downloadTaskImpl4 = this.mFileDownloadTaskImpl;
                                                if (downloadTaskImpl4 == null || downloadTaskImpl4.isStopped()) {
                                                    init();
                                                }
                                                this.mFinishState = null;
                                                this.mFileDownloadTaskImpl.run();
                                            }
                                        } else {
                                            stopInternalImpl();
                                            this.mIsTaskStop = true;
                                            this.mIsRunning = false;
                                            notifyTaskFinish();
                                            notifyStopTaskSucceedIfNecessary();
                                            OnTaskRunFinishListener onTaskRunFinishListener4 = this.mOnTaskRunFinishListener;
                                            if (onTaskRunFinishListener4 != null) {
                                                onTaskRunFinishListener4.onTaskRunFinish();
                                            }
                                            DownloadTaskImpl.FinishState finishState4 = this.mFinishState;
                                            if (finishState4 != null && finishState4.failReason != null && DownloadFileUtil.hasException(finishState4.status)) {
                                                z6 = true;
                                            }
                                            str = TAG;
                                            sb = new StringBuilder();
                                        }
                                    }
                                } else {
                                    stopInternalImpl();
                                    try {
                                        Thread.sleep(2000L);
                                    } catch (Exception unused2) {
                                    }
                                }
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
                        DownloadTaskImpl.FinishState finishState5 = this.mFinishState;
                        if (finishState5 != null && finishState5.failReason != null && DownloadFileUtil.hasException(finishState5.status)) {
                            z6 = true;
                        }
                        String str3 = TAG;
                        WLFLog.d(str3, str3 + ".run 文件下载任务【已结束】，是否有异常：" + z6 + "，url：" + getUrl());
                        return;
                    }
                    stopInternalImpl();
                    stopInternalImpl();
                    this.mIsTaskStop = true;
                    this.mIsRunning = false;
                    notifyTaskFinish();
                    notifyStopTaskSucceedIfNecessary();
                    OnTaskRunFinishListener onTaskRunFinishListener6 = this.mOnTaskRunFinishListener;
                    if (onTaskRunFinishListener6 != null) {
                        onTaskRunFinishListener6.onTaskRunFinish();
                    }
                    DownloadTaskImpl.FinishState finishState6 = this.mFinishState;
                    if (finishState6 != null && finishState6.failReason != null && DownloadFileUtil.hasException(finishState6.status)) {
                        z6 = true;
                    }
                    str = TAG;
                    sb = new StringBuilder();
                }
                sb.append(str);
                sb.append(".run 文件下载任务【已结束】，是否有异常：");
                sb.append(z6);
                sb.append("，url：");
                sb.append(getUrl());
                WLFLog.d(str, sb.toString());
            } catch (Exception e7) {
                String str4 = TAG;
                WLFLog.e(str4, e7);
                this.mFinishState = new DownloadTaskImpl.FinishState(7, new OnFileDownloadStatusListener.OnFileDownloadStatusFailReason(getUrl(), e7));
                stopInternalImpl();
                this.mIsTaskStop = true;
                this.mIsRunning = false;
                notifyTaskFinish();
                notifyStopTaskSucceedIfNecessary();
                OnTaskRunFinishListener onTaskRunFinishListener7 = this.mOnTaskRunFinishListener;
                if (onTaskRunFinishListener7 != null) {
                    onTaskRunFinishListener7.onTaskRunFinish();
                }
                DownloadTaskImpl.FinishState finishState7 = this.mFinishState;
                if (finishState7 != null && finishState7.failReason != null && DownloadFileUtil.hasException(finishState7.status)) {
                    z6 = true;
                }
                WLFLog.d(str4, str4 + ".run 文件下载任务【已结束】，是否有异常：" + z6 + "，url：" + getUrl());
            }
        } catch (Throwable th) {
            stopInternalImpl();
            this.mIsTaskStop = true;
            this.mIsRunning = false;
            notifyTaskFinish();
            notifyStopTaskSucceedIfNecessary();
            OnTaskRunFinishListener onTaskRunFinishListener8 = this.mOnTaskRunFinishListener;
            if (onTaskRunFinishListener8 != null) {
                onTaskRunFinishListener8.onTaskRunFinish();
            }
            DownloadTaskImpl.FinishState finishState8 = this.mFinishState;
            if (finishState8 != null && finishState8.failReason != null && DownloadFileUtil.hasException(finishState8.status)) {
                z6 = true;
            }
            String str5 = TAG;
            WLFLog.d(str5, str5 + ".run 文件下载任务【已结束】，是否有异常：" + z6 + "，url：" + getUrl());
            throw th;
        }
    }

    public void setCloseConnectionEngine(ExecutorService executorService) {
        this.mCloseConnectionEngine = executorService;
        DownloadTaskImpl downloadTaskImpl = this.mFileDownloadTaskImpl;
        if (downloadTaskImpl != null) {
            downloadTaskImpl.setCloseConnectionEngine(executorService);
        }
    }

    public void setConnectTimeout(int i7) {
        this.mConnectTimeout = i7;
        DownloadTaskImpl downloadTaskImpl = this.mFileDownloadTaskImpl;
        if (downloadTaskImpl != null) {
            downloadTaskImpl.setConnectTimeout(i7);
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

    @Override // org.wlf.filedownloader.file_download.base.RetryableDownloadTask
    public void setRetryDownloadTimes(int i7) {
        this.mRetryDownloadTimes = i7;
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
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.file_download.RetryableDownloadTaskImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    RetryableDownloadTaskImpl.this.mIsTaskStop = true;
                    WLFLog.d(RetryableDownloadTaskImpl.TAG, RetryableDownloadTaskImpl.TAG + ".stop 结束任务执行(主线程发起)，url：" + RetryableDownloadTaskImpl.this.getUrl() + ",是否已经暂停：" + RetryableDownloadTaskImpl.this.mIsTaskStop);
                    RetryableDownloadTaskImpl.this.stopInternalImpl();
                }
            });
            return;
        }
        this.mIsTaskStop = true;
        WLFLog.d(str, str + ".stop 结束任务执行(其它线程发起)，url：" + getUrl() + ",是否已经暂停：" + this.mIsTaskStop);
        stopInternalImpl();
    }
}
