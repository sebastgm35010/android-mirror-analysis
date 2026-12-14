package com.google.android.libraries.navigation.internal.sn;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.navigation.internal.aco.ko;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be f35882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rg.b[] f35883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ko f35884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35886e;

    public m(l lVar) {
        be beVar = lVar.f35877a;
        ar.r(beVar, MapExtensionsKt.ROUTES_SOURCE);
        this.f35882a = beVar;
        com.google.android.libraries.navigation.internal.rg.b[] bVarArr = lVar.f35878b;
        ar.r(bVarArr, "navGuidanceStates");
        this.f35883b = bVarArr;
        int i7 = lVar.f35879c;
        this.f35886e = i7;
        this.f35884c = lVar.f35881e;
        this.f35885d = lVar.f35880d;
        ar.b(beVar.d() == bVarArr.length, "routes size == route states size");
        ar.b(beVar.k(), "routes.hasSelected()");
        ar.b(beVar.f() == bVarArr[beVar.a()].f34054b, "selected route == guided route");
        ar.b(i7 < bVarArr.length, "betterRouteIndex in bounds");
    }

    public final bd a() {
        return c().f34054b;
    }

    public final com.google.android.libraries.navigation.internal.rg.b b() {
        int i7 = this.f35886e;
        if (i7 < 0) {
            return null;
        }
        return this.f35883b[i7];
    }

    public final com.google.android.libraries.navigation.internal.rg.b c() {
        return this.f35883b[this.f35882a.a()];
    }

    public final String toString() {
        ak akVarC = al.b(this).c("betterRouteIndex", this.f35886e);
        akVarC.g("betterRoutePromptDetails", this.f35884c);
        return akVarC.d("nextGuidanceTime", this.f35885d).toString();
    }
}
