package com.google.android.libraries.navigation.internal.db;

/* JADX INFO: loaded from: classes4.dex */
public enum a {
    TRAFFIC(true, true),
    BICYCLING(true, true),
    TRANSIT(true, true),
    SATELLITE(true, false),
    TERRAIN(true, false),
    REALTIME(true, true),
    STREETVIEW(false, true),
    THREE_DIMENSIONAL(false, true),
    COVID19(false, true),
    AIR_QUALITY(false, true),
    WILDFIRES(false, true),
    UNKNOWN(false, false);


    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f22417m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f22418n;

    a(boolean z6, boolean z7) {
        this.f22417m = z6;
        this.f22418n = z7;
    }
}
