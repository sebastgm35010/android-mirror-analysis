package org.wlf.filedownloader.file_delete;

import androidx.annotation.NonNull;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.FailReason;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.listener.OnDeleteDownloadFileListener;
import org.wlf.filedownloader.util.DownloadFileUtil;

/* JADX INFO: loaded from: classes8.dex */
class DeleteDownloadFileTask implements Runnable {
    private static final String TAG = "DeleteDownloadFileTask";
    private boolean mDeleteDownloadedFileInPath;
    private DownloadFileDeleter mDownloadFileDeleter;
    private OnDeleteDownloadFileListener mOnDeleteDownloadFileListener;
    private String mUrl;
    private boolean mIsSyncCallback = false;

    @NonNull
    private AtomicBoolean mIsNotifyFinish = new AtomicBoolean(false);

    public DeleteDownloadFileTask(String str, boolean z6, DownloadFileDeleter downloadFileDeleter) {
        this.mUrl = str;
        this.mDeleteDownloadedFileInPath = z6;
        this.mDownloadFileDeleter = downloadFileDeleter;
    }

    private void notifyFailed(DownloadFileInfo downloadFileInfo, OnDeleteDownloadFileListener.DeleteDownloadFileFailReason deleteDownloadFileFailReason) {
        OnDeleteDownloadFileListener onDeleteDownloadFileListener;
        if (this.mIsNotifyFinish.get() || !this.mIsNotifyFinish.compareAndSet(false, true) || (onDeleteDownloadFileListener = this.mOnDeleteDownloadFileListener) == null) {
            return;
        }
        if (this.mIsSyncCallback) {
            onDeleteDownloadFileListener.onDeleteDownloadFileFailed(downloadFileInfo, deleteDownloadFileFailReason);
        } else {
            OnDeleteDownloadFileListener.MainThreadHelper.onDeleteDownloadFileFailed(downloadFileInfo, deleteDownloadFileFailReason, onDeleteDownloadFileListener);
        }
    }

    private void notifyPrepared(DownloadFileInfo downloadFileInfo) {
        OnDeleteDownloadFileListener onDeleteDownloadFileListener = this.mOnDeleteDownloadFileListener;
        if (onDeleteDownloadFileListener == null) {
            return;
        }
        if (this.mIsSyncCallback) {
            onDeleteDownloadFileListener.onDeleteDownloadFilePrepared(downloadFileInfo);
        } else {
            OnDeleteDownloadFileListener.MainThreadHelper.onDeleteDownloadFilePrepared(downloadFileInfo, onDeleteDownloadFileListener);
        }
    }

    private void notifySuccess(DownloadFileInfo downloadFileInfo) {
        OnDeleteDownloadFileListener onDeleteDownloadFileListener;
        if (this.mIsNotifyFinish.get() || !this.mIsNotifyFinish.compareAndSet(false, true) || (onDeleteDownloadFileListener = this.mOnDeleteDownloadFileListener) == null) {
            return;
        }
        if (this.mIsSyncCallback) {
            onDeleteDownloadFileListener.onDeleteDownloadFileSuccess(downloadFileInfo);
        } else {
            OnDeleteDownloadFileListener.MainThreadHelper.onDeleteDownloadFileSuccess(downloadFileInfo, onDeleteDownloadFileListener);
        }
    }

