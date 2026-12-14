package com.mapbox.navigator.match.openlr;

import com.mapbox.navigation.base.trip.model.eh.OpenLRStandard;

/* JADX INFO: loaded from: classes5.dex */
public enum Standard {
    TOM_TOM("TomTom"),
    TPEG(OpenLRStandard.TPEG);

    private String str;

    Standard(String str) {
        this.str = str;
    }

    private int getValue() {
        return ordinal();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
