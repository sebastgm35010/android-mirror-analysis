package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
enum a {
    NEXT,
    X,
    Y,
    WIDTH,
    HEIGHT;


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4487f = values().length;

    final int a(int[] iArr, int i7) {
        return iArr[(i7 * f4487f) + ordinal()];
    }

    final void b(int[] iArr, int i7, int i8) {
        iArr[(i7 * f4487f) + ordinal()] = i8;
    }
}
