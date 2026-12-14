package com.mapbox.maps;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public enum ResponseErrorReason {
    NOT_FOUND,
    SERVER,
    CONNECTION,
    RATE_LIMIT,
    OTHER;

    private int getValue() {
        return ordinal();
    }
}
