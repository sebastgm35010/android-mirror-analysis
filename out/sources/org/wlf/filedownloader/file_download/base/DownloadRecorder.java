package org.wlf.filedownloader.file_download.base;

import androidx.annotation.Nullable;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.file_download.DetectUrlFileInfo;
import org.wlf.filedownloader.file_download.db_recorder.DownloadFileDbRecorder;

/* JADX INFO: loaded from: classes8.dex */
public interface DownloadRecorder extends DownloadFileDbRecorder {
    @Nullable
    DownloadFileInfo createDownloadFileInfo(DetectUrlFileInfo detectUrlFileInfo);

    void resetDownloadFile(String str, boolean z6) throws Exception;

    void resetDownloadSize(String str, long j7) throws Exception;

    void updateDownloadFileInfo(String str, DownloadFileInfo downloadFileInfo);
}
