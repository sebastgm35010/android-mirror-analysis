package com.liulishuo.filedownloader.download;

/* JADX INFO: loaded from: classes5.dex */
public interface ProcessCallback {
    boolean isRetry(Exception exc);

    void onCompleted(DownloadRunnable downloadRunnable, long j7, long j8);

    void onError(Exception exc);

    void onProgress(long j7);

    void onRetry(Exception exc);

    void syncProgressFromCache();
}
