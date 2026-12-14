package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.hq;

/* JADX INFO: loaded from: classes4.dex */
public final class bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aco.bh f21059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hq f21060b;

    private bo(com.google.android.libraries.navigation.internal.aco.bh bhVar, hq hqVar) {
        this.f21059a = bhVar;
        this.f21060b = hqVar;
    }

    public static bo a(com.google.android.libraries.navigation.internal.aco.bh bhVar, hq hqVar) {
        if (bhVar == null || (bhVar.f13451b & 1) == 0) {
            return null;
        }
        return new bo(bhVar, hqVar);
    }

    public final com.google.android.libraries.navigation.internal.aco.bg b() {
        com.google.android.libraries.navigation.internal.aco.bg bgVarB = com.google.android.libraries.navigation.internal.aco.bg.b(this.f21059a.f13452c);
        return bgVarB == null ? com.google.android.libraries.navigation.internal.aco.bg.TYPE_TO_ROAD_NAME : bgVarB;
    }

    public final String c() {
        com.google.android.libraries.navigation.internal.aco.bh bhVar = this.f21059a;
        if ((bhVar.f13451b & 256) != 0) {
            return bhVar.f13457h;
        }
        return null;
    }

    public final String d() {
        com.google.android.libraries.navigation.internal.aco.bh bhVar = this.f21059a;
        if ((bhVar.f13451b & 64) != 0) {
            com.google.android.libraries.navigation.internal.aco.ah ahVar = bhVar.f13455f;
            if (ahVar == null) {
                ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
            }
            String strC = com.google.android.libraries.navigation.internal.bu.g.c(ahVar, com.google.android.libraries.navigation.internal.bu.g.f21252c, com.google.android.libraries.navigation.internal.acv.u.f14858a);
            if (strC != null) {
                return strC;
            }
        }
        com.google.android.libraries.navigation.internal.aco.bh bhVar2 = this.f21059a;
        if ((bhVar2.f13451b & 128) != 0) {
            return bhVar2.f13456g;
        }
        return null;
    }

    public final String e() {
        return this.f21059a.f13453d;
    }

    public final boolean f() {
        return b() == com.google.android.libraries.navigation.internal.aco.bg.TYPE_EXIT_NAME || b() == com.google.android.libraries.navigation.internal.aco.bg.TYPE_EXIT_NUMBER;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.h();
        akVarB.g("type", b().name());
        int iB = com.google.android.libraries.navigation.internal.aco.be.b(this.f21059a.f13458i);
        if (iB == 0) {
            iB = com.google.android.libraries.navigation.internal.aco.be.f13428a;
        }
        String strA = com.google.android.libraries.navigation.internal.aco.be.a(iB);
        if (iB == 0) {
            throw null;
        }
        akVarB.g("priority", strA);
        akVarB.g("name", e());
        return akVarB.toString();
    }
}
