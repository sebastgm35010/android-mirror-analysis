package com.mapbox.common;

/* JADX INFO: loaded from: classes5.dex */
public enum ResourceLoadFlags {
    NONE(0),
    CRITICAL(1),
    ACCEPT_EXPIRED(2),
    FORCE_LOAD(4),
    SKIP_DATA_LOADING(8),
    SKIP_DATA_TRANSFER(24),
    FORCE_EXPIRED(32);

    public final int value;

    ResourceLoadFlags(int i7) {
        this.value = i7;
    }

    private int getValue() {
        return this.value;
    }
}
