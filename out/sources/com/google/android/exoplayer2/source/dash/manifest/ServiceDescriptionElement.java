package com.google.android.exoplayer2.source.dash.manifest;

/* JADX INFO: loaded from: classes3.dex */
public final class ServiceDescriptionElement {
    public final long maxOffsetMs;
    public final float maxPlaybackSpeed;
    public final long minOffsetMs;
    public final float minPlaybackSpeed;
    public final long targetOffsetMs;

    public ServiceDescriptionElement(long j7, long j8, long j9, float f7, float f8) {
        this.targetOffsetMs = j7;
        this.minOffsetMs = j8;
        this.maxOffsetMs = j9;
        this.minPlaybackSpeed = f7;
        this.maxPlaybackSpeed = f8;
    }
}
