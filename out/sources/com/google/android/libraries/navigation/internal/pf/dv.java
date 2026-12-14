package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
enum dv {
    UNPLACED(false, false, false),
    TRUMPED(false, false, true),
    PLACED_IN_IMPRESSED_AREA(true, true, false),
    PLACED_OUTSIDE_IMPRESSED_AREA(true, false, false);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31740g;

    dv(boolean z6, boolean z7, boolean z8) {
        this.f31738e = z6;
        this.f31739f = z7;
        this.f31740g = z8;
    }
}
