package com.mapbox.common;

/* JADX INFO: loaded from: classes5.dex */
public enum DownloadState {
    PENDING,
    DOWNLOADING,
    FAILED,
    FINISHED;

    private int getValue() {
        return ordinal();
    }
}
