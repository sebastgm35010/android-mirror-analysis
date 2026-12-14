package org.wlf.filedownloader.file_rename;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.FileUtils;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.FailReason;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.listener.OnRenameDownloadFileListener;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.DownloadFileUtil;

/* JADX INFO: loaded from: classes8.dex */
class RenameDownloadFileTask implements Runnable {
    private static final String TAG = "RenameDownloadFileTask";
    private boolean includedSuffix;
    private DownloadFileRenamer mDownloadFileRenamer;

    @NonNull
    private AtomicBoolean mIsNotifyFinish = new AtomicBoolean(false);
    private String mNewFileName;
    private OnRenameDownloadFileListener mOnRenameDownloadFileListener;
    private String mUrl;

    public RenameDownloadFileTask(String str, String str2, boolean z6, DownloadFileRenamer downloadFileRenamer) {
        this.mUrl = str;
        this.mNewFileName = str2;
        this.includedSuffix = z6;
        this.mDownloadFileRenamer = downloadFileRenamer;
    }

    private boolean checkNewFileExist(@Nullable File file) {
        if (file != null && file.exists()) {
            return true;
        }
        List<DownloadFileInfo> downloadFiles = this.mDownloadFileRenamer.getDownloadFiles();
        if (CollectionUtil.isEmpty(downloadFiles)) {
            return false;
        }
        for (DownloadFileInfo downloadFileInfo : downloadFiles) {
            if (downloadFileInfo != null) {
                String filePath = downloadFileInfo.getFilePath();
                if (!TextUtils.isEmpty(filePath) && file != null && filePath.equals(file.getAbsolutePath())) {
                    return true;
                }
            }
        }
        return false;
    }

    private void notifyFailed(DownloadFileInfo downloadFileInfo, OnRenameDownloadFileListener.RenameDownloadFileFailReason renameDownloadFileFailReason) {
        OnRenameDownloadFileListener onRenameDownloadFileListener;
        if (this.mIsNotifyFinish.get() || !this.mIsNotifyFinish.compareAndSet(false, true) || (onRenameDownloadFileListener = this.mOnRenameDownloadFileListener) == null) {
            return;
        }
        OnRenameDownloadFileListener.MainThreadHelper.onRenameDownloadFileFailed(downloadFileInfo, renameDownloadFileFailReason, onRenameDownloadFileListener);
    }

    private void notifyPrepared(DownloadFileInfo downloadFileInfo) {
        OnRenameDownloadFileListener onRenameDownloadFileListener = this.mOnRenameDownloadFileListener;
        if (onRenameDownloadFileListener == null) {
            return;
        }
        OnRenameDownloadFileListener.MainThreadHelper.onRenameDownloadFilePrepared(downloadFileInfo, onRenameDownloadFileListener);
    }

