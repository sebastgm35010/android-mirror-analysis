package com.mapbox.common.experimental;

/* JADX INFO: loaded from: classes5.dex */
public enum DeferredDeliveryOverflowPolicy {
    DISCARD_INCOMING,
    RETIRE_OLDEST;

    private int getValue() {
        return ordinal();
    }
}
