package com.mapbox.common;

/* JADX INFO: loaded from: classes5.dex */
public enum ResourceLoadErrorType {
    ERRORED,
    UNSATISFIED,
    CANCELED,
    INVALID_ARGUMENT;

    private int getValue() {
        return ordinal();
    }
}
