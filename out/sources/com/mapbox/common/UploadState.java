package com.mapbox.common;

/* JADX INFO: loaded from: classes5.dex */
public enum UploadState {
    PENDING,
    UPLOADING,
    FAILED,
    FINISHED;

    private int getValue() {
        return ordinal();
    }
}
