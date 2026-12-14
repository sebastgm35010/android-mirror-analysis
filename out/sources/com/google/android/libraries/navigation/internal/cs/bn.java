package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.aco.cg;
import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes4.dex */
public final class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf f22021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f22022b;

    public bn(bf bfVar, com.google.android.libraries.navigation.internal.p003if.h hVar) {
        this.f22022b = hVar;
        this.f22021a = bfVar;
    }

    public static String a(cg cgVar, boolean z6, boolean z7) {
        com.google.android.libraries.navigation.internal.bu.k kVarB;
        String str;
        if ((cgVar.f13547b & 4) != 0) {
            if (z7) {
                com.google.android.libraries.navigation.internal.aco.ah ahVar = cgVar.f13550e;
                if (ahVar == null) {
                    ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                }
                com.google.android.libraries.navigation.internal.bu.c cVar = new com.google.android.libraries.navigation.internal.bu.c();
                fu fuVar = com.google.android.libraries.navigation.internal.bu.g.f21251b;
                cVar.f21240a = com.google.android.libraries.navigation.internal.bu.g.c(ahVar, fuVar, com.google.android.libraries.navigation.internal.acv.u.f14864g);
                cVar.f21241b = com.google.android.libraries.navigation.internal.bu.g.c(ahVar, fuVar, com.google.android.libraries.navigation.internal.acv.u.f14865h);
                kVarB = cVar.a();
            } else {
                com.google.android.libraries.navigation.internal.aco.ah ahVar2 = cgVar.f13550e;
                if (ahVar2 == null) {
                    ahVar2 = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                }
                kVarB = com.google.android.libraries.navigation.internal.bu.l.b(ahVar2);
            }
            if (z6 && (str = ((com.google.android.libraries.navigation.internal.bu.d) kVarB).f21243b) != null) {
                return str;
            }
            String str2 = ((com.google.android.libraries.navigation.internal.bu.d) kVarB).f21242a;
            if (str2 != null) {
                return str2;
            }
        }
        return cgVar.f13548c;
    }

    public final boolean b(int i7) {
        com.google.android.libraries.navigation.internal.aef.al alVar = (com.google.android.libraries.navigation.internal.aef.al) this.f22022b.b();
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 1) {
            return alVar.f16368e;
        }
        if (i8 == 2) {
            return (alVar.f16365b & 4) != 0;
        }
        if (i8 == 3 || i8 == 4) {
            return alVar.f16371h;
        }
        return i8 != 5;
    }
}
