package com.google.android.libraries.geo.mapcore.renderer;

import androidx.tracing.Trace;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
final class en {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4992e;

    public en(int i7, int i8, int i9, int i10) {
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        this.f4988a = new c((int) Math.floor(((double) i7) / ((double) i9)), (int) Math.floor(((double) i8) / ((double) i10)));
        this.f4989b = i9;
        this.f4990c = i10;
        this.f4992e = i7;
        this.f4991d = 2048;
    }

    public final int a(int i7, int i8) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TextureAtlas2Impl.allocateBlock");
        int i9 = -1;
        if (i7 > 0) {
            try {
                if (i7 <= this.f4992e && i8 > 0) {
                    int iCeil = (int) Math.ceil(((double) i7) / ((double) this.f4989b));
                    int iCeil2 = (int) Math.ceil(((double) i8) / ((double) this.f4990c));
                    int iA = this.f4988a.a(iCeil, iCeil2);
                    if (iA != -1) {
                        i9 = iA;
                    } else {
                        int iF = f() + 256;
                        if (iF <= this.f4991d) {
                            int iFloor = (int) Math.floor(((double) iF) / ((double) this.f4990c));
                            c cVar = this.f4988a;
                            int i10 = iFloor - cVar.f4703b;
                            com.google.android.libraries.navigation.internal.ya.ar.k(i10 > 0);
                            int i11 = cVar.f4703b;
                            int i12 = i10 + i11;
                            BitSet bitSet = new BitSet(i12);
                            bitSet.or(cVar.f4704c);
                            cVar.f4704c = bitSet;
                            BitSet bitSet2 = new BitSet(cVar.f4702a * i12);
                            bitSet2.or(cVar.f4705d);
                            cVar.f4705d = bitSet2;
                            int[] iArrCopyOf = Arrays.copyOf(cVar.f4711j, i12);
                            cVar.f4711j = iArrCopyOf;
                            Arrays.fill(iArrCopyOf, i11, i12, -1);
                            cVar.f4703b = i12;
                            int iA2 = this.f4988a.a(iCeil, iCeil2);
                            if (iA2 != -1) {
                                i9 = iA2;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (dVarB != null) {
            Trace.endSection();
        }
        return i9;
    }

    public final int b() {
        return this.f4988a.f4714m;
    }

    public final int c() {
        return this.f4988a.f4703b * this.f4990c;
    }

    public final int d(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 >= 0);
        return this.f4988a.e(i7) * this.f4989b;
    }

    public final int e(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 >= 0);
        return this.f4988a.f(i7) * this.f4990c;
    }

    public final int f() {
        return ((int) Math.ceil(((double) c()) / 256.0d)) * 256;
    }
}
