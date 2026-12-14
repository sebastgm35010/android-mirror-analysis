package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.ao;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z {
    public abstract com.google.android.libraries.navigation.internal.hb.b a();

    public abstract bx b();

    public abstract o c();

    public abstract an d();

    public abstract String e();

    public abstract boolean f();

    public abstract int g();

    public final ao h() {
        return new ao(d(), b());
    }

    public final String toString() {
        int iG = g();
        com.google.android.libraries.navigation.internal.ya.ak akVarA = al.a(z.class);
        akVarA.g("paintTileType", d().name());
        akVarA.g("coords", b());
        akVarA.g("versionId", e());
        com.google.android.libraries.navigation.internal.ya.ak akVarE = akVarA.e("enableUnchangedEpochDetection", f());
        akVarE.g("networkTileCallback", c());
        akVarE.g("requestPriority", com.google.android.libraries.navigation.internal.go.h.a(iG));
        return akVarE.toString();
    }
}
