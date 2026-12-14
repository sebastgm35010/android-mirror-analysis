package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.util.FileDownloadLog;

/* JADX INFO: loaded from: classes5.dex */
public abstract class IDownloadEvent {
    public Runnable callback = null;
    protected final String id;

    public IDownloadEvent(String str) {
        this.id = str;
    }

    public final String getId() {
        return this.id;
    }

    public IDownloadEvent(String str, boolean z6) {
        this.id = str;
        if (z6) {
            FileDownloadLog.w(this, "do not handle ORDER any more, %s", str);
        }
    }
}
