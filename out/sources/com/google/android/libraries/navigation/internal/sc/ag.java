package com.google.android.libraries.navigation.internal.sc;

import com.google.android.libraries.navigation.internal.aco.at;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yu.cg;

/* JADX INFO: loaded from: classes4.dex */
public final class ag implements com.google.android.libraries.navigation.internal.ya.aa {
    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final /* synthetic */ Object a(Object obj) {
        com.google.android.libraries.navigation.internal.su.a aVar = (com.google.android.libraries.navigation.internal.su.a) obj;
        if (aVar.f36162b != cg.OKAY) {
            ad adVar = new ad();
            adVar.f35148a = at.NO_ROUTES_FOUND;
            adVar.f35151d = aVar.f36162b;
            return new ae(adVar);
        }
        ad adVar2 = new ad();
        adVar2.f35148a = at.SUCCESS;
        bd bdVar = aVar.f36161a;
        ar.q(bdVar);
        adVar2.f35149b = be.g(bdVar);
        adVar2.f35151d = aVar.f36162b;
        return new ae(adVar2);
    }
}
