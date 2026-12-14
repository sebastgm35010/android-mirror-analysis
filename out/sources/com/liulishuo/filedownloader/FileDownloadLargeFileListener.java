package com.liulishuo.filedownloader;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FileDownloadLargeFileListener extends FileDownloadListener {
    public FileDownloadLargeFileListener() {
    }

    @Override // com.liulishuo.filedownloader.FileDownloadListener
    protected void connected(BaseDownloadTask baseDownloadTask, String str, boolean z6, int i7, int i8) {
    }

    @Override // com.liulishuo.filedownloader.FileDownloadListener
    protected void paused(BaseDownloadTask baseDownloadTask, int i7, int i8) {
    }

    protected abstract void paused(BaseDownloadTask baseDownloadTask, long j7, long j8);

    @Override // com.liulishuo.filedownloader.FileDownloadListener
    protected void pending(BaseDownloadTask baseDownloadTask, int i7, int i8) {
    }

    protected abstract void pending(BaseDownloadTask baseDownloadTask, long j7, long j8);

    @Override // com.liulishuo.filedownloader.FileDownloadListener
    protected void progress(BaseDownloadTask baseDownloadTask, int i7, int i8) {
    }

    protected abstract void progress(BaseDownloadTask baseDownloadTask, long j7, long j8);

    @Override // com.liulishuo.filedownloader.FileDownloadListener
    protected void retry(BaseDownloadTask baseDownloadTask, Throwable th, int i7, int i8) {
    }

    public FileDownloadLargeFileListener(int i7) {
        super(i7);
    }

    protected void connected(BaseDownloadTask baseDownloadTask, String str, boolean z6, long j7, long j8) {
    }

    protected void retry(BaseDownloadTask baseDownloadTask, Throwable th, int i7, long j7) {
    }
}
