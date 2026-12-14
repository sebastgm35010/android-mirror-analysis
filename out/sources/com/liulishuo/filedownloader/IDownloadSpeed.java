package com.liulishuo.filedownloader;

/* JADX INFO: loaded from: classes5.dex */
public interface IDownloadSpeed {

    public interface Lookup {
        int getSpeed();

        void setMinIntervalUpdateSpeed(int i7);
    }

    public interface Monitor {
        void end(long j7);

        void reset();

        void start(long j7);

        void update(long j7);
    }
}
