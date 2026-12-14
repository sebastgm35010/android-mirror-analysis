package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ys.ca;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aa implements Serializable {
    static z g() {
        i iVar = new i();
        iVar.c(ca.VISIBILITY_VISIBLE);
        iVar.b(-1);
        return iVar;
    }

    public abstract int a();

    public abstract com.google.android.libraries.navigation.internal.ht.b b();

    public abstract com.google.android.libraries.navigation.internal.ht.b c();

    public abstract com.google.android.libraries.navigation.internal.ht.b d();

    public abstract com.google.android.libraries.navigation.internal.ht.b e();

    public abstract ca f();

    public final String toString() {
        ak akVar = new ak("ImpressionParams");
        akVar.h();
        akVar.g("visibility", f().name());
        ak akVarC = akVar.c("elementIndex", a());
        akVarC.g("geoUgcData", b());
        akVarC.g("mapsData", c());
        akVarC.g("tronData", e());
        akVarC.g("mapsImpressionData", d());
        return akVarC.toString();
    }
}
