package com.google.android.libraries.navigation.internal.ec;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    MAP,
    DIRECTIONS_TWO_WHEELER,
    DIRECTIONS_DRIVE,
    DIRECTIONS_WALK,
    DIRECTIONS_BICYCLE,
    DIRECTIONS_TAXI,
    NAVIGATION(true),
    NAVIGATION_CUSTOM_3D_CHEVRON(true),
    SAFETY_OFF_ROUTE_DRIVE(true),
    NONE,
    INCOGNITO(true),
    LITE_NAV(true);


    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f23673m;

    c() {
        this(false);
    }

    c(boolean z6) {
        this.f23673m = z6;
    }
}
