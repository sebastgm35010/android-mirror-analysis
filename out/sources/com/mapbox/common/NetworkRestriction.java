package com.mapbox.common;

/* JADX INFO: loaded from: classes5.dex */
public enum NetworkRestriction {
    NONE(0),
    DISALLOW_EXPENSIVE(1),
    DISALLOW_ALL(255);

    public final int value;

    NetworkRestriction(int i7) {
        this.value = i7;
    }

    private int getValue() {
        return this.value;
    }
}
