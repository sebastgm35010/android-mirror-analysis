package org.wlf.filedownloader.file_move;

import androidx.annotation.NonNull;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.FailReason;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.listener.OnMoveDownloadFileListener;
import org.wlf.filedownloader.util.DownloadFileUtil;
import org.wlf.filedownloader.util.WLF_FileUtil;

/* JADX INFO: loaded from: classes8.dex */
class MoveDownloadFileTask implements Runnable {
    private static final String TAG = "MoveDownloadFileTask";
    private DownloadFileMover mDownloadFileMover;
    private String mNewDirPath;
    private OnMoveDownloadFileListener mOnMoveDownloadFileListener;
    private String mUrl;
    private boolean mIsSyncCallback = false;

    @NonNull
    private AtomicBoolean mIsNotifyFinish = new AtomicBoolean(false);

    public MoveDownloadFileTask(String str, String str2, DownloadFileMover downloadFileMover) {
        this.mUrl = str;
        this.mNewDirPath = str2;
        this.mDownloadFileMover = downloadFileMover;
    }

    private void notifyFailed(DownloadFileInfo downloadFileInfo, OnMoveDownloadFileListener.MoveDownloadFileFailReason moveDownloadFileFailReason) {
        OnMoveDownloadFileListener onMoveDownloadFileListener;
        if (this.mIsNotifyFinish.get() || !this.mIsNotifyFinish.compareAndSet(false, true) || (onMoveDownloadFileListener = this.mOnMoveDownloadFileListener) == null) {
            return;
        }
        if (this.mIsSyncCallback) {
            onMoveDownloadFileListener.onMoveDownloadFileFailed(downloadFileInfo, moveDownloadFileFailReason);
        } else {
            OnMoveDownloadFileListener.MainThreadHelper.onMoveDownloadFileFailed(downloadFileInfo, moveDownloadFileFailReason, onMoveDownloadFileListener);
        }
    }

    private void notifyPrepared(DownloadFileInfo downloadFileInfo) {
        OnMoveDownloadFileListener onMoveDownloadFileListener = this.mOnMoveDownloadFileListener;
        if (onMoveDownloadFileListener == null) {
            return;
        }
        if (this.mIsSyncCallback) {
            onMoveDownloadFileListener.onMoveDownloadFilePrepared(downloadFileInfo);
        } else {
            OnMoveDownloadFileListener.MainThreadHelper.onMoveDownloadFilePrepared(downloadFileInfo, onMoveDownloadFileListener);
        }
    }

    private void notifySuccess(DownloadFileInfo downloadFileInfo) {
        OnMoveDownloadFileListener onMoveDownloadFileListener;
        if (this.mIsNotifyFinish.get() || !this.mIsNotifyFinish.compareAndSet(false, true) || (onMoveDownloadFileListener = this.mOnMoveDownloadFileListener) == null) {
            return;
        }
        if (this.mIsSyncCallback) {
            onMoveDownloadFileListener.onMoveDownloadFileSuccess(downloadFileInfo);
        } else {
            OnMoveDownloadFileListener.MainThreadHelper.onMoveDownloadFileSuccess(downloadFileInfo, onMoveDownloadFileListener);
        }
    }

