package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.model.FileDownloadModel;

/* JADX INFO: loaded from: classes5.dex */
public interface IThreadPoolMonitor {
    int findRunningTaskIdBySameTempPath(String str, int i7);

    boolean isDownloading(FileDownloadModel fileDownloadModel);
}
