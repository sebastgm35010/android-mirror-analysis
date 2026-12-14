package com.google.android.libraries.navigation.internal.cf;

import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.bu.l;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.mu.ah;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static ah a(ej ejVar, com.google.android.libraries.navigation.internal.bq.d dVar, ah ahVar) {
        com.google.android.libraries.navigation.internal.aco.ah ahVar2 = ejVar.f13751w;
        if (ahVar2 == null) {
            ahVar2 = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
        }
        com.google.android.libraries.navigation.internal.bu.d dVar2 = (com.google.android.libraries.navigation.internal.bu.d) l.a(ahVar2);
        String str = dVar2.f21242a;
        String str2 = dVar2.f21243b;
        ah ahVarC = str != null ? dVar.c(str, x.f26013c) : null;
        ah ahVarC2 = str2 != null ? dVar.c(str2, x.f26013c) : null;
        if (ahVarC == null) {
            return ahVar;
        }
        return ahVarC2 == null ? ahVarC : new com.google.android.libraries.navigation.internal.aj.b(ahVarC, ahVarC2);
    }
}