    public void enableSyncCallback() {
        this.mIsSyncCallback = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file;
        File file2;
        try {
            try {
                DownloadFileInfo downloadFile = this.mDownloadFileMover.getDownloadFile(this.mUrl);
                if (!DownloadFileUtil.isLegal(downloadFile)) {
                    OnMoveDownloadFileListener.OnMoveDownloadFileFailReason onMoveDownloadFileFailReason = new OnMoveDownloadFileListener.OnMoveDownloadFileFailReason(this.mUrl, "the DownloadFile is empty !", FailReason.TYPE_NULL_POINTER);
                    notifyFailed(downloadFile, onMoveDownloadFileFailReason);
                    String str = TAG;
                    WLFLog.d(str, str + ".run 移动失败，url：" + this.mUrl + ",failReason:" + onMoveDownloadFileFailReason.getType());
                    WLFLog.d(str, str + ".run 文件移动任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                notifyPrepared(downloadFile);
                if (!DownloadFileUtil.canMove(downloadFile)) {
                    OnMoveDownloadFileListener.OnMoveDownloadFileFailReason onMoveDownloadFileFailReason2 = new OnMoveDownloadFileListener.OnMoveDownloadFileFailReason(this.mUrl, "the download file status error !", OnMoveDownloadFileListener.MoveDownloadFileFailReason.TYPE_FILE_STATUS_ERROR);
                    notifyFailed(downloadFile, onMoveDownloadFileFailReason2);
                    String str2 = TAG;
                    WLFLog.d(str2, str2 + ".run 移动失败，url：" + this.mUrl + ",failReason:" + onMoveDownloadFileFailReason2.getType());
                    WLFLog.d(str2, str2 + ".run 文件移动任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                if (DownloadFileUtil.isCompleted(downloadFile)) {
                    file = new File(downloadFile.getFileDir(), downloadFile.getFileName());
                    file2 = new File(this.mNewDirPath, downloadFile.getFileName());
                } else {
                    file = new File(downloadFile.getFileDir(), downloadFile.getTempFileName());
                    file2 = new File(this.mNewDirPath, downloadFile.getTempFileName());
                }
                if (!file.exists()) {
                    OnMoveDownloadFileListener.OnMoveDownloadFileFailReason onMoveDownloadFileFailReason3 = new OnMoveDownloadFileListener.OnMoveDownloadFileFailReason(this.mUrl, "the original file does not exist !", OnMoveDownloadFileListener.MoveDownloadFileFailReason.TYPE_ORIGINAL_FILE_NOT_EXIST);
                    notifyFailed(downloadFile, onMoveDownloadFileFailReason3);
                    String str3 = TAG;
                    WLFLog.d(str3, str3 + ".run 移动失败，url：" + this.mUrl + ",failReason:" + onMoveDownloadFileFailReason3.getType());
                    WLFLog.d(str3, str3 + ".run 文件移动任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                if (file2.exists()) {
                    OnMoveDownloadFileListener.OnMoveDownloadFileFailReason onMoveDownloadFileFailReason4 = new OnMoveDownloadFileListener.OnMoveDownloadFileFailReason(this.mUrl, "the target file exist !", OnMoveDownloadFileListener.MoveDownloadFileFailReason.TYPE_TARGET_FILE_EXIST);
                    notifyFailed(downloadFile, onMoveDownloadFileFailReason4);
                    String str4 = TAG;
                    WLFLog.d(str4, str4 + ".run 移动失败，url：" + this.mUrl + ",failReason:" + onMoveDownloadFileFailReason4.getType());
                    WLFLog.d(str4, str4 + ".run 文件移动任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    return;
                }
                if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                    WLF_FileUtil.createFileParentDir(file2.getAbsolutePath());
                }
                String fileDir = downloadFile.getFileDir();
                try {
                    this.mDownloadFileMover.moveDownloadFile(downloadFile.getUrl(), this.mNewDirPath);
                    if (file.renameTo(file2)) {
                        notifySuccess(downloadFile);
                        String str5 = TAG;
                        WLFLog.d(str5, str5 + ".run 移动成功，url：" + this.mUrl);
                        WLFLog.d(str5, str5 + ".run 文件移动任务【已结束】，是否有异常：true，url：" + this.mUrl);
                        return;
                    }
                    try {
                        this.mDownloadFileMover.moveDownloadFile(downloadFile.getUrl(), fileDir);
                    } catch (Exception e7) {
                        WLFLog.e(TAG, e7);
                        try {
                            this.mDownloadFileMover.moveDownloadFile(downloadFile.getUrl(), fileDir);
                        } catch (Exception e8) {
                            WLFLog.e(TAG, e8);
                        }
                    }
                    OnMoveDownloadFileListener.OnMoveDownloadFileFailReason onMoveDownloadFileFailReason5 = new OnMoveDownloadFileListener.OnMoveDownloadFileFailReason(this.mUrl, "update record error !", OnMoveDownloadFileListener.MoveDownloadFileFailReason.TYPE_UPDATE_RECORD_ERROR);
                    notifyFailed(downloadFile, onMoveDownloadFileFailReason5);
                    String str6 = TAG;
                    WLFLog.d(str6, str6 + ".run 移动失败，url：" + this.mUrl + ",failReason:" + onMoveDownloadFileFailReason5.getType());
                    WLFLog.d(str6, str6 + ".run 文件移动任务【已结束】，是否有异常：false，url：" + this.mUrl);
                } catch (Exception e9) {
                    String str7 = TAG;
                    WLFLog.e(str7, e9);
                    OnMoveDownloadFileListener.OnMoveDownloadFileFailReason onMoveDownloadFileFailReason6 = new OnMoveDownloadFileListener.OnMoveDownloadFileFailReason(this.mUrl, "update record error !", OnMoveDownloadFileListener.MoveDownloadFileFailReason.TYPE_UPDATE_RECORD_ERROR);
                    notifyFailed(downloadFile, onMoveDownloadFileFailReason6);
                    WLFLog.d(str7, str7 + ".run 移动失败，url：" + this.mUrl + ",failReason:" + onMoveDownloadFileFailReason6.getType());
                    WLFLog.d(str7, str7 + ".run 文件移动任务【已结束】，是否有异常：false，url：" + this.mUrl);
                }
            } catch (Exception e10) {
                String str8 = TAG;
                WLFLog.e(str8, e10);
                OnMoveDownloadFileListener.OnMoveDownloadFileFailReason onMoveDownloadFileFailReason7 = new OnMoveDownloadFileListener.OnMoveDownloadFileFailReason(this.mUrl, e10);
                notifyFailed(null, onMoveDownloadFileFailReason7);
                WLFLog.d(str8, str8 + ".run 移动失败，url：" + this.mUrl + ",failReason:" + onMoveDownloadFileFailReason7.getType());
                WLFLog.d(str8, str8 + ".run 文件移动任务【已结束】，是否有异常：false，url：" + this.mUrl);
            }
        } catch (Throwable th) {
            notifySuccess(null);
            String str9 = TAG;
            WLFLog.d(str9, str9 + ".run 移动成功，url：" + this.mUrl);
            WLFLog.d(str9, str9 + ".run 文件移动任务【已结束】，是否有异常：true，url：" + this.mUrl);
            throw th;
        }
    }

    public void setOnMoveDownloadFileListener(OnMoveDownloadFileListener onMoveDownloadFileListener) {
        this.mOnMoveDownloadFileListener = onMoveDownloadFileListener;
    }
}
