package org.wlf.filedownloader.file_download.base;

import androidx.annotation.Nullable;
import org.wlf.filedownloader.base.Stoppable;

/* JADX INFO: loaded from: classes8.dex */
public interface DownloadTask extends Runnable, Stoppable {
    @Nullable
    String getSavePath();

    @Nullable
    String getUrl();

    void setOnStopFileDownloadTaskListener(OnStopFileDownloadTaskListener onStopFileDownloadTaskListener);

    void setOnTaskRunFinishListener(OnTaskRunFinishListener onTaskRunFinishListener);
}
