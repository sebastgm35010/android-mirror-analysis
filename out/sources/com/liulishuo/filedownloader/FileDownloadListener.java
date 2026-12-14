package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.util.FileDownloadLog;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FileDownloadListener {
    public FileDownloadListener() {
    }

    protected void blockComplete(BaseDownloadTask baseDownloadTask) throws Throwable {
    }

    protected abstract void completed(BaseDownloadTask baseDownloadTask);

    protected void connected(BaseDownloadTask baseDownloadTask, String str, boolean z6, int i7, int i8) {
    }

    protected abstract void error(BaseDownloadTask baseDownloadTask, Throwable th);

    protected boolean isInvalid() {
        return false;
    }

    protected abstract void paused(BaseDownloadTask baseDownloadTask, int i7, int i8);

    protected abstract void pending(BaseDownloadTask baseDownloadTask, int i7, int i8);

    protected abstract void progress(BaseDownloadTask baseDownloadTask, int i7, int i8);

    protected void retry(BaseDownloadTask baseDownloadTask, Throwable th, int i7, int i8) {
    }

    protected void started(BaseDownloadTask baseDownloadTask) {
    }

    protected abstract void warn(BaseDownloadTask baseDownloadTask);

    public FileDownloadListener(int i7) {
        FileDownloadLog.w(this, "not handle priority any more", new Object[0]);
    }
}