    public void enableSyncCallback() {
        this.mIsSyncCallback = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        StringBuilder sb;
        boolean zDelete;
        try {
            try {
                DownloadFileInfo downloadFile = this.mDownloadFileDeleter.getDownloadFile(this.mUrl);
                if (!DownloadFileUtil.isLegal(downloadFile)) {
                    OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason onDeleteDownloadFileFailReason = new OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason(this.mUrl, "the download file not exist !", OnDeleteDownloadFileListener.DeleteDownloadFileFailReason.TYPE_FILE_RECORD_IS_NOT_EXIST);
                    notifyFailed(downloadFile, onDeleteDownloadFileFailReason);
                    String str2 = TAG;
                    WLFLog.d(str2, str2 + ".run 删除失败，url：" + this.mUrl + "，failReason:" + onDeleteDownloadFileFailReason.getType());
                    WLFLog.d(str2, str2 + ".run 文件删除任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                notifyPrepared(downloadFile);
                if (!DownloadFileUtil.canDelete(downloadFile)) {
                    OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason onDeleteDownloadFileFailReason2 = new OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason(this.mUrl, "the download file status error !", OnDeleteDownloadFileListener.DeleteDownloadFileFailReason.TYPE_FILE_STATUS_ERROR);
                    notifyFailed(downloadFile, onDeleteDownloadFileFailReason2);
                    String str3 = TAG;
                    WLFLog.d(str3, str3 + ".run 删除失败，url：" + this.mUrl + "，failReason:" + onDeleteDownloadFileFailReason2.getType());
                    WLFLog.d(str3, str3 + ".run 文件删除任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                try {
                    this.mDownloadFileDeleter.deleteDownloadFile(this.mUrl);
                    zDelete = true;
                } catch (Exception e7) {
                    WLFLog.e(TAG, e7);
                    zDelete = false;
                }
                if (!zDelete) {
                    OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason onDeleteDownloadFileFailReason3 = new OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason(this.mUrl, "delete file in record failed !", FailReason.TYPE_UNKNOWN);
                    notifyFailed(downloadFile, onDeleteDownloadFileFailReason3);
                    String str4 = TAG;
                    WLFLog.d(str4, str4 + ".run 删除失败，url：" + this.mUrl + "，failReason:" + onDeleteDownloadFileFailReason3.getType());
                    WLFLog.d(str4, str4 + ".run 文件删除任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                str = TAG;
                WLFLog.d(str, str + ".run 数据库删除成功url：" + this.mUrl);
                if (this.mDeleteDownloadedFileInPath) {
                    File file = new File(downloadFile.getFileDir(), downloadFile.getFileName());
                    if (file.exists()) {
                        zDelete = file.delete();
                    } else {
                        File file2 = new File(downloadFile.getFileDir(), downloadFile.getTempFileName());
                        if (file2.exists()) {
                            zDelete = file2.delete();
                        }
                    }
                }
                if (!zDelete) {
                    OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason onDeleteDownloadFileFailReason4 = new OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason(this.mUrl, "delete file in path failed !", FailReason.TYPE_UNKNOWN);
                    notifyFailed(downloadFile, onDeleteDownloadFileFailReason4);
                    WLFLog.d(str, str + ".run 删除失败，url：" + this.mUrl + "，failReason:" + onDeleteDownloadFileFailReason4.getType());
                    WLFLog.d(str, str + ".run 文件删除任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                WLFLog.d(str, str + ".run 文件删除成功url：" + this.mUrl);
                notifySuccess(downloadFile);
                WLFLog.d(str, str + ".run 删除成功，url：" + this.mUrl);
                sb = new StringBuilder();
                sb.append(str);
                sb.append(".run 文件删除任务【已结束】，是否有异常：");
                sb.append(true);
                sb.append("，url：");
                sb.append(this.mUrl);
                WLFLog.d(str, sb.toString());
            } catch (Exception e8) {
                str = TAG;
                WLFLog.e(str, e8);
                OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason onDeleteDownloadFileFailReason5 = new OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason(this.mUrl, e8);
                notifyFailed(null, onDeleteDownloadFileFailReason5);
                WLFLog.d(str, str + ".run 删除失败，url：" + this.mUrl + "，failReason:" + onDeleteDownloadFileFailReason5.getType());
                sb = new StringBuilder();
                sb.append(str);
                sb.append(".run 文件删除任务【已结束】，是否有异常：");
                sb.append(false);
            }
        } catch (Throwable th) {
            notifySuccess(null);
            String str5 = TAG;
            WLFLog.d(str5, str5 + ".run 删除成功，url：" + this.mUrl);
            WLFLog.d(str5, str5 + ".run 文件删除任务【已结束】，是否有异常：true，url：" + this.mUrl);
            throw th;
        }
    }

    public void setOnDeleteDownloadFileListener(OnDeleteDownloadFileListener onDeleteDownloadFileListener) {
        this.mOnDeleteDownloadFileListener = onDeleteDownloadFileListener;
    }
}
