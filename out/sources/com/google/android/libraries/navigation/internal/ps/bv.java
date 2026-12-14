package com.google.android.libraries.navigation.internal.ps;

import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.common.primitives.UnsignedBytes;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bv {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f32580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f32581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f32582k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f32583l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final bv f32584m;

    static {
        int i7 = com.google.android.libraries.navigation.internal.ace.cg.f11665a;
        if (i7 == 0) {
            throw null;
        }
        f32580i = i7;
        int i8 = com.google.android.libraries.navigation.internal.ace.cg.f11666b;
        if (i8 == 0) {
            throw null;
        }
        f32581j = i8;
        int i9 = com.google.android.libraries.navigation.internal.ace.cg.f11669e;
        if (i9 == 0) {
            throw null;
        }
        f32582k = i9;
        int i10 = com.google.android.libraries.navigation.internal.ace.cg.f11668d;
        if (i10 == 0) {
            throw null;
        }
        f32583l = i10;
        f32584m = i(ViewCompat.MEASURED_STATE_MASK, Integer.MAX_VALUE, 12, 2.8f, 1.0f, 0.0f, 0, false);
    }

    public static bv i(int i7, int i8, int i9, float f7, float f8, float f9, int i10, boolean z6) {
        n nVar = new n();
        nVar.f32747a = i7;
        int i11 = nVar.f32753g | 1;
        nVar.f32748b = i8;
        nVar.f32753g = (byte) (((byte) i11) | 2);
        nVar.c(i9);
        nVar.f32749c = f7;
        int i12 = nVar.f32753g | 8;
        nVar.f32750d = f8;
        nVar.f32751e = f9;
        nVar.f32753g = (byte) (((byte) (((byte) i12) | 16)) | 32);
        nVar.b(i10);
        nVar.f32752f = z6;
        nVar.f32753g = (byte) (nVar.f32753g | UnsignedBytes.MAX_POWER_OF_TWO);
        return nVar.a();
    }

    public static bv j(em emVar) {
        float f7;
        int i7 = emVar.f11908c;
        int i8 = emVar.f11909d;
        com.google.android.libraries.navigation.internal.ace.ch chVar = emVar.f11912g;
        int i9 = (chVar == null ? com.google.android.libraries.navigation.internal.ace.ch.f11671a : chVar).f11674c;
        if (chVar == null) {
            chVar = com.google.android.libraries.navigation.internal.ace.ch.f11671a;
        }
        float fA = ay.a(chVar.f11678g);
        com.google.android.libraries.navigation.internal.ace.ch chVar2 = emVar.f11912g;
        if (((chVar2 == null ? com.google.android.libraries.navigation.internal.ace.ch.f11671a : chVar2).f11673b & 4) != 0) {
            f7 = (chVar2 == null ? com.google.android.libraries.navigation.internal.ace.ch.f11671a : chVar2).f11676e / 100.0f;
        } else {
            f7 = 1.0f;
        }
        float f8 = (chVar2 == null ? com.google.android.libraries.navigation.internal.ace.ch.f11671a : chVar2).f11677f;
        if (chVar2 == null) {
            chVar2 = com.google.android.libraries.navigation.internal.ace.ch.f11671a;
        }
        return i(i7, i8, i9, fA, f7, f8 / 1000.0f, chVar2.f11675d, emVar.f11917l);
    }

    public static boolean k(int i7) {
        return ay.f(f32580i, i7);
    }

    public static boolean l(int i7) {
        return ay.f(f32581j, i7);
    }

    public static boolean m(int i7) {
        return ay.f(f32582k, i7);
    }

    public static boolean n(int i7) {
        return ay.f(f32583l, i7);
    }

    public abstract float a();

    public abstract float b();

    public abstract float c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract boolean h();

    public final String toString() {
        return "TextStyle{color=" + Integer.toHexString(e()) + ", outlineColor=" + Integer.toHexString(f()) + ", size=" + g() + ", outlineWidth=" + b() + ", leadingRatio=" + a() + ", trackingRatio=" + c() + ", attributes=" + d() + ", off=" + h() + '}';
    }
}