    private void notifySuccess(DownloadFileInfo downloadFileInfo) {
        OnRenameDownloadFileListener onRenameDownloadFileListener;
        if (this.mIsNotifyFinish.get() || !this.mIsNotifyFinish.compareAndSet(false, true) || (onRenameDownloadFileListener = this.mOnRenameDownloadFileListener) == null) {
            return;
        }
        OnRenameDownloadFileListener.MainThreadHelper.onRenameDownloadFileSuccess(downloadFileInfo, onRenameDownloadFileListener);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x037c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0399  */
    /* JADX WARN: Code duplicated, block: B:89:0x03cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x037c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0399, please report this as an issue */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        DownloadFileInfo downloadFile;
        boolean zRenameTo;
        int iLastIndexOf;
        OnRenameDownloadFileListener.RenameDownloadFileFailReason renameDownloadFileFailReason = null;
        onRenameDownloadFileFailReason = null;
        onRenameDownloadFileFailReason = null;
        OnRenameDownloadFileListener.OnRenameDownloadFileFailReason onRenameDownloadFileFailReason = null;
        renameDownloadFileFailReason = null;
        DownloadFileInfo downloadFileInfo = null;
        try {
            downloadFile = this.mDownloadFileRenamer.getDownloadFile(this.mUrl);
            try {
                try {
                    if (!DownloadFileUtil.isLegal(downloadFile)) {
                        OnRenameDownloadFileListener.OnRenameDownloadFileFailReason onRenameDownloadFileFailReason2 = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, "the download file is not exist !", OnRenameDownloadFileListener.RenameDownloadFileFailReason.TYPE_FILE_RECORD_IS_NOT_EXIST);
                        notifyFailed(downloadFile, onRenameDownloadFileFailReason2);
                        String str = TAG;
                        WLFLog.d(str, str + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason2.getType());
                        WLFLog.d(str, str + ".run 重命名任务【已结束】，是否有异常：false，url：" + this.mUrl);
                        return;
                    }
                    notifyPrepared(downloadFile);
                    if (!DownloadFileUtil.canRename(downloadFile)) {
                        OnRenameDownloadFileListener.OnRenameDownloadFileFailReason onRenameDownloadFileFailReason3 = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, "the download file status error !", OnRenameDownloadFileListener.RenameDownloadFileFailReason.TYPE_FILE_STATUS_ERROR);
                        notifyFailed(downloadFile, onRenameDownloadFileFailReason3);
                        String str2 = TAG;
                        WLFLog.d(str2, str2 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason3.getType());
                        WLFLog.d(str2, str2 + ".run 重命名任务【已结束】，是否有异常：false，url：" + this.mUrl);
                        return;
                    }
                    String fileDir = downloadFile.getFileDir();
                    String fileName = downloadFile.getFileName();
                    String strSubstring = "";
                    if (fileName != null && fileName.contains(FileUtils.FILE_EXTENSION_SEPARATOR) && (iLastIndexOf = fileName.lastIndexOf(FileUtils.FILE_EXTENSION_SEPARATOR)) != -1) {
                        strSubstring = fileName.substring(iLastIndexOf, fileName.length());
                    }
                    if (!this.includedSuffix) {
                        this.mNewFileName += strSubstring;
                    }
                    File file = new File(fileDir, this.mNewFileName);
                    if (TextUtils.isEmpty(this.mNewFileName)) {
                        OnRenameDownloadFileListener.OnRenameDownloadFileFailReason onRenameDownloadFileFailReason4 = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, "new file name is empty !", OnRenameDownloadFileListener.RenameDownloadFileFailReason.TYPE_NEW_FILE_NAME_IS_EMPTY);
                        notifyFailed(downloadFile, onRenameDownloadFileFailReason4);
                        String str3 = TAG;
                        WLFLog.d(str3, str3 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason4.getType());
                        WLFLog.d(str3, str3 + ".run 重命名任务【已结束】，是否有异常：false，url：" + this.mUrl);
                        return;
                    }
                    if (checkNewFileExist(file)) {
                        OnRenameDownloadFileListener.OnRenameDownloadFileFailReason onRenameDownloadFileFailReason5 = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, "the new file has been exist !", OnRenameDownloadFileListener.RenameDownloadFileFailReason.TYPE_NEW_FILE_HAS_BEEN_EXIST);
                        notifyFailed(downloadFile, onRenameDownloadFileFailReason5);
                        String str4 = TAG;
                        WLFLog.d(str4, str4 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason5.getType());
                        WLFLog.d(str4, str4 + ".run 重命名任务【已结束】，是否有异常：false，url：" + this.mUrl);
                        return;
                    }
                    try {
                        this.mDownloadFileRenamer.renameDownloadFile(downloadFile.getUrl(), this.mNewFileName);
                        if (DownloadFileUtil.isCompleted(downloadFile) && !TextUtils.isEmpty(fileName)) {
                            File file2 = new File(fileDir, fileName);
                            if (file2.exists()) {
                                zRenameTo = file2.renameTo(file);
                            } else {
                                onRenameDownloadFileFailReason = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, "the original file not exist !", OnRenameDownloadFileListener.RenameDownloadFileFailReason.TYPE_ORIGINAL_FILE_NOT_EXIST);
                                zRenameTo = false;
                            }
                            if (!zRenameTo) {
                                try {
                                    this.mDownloadFileRenamer.renameDownloadFile(downloadFile.getUrl(), fileName);
                                } catch (Exception e7) {
                                    WLFLog.e(TAG, e7);
                                    try {
                                        this.mDownloadFileRenamer.renameDownloadFile(downloadFile.getUrl(), fileName);
                                    } catch (Exception e8) {
                                        WLFLog.e(TAG, e8);
                                    }
                                }
                                if (onRenameDownloadFileFailReason == null) {
                                    onRenameDownloadFileFailReason = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, "rename file in file system failed !", FailReason.TYPE_UNKNOWN);
                                }
                                notifyFailed(downloadFile, onRenameDownloadFileFailReason);
                                String str5 = TAG;
                                WLFLog.d(str5, str5 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason.getType());
                                WLFLog.d(str5, str5 + ".run 重命名任务【已结束】，是否有异常：false，url：" + this.mUrl);
                                return;
                            }
                        }
                        if (onRenameDownloadFileFailReason == null) {
                            notifySuccess(downloadFile);
                            String str6 = TAG;
                            WLFLog.d(str6, str6 + ".run 重命名成功，url：" + this.mUrl);
                        } else {
                            notifyFailed(downloadFile, onRenameDownloadFileFailReason);
                            String str7 = TAG;
                            WLFLog.d(str7, str7 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason.getType());
                        }
                        String str8 = TAG;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str8);
                        sb.append(".run 重命名任务【已结束】，是否有异常：");
                        sb.append(onRenameDownloadFileFailReason == null);
                        sb.append("，url：");
                        sb.append(this.mUrl);
                        WLFLog.d(str8, sb.toString());
                    } catch (Exception e9) {
                        String str9 = TAG;
                        WLFLog.e(str9, e9);
                        OnRenameDownloadFileListener.OnRenameDownloadFileFailReason onRenameDownloadFileFailReason6 = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, "rename file in db failed !", FailReason.TYPE_UNKNOWN);
                        notifyFailed(downloadFile, onRenameDownloadFileFailReason6);
                        WLFLog.d(str9, str9 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason6.getType());
                        WLFLog.d(str9, str9 + ".run 重命名任务【已结束】，是否有异常：false，url：" + this.mUrl);
                    }
                } catch (Throwable th) {
                    th = th;
                    if (renameDownloadFileFailReason == null) {
                        notifySuccess(downloadFile);
                        String str10 = TAG;
                        WLFLog.d(str10, str10 + ".run 重命名成功，url：" + this.mUrl);
                    } else {
                        notifyFailed(downloadFile, renameDownloadFileFailReason);
                        String str11 = TAG;
                        WLFLog.d(str11, str11 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + renameDownloadFileFailReason.getType());
                    }
                    String str12 = TAG;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str12);
                    sb2.append(".run 重命名任务【已结束】，是否有异常：");
                    sb2.append(renameDownloadFileFailReason == null);
                    sb2.append("，url：");
                    sb2.append(this.mUrl);
                    WLFLog.d(str12, sb2.toString());
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                downloadFileInfo = downloadFile;
                try {
                    String str13 = TAG;
                    WLFLog.e(str13, e);
                    OnRenameDownloadFileListener.OnRenameDownloadFileFailReason onRenameDownloadFileFailReason7 = new OnRenameDownloadFileListener.OnRenameDownloadFileFailReason(this.mUrl, e);
                    notifyFailed(downloadFileInfo, onRenameDownloadFileFailReason7);
                    WLFLog.d(str13, str13 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + onRenameDownloadFileFailReason7.getType());
                    WLFLog.d(str13, str13 + ".run 重命名任务【已结束】，是否有异常：false，url：" + this.mUrl);
                } catch (Throwable th2) {
                    th = th2;
                    downloadFile = downloadFileInfo;
                    renameDownloadFileFailReason = null;
                    if (renameDownloadFileFailReason == null) {
                        notifySuccess(downloadFile);
                        String str14 = TAG;
                        WLFLog.d(str14, str14 + ".run 重命名成功，url：" + this.mUrl);
                    } else {
                        notifyFailed(downloadFile, renameDownloadFileFailReason);
                        String str15 = TAG;
                        WLFLog.d(str15, str15 + ".run 重命名失败，url：" + this.mUrl + ",failReason:" + renameDownloadFileFailReason.getType());
                    }
                    String str16 = TAG;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str16);
                    sb3.append(".run 重命名任务【已结束】，是否有异常：");
                    sb3.append(renameDownloadFileFailReason == null);
                    sb3.append("，url：");
                    sb3.append(this.mUrl);
                    WLFLog.d(str16, sb3.toString());
                    throw th;
                }
            }
        } catch (Exception e11) {
            e = e11;
        } catch (Throwable th3) {
            th = th3;
            downloadFile = null;
        }
    }

    public void setOnRenameDownloadFileListener(OnRenameDownloadFileListener onRenameDownloadFileListener) {
        this.mOnRenameDownloadFileListener = onRenameDownloadFileListener;
    }
}
