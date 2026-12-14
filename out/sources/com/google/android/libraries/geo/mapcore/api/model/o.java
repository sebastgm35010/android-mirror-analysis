package com.google.android.libraries.geo.mapcore.api.model;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak[] f3759a = new ak[0];

    public abstract int b(com.google.android.libraries.navigation.internal.adh.x xVar) throws IOException;

    protected int c(com.google.android.libraries.navigation.internal.adh.x xVar, int i7) throws IOException {
        int iB = b(xVar);
        if (i7 <= iB) {
            return i7 == 0 ? iB : i7;
        }
        throw new IOException("Buffer too small for the given number of vertices");
    }

    public int d() {
        return 0;
    }

    public int e() {
        return 0;
    }

    public int f() {
        return 0;
    }

    public final z g(com.google.android.libraries.navigation.internal.adh.x xVar) throws IOException {
        z zVar = new z();
        j(xVar, zVar);
        return zVar;
    }

    public final ak h(com.google.android.libraries.navigation.internal.adh.x xVar, int i7) throws IOException {
        return new ak(n(xVar, i7), 0, 0, 0);
    }

    public abstract void i(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, float[] fArr);

    public void j(com.google.android.libraries.navigation.internal.adh.x xVar, z zVar) throws IOException {
        int[] iArrN = n(xVar, 1);
        if (iArrN.length < 2) {
            throw new IOException("Too few vertices for getPoint");
        }
        zVar.J(iArrN[0], iArrN[1]);
    }

    public abstract void k(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int[] iArr) throws IOException;

    public void l(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int[] iArr) throws IOException {
        k(xVar, i7, iArr);
    }

    public final float[] m(com.google.android.libraries.navigation.internal.adh.x xVar, int i7) throws IOException {
        int iC = c(xVar, i7);
        float[] fArr = new float[iC + iC];
        i(xVar, 0, fArr);
        return fArr;
    }

    public int[] n(com.google.android.libraries.navigation.internal.adh.x xVar, int i7) throws IOException {
        int iC = c(xVar, i7);
        int[] iArr = new int[iC + iC];
        k(xVar, 0, iArr);
        return iArr;
    }

    public final int[] o(com.google.android.libraries.navigation.internal.adh.x xVar, int i7) throws IOException {
        int iC = c(xVar, i7);
        int[] iArr = new int[iC + iC];
        l(xVar, 0, iArr);
        return iArr;
    }
}
