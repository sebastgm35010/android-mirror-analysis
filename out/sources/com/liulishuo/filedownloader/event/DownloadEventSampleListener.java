package com.liulishuo.filedownloader.event;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadEventSampleListener extends IDownloadListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final IEventListener f44943i;

    public interface IEventListener {
        boolean callback(IDownloadEvent iDownloadEvent);
    }

    public DownloadEventSampleListener(IEventListener iEventListener) {
        this.f44943i = iEventListener;
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadListener
    public boolean callback(IDownloadEvent iDownloadEvent) {
        IEventListener iEventListener = this.f44943i;
        return iEventListener != null && iEventListener.callback(iDownloadEvent);
    }
}
