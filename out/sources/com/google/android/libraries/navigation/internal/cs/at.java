package com.google.android.libraries.navigation.internal.cs;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends ar {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final er f21954e = er.s(com.google.android.libraries.navigation.internal.ace.b.TOP_RIGHT, com.google.android.libraries.navigation.internal.ace.b.TOP, com.google.android.libraries.navigation.internal.ace.b.TOP_LEFT);

    public at(com.google.android.libraries.navigation.internal.nu.au auVar, Resources resources, boolean z6) {
        super(auVar, resources, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ar
    public final com.google.android.libraries.navigation.internal.nu.an b() {
        return this.f21943a.f(ev.LEGEND_STYLE_MANEUVER_CALLOUT);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ar
    public final com.google.android.libraries.navigation.internal.nu.an c(com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        final aq aqVarA = super.a(bnVar, com.google.android.libraries.navigation.internal.f.b.f24206h);
        AtomicReference atomicReference = aqVarA.f21940a;
        br brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.ap
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                aq aqVar = aqVarA;
                return (com.google.android.libraries.navigation.internal.nu.an) aqVar.a(aqVar.f21941b.f21944b);
            }
        });
        while (!androidx.lifecycle.e.a(atomicReference, null, brVarA) && atomicReference.get() == null) {
        }
        br brVar = (br) aqVarA.f21940a.get();
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        return (com.google.android.libraries.navigation.internal.nu.an) brVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ar
    public final com.google.android.libraries.navigation.internal.nu.an d() {
        return this.f21943a.f(ev.LEGEND_STYLE_MANEUVER_CALLOUT_TITLE);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ar
    public final com.google.android.libraries.navigation.internal.nx.d e() {
        return com.google.android.libraries.navigation.internal.qm.e.d(ev.LEGEND_STYLE_MANEUVER_CALLOUT);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ar
    public final com.google.android.libraries.navigation.internal.nx.d f(com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        return (com.google.android.libraries.navigation.internal.nx.d) super.a(bnVar, com.google.android.libraries.navigation.internal.f.b.f24206h).a(com.google.android.libraries.navigation.internal.nt.l.f29464a);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ar
    public final com.google.android.libraries.navigation.internal.nx.d g() {
        return com.google.android.libraries.navigation.internal.qm.e.d(ev.LEGEND_STYLE_MANEUVER_CALLOUT_TITLE);
    }
}
