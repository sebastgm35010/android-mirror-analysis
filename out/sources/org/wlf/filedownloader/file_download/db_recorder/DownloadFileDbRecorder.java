package org.wlf.filedownloader.file_download.db_recorder;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import org.wlf.filedownloader.DownloadFileInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface DownloadFileDbRecorder extends Record {
    @Nullable
    DownloadFileInfo getDownloadFile(String str);

    @Nullable
    DownloadFileInfo getDownloadFileBySavePath(String str);

    @NonNull
    List<DownloadFileInfo> getDownloadFiles();
}
