package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final Timeline timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(Timeline timeline, int i7, long j7) {
        this.timeline = timeline;
        this.windowIndex = i7;
        this.positionMs = j7;
    }
}
