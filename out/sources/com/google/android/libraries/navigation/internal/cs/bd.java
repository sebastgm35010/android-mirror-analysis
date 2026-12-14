package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.aco.cf;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bd {
    public abstract be a();

    public abstract void b(cf cfVar);

    public final be c() {
        be beVarA = a();
        n nVar = (n) beVarA;
        com.google.android.libraries.navigation.internal.nu.an anVar = nVar.f22088a;
        com.google.android.libraries.navigation.internal.nx.d dVar = nVar.f22089b;
        boolean z6 = true;
        if (anVar != null && dVar != null) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.ya.ar.l(z6, "You cannot set V2 MapStyle properties when V3 Style properties are set.");
        return beVarA;
    }
}
