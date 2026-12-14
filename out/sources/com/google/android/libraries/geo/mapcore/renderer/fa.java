package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public abstract class fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f5049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5051c;

    public fa(int i7, int i8, int i9, int i10) {
        com.google.android.libraries.navigation.internal.ya.ar.g(i10 % i8 == 0, "Misaligned data; vertices are %s bytes but data is %s-byte aligned", i10, i8);
        com.google.android.libraries.navigation.internal.ya.ar.d(i10 % 4 == 0, "Vertex size must be a multiple of integer size; got %s", i10);
        int i11 = i7 * i8;
        int i12 = i9 * i10;
        if (i11 < i12) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.m(i10, i9, i11, "Byte capacity ", ", count ", ", size in bytes "));
        }
        this.f5050b = i9;
        this.f5051c = i10;
        this.f5049a = i12 / i8;
    }

    public abstract bs a(br brVar, String str);

    public abstract bs b(br brVar, String str, bm bmVar, int i7);
}
