package com.google.android.libraries.navigation.internal.no;

import com.google.android.libraries.navigation.internal.np.s;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f29390a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.no.j");

    public final int a(s sVar, int i7) {
        int iOrdinal = sVar.ordinal();
        if (iOrdinal == 0) {
            if (i7 != 0) {
                return i7 != 1 ? com.google.android.libraries.navigation.internal.f.d.f24245o : com.google.android.libraries.navigation.internal.qa.c.G;
            }
            return com.google.android.libraries.navigation.internal.qa.c.E;
        }
        if (iOrdinal == 1) {
            return com.google.android.libraries.navigation.internal.qa.c.I;
        }
        if (iOrdinal == 2) {
            return com.google.android.libraries.navigation.internal.qa.c.H;
        }
        if (iOrdinal == 3) {
            return com.google.android.libraries.navigation.internal.qa.c.F;
        }
        if (iOrdinal == 5) {
            return com.google.android.libraries.navigation.internal.f.d.f24245o;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f29390a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(781)).s("Got an unexpected PinType: %s", sVar);
        return com.google.android.libraries.navigation.internal.f.d.f24245o;
    }

    public int b(int i7, boolean z6) {
        if (i7 == 0) {
            return com.google.android.libraries.navigation.internal.qa.c.J;
        }
        if (!z6) {
            return com.google.android.libraries.navigation.internal.qa.c.K;
        }
        switch (i7) {
            case 1:
                return com.google.android.libraries.navigation.internal.qa.c.f33206v;
            case 2:
                return com.google.android.libraries.navigation.internal.qa.c.f33207w;
            case 3:
                return com.google.android.libraries.navigation.internal.qa.c.f33208x;
            case 4:
                return com.google.android.libraries.navigation.internal.qa.c.f33209y;
            case 5:
                return com.google.android.libraries.navigation.internal.qa.c.f33210z;
            case 6:
                return com.google.android.libraries.navigation.internal.qa.c.A;
            case 7:
                return com.google.android.libraries.navigation.internal.qa.c.B;
            case 8:
                return com.google.android.libraries.navigation.internal.qa.c.C;
            case 9:
                return com.google.android.libraries.navigation.internal.qa.c.D;
            default:
                return com.google.android.libraries.navigation.internal.qa.c.f33205u;
        }
    }
}
