package com.mapbox.navigator;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes5.dex */
public enum RoadObjectType {
    INCIDENT("Incident"),
    TOLL_COLLECTION_POINT("TollCollectionPoint"),
    BORDER_CROSSING("BorderCrossing"),
    TUNNEL("Tunnel"),
    RESTRICTED_AREA("RestrictedArea"),
    SERVICE_AREA("ServiceArea"),
    BRIDGE("Bridge"),
    RAILWAY_CROSSING("RailwayCrossing"),
    JCT("Jct"),
    IC("Ic"),
    CUSTOM(TypedValues.Custom.NAME),
    NOTIFICATION("Notification"),
    MERGING_AREA("MergingArea");

    private String str;

    RoadObjectType(String str) {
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
