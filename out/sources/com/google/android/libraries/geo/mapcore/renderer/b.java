package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
enum b {
    NEXT,
    PREV,
    Y,
    HEIGHT,
    CELL_COUNT,
    HOLE_LIMIT;


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4587g = values().length;

    final int a(int[] iArr, int i7) {
        return iArr[(i7 * f4587g) + ordinal()];
    }

    final void b(int[] iArr, int i7, int i8) {
        iArr[(i7 * f4587g) + ordinal()] = i8;
    }
}
