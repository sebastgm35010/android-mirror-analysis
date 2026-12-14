package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.ace.hk;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class de extends com.google.android.libraries.navigation.internal.yb.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dg f31712a;

    public de(dg dgVar) {
        this.f31712a = dgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.j
    public final /* bridge */ /* synthetic */ Object a(Object obj) throws Exception {
        df dfVar;
        final hc hcVar = (hc) obj;
        com.google.android.libraries.navigation.internal.ace.df dfVar2 = hcVar.f12206d;
        if (dfVar2 == null) {
            dfVar2 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
        }
        com.google.android.libraries.navigation.internal.ace.dh dhVar = dfVar2.f11783d;
        if (dhVar == null) {
            dhVar = com.google.android.libraries.navigation.internal.ace.dh.f11789a;
        }
        dg dgVar = this.f31712a;
        final com.google.android.libraries.navigation.internal.ya.an anVarA = di.a(dhVar.f11791b, dgVar.f31715c);
        String str = (String) dgVar.f31713a.b(hcVar, new Callable() { // from class: com.google.android.libraries.navigation.internal.pf.db
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return di.b(hcVar, anVarA);
            }
        });
        com.google.android.libraries.navigation.internal.ace.df dfVar3 = hcVar.f12206d;
        if (dfVar3 == null) {
            dfVar3 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
        }
        if (dgVar.f31714b.contains(Integer.valueOf(dfVar3.f11782c))) {
            com.google.android.libraries.navigation.internal.ace.df dfVar4 = hcVar.f12206d;
            if (dfVar4 == null) {
                dfVar4 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
            }
            int i7 = dfVar4.f11782c;
            dfVar = new df();
        } else {
            hk hkVar = hcVar.f12205c;
            if (hkVar == null) {
                hkVar = hk.f12232a;
            }
            dfVar = di.d(hkVar.f12235c, dgVar.f31715c) ? new df() : df.a(anVarA, str);
        }
        return com.google.android.libraries.navigation.internal.ya.an.h(dfVar);
    }
}
