package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import com.google.android.libraries.navigation.internal.afa.de;

/* JADX INFO: loaded from: classes4.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f3923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3924b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f3927e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ p f3930h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final de f3928f = new de(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3929g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f3925c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f3926d = 32;

    public k(p pVar, byte[] bArr, int i7, int i8) {
        this.f3930h = pVar;
        this.f3923a = bArr;
        this.f3927e = i8;
    }

    public final void a(int i7) {
        int i8 = this.f3924b;
        byte[] bArr = this.f3923a;
        bArr[i8] = (byte) ((i7 >> 24) & 255);
        bArr[i8 + 1] = (byte) ((i7 >> 16) & 255);
        bArr[i8 + 2] = (byte) ((i7 >> 8) & 255);
        this.f3924b = i8 + 4;
        bArr[i8 + 3] = (byte) (i7 & 255);
    }
}
