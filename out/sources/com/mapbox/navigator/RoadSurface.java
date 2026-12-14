package com.mapbox.navigator;

/* JADX INFO: loaded from: classes5.dex */
public enum RoadSurface {
    PAVED_SMOOTH,
    PAVED,
    PAVED_ROUGH,
    COMPACTED,
    DIRT,
    GRAVEL,
    PATH,
    IMPASSABLE;

    private int getValue() {
        return ordinal();
    }
}
