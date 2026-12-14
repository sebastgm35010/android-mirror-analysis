package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f21887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fy f21888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference f21889c = new AtomicReference();

    public af(ah ahVar, fy fyVar) {
        this.f21887a = ahVar;
        this.f21888b = fyVar;
    }

    final com.google.android.libraries.navigation.internal.nu.an a() {
        AtomicReference atomicReference;
        br brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.ae
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                af afVar = this.f21886a;
                return (com.google.android.libraries.navigation.internal.nu.an) afVar.c(afVar.f21887a.f21900d);
            }
        });
        do {
            atomicReference = this.f21889c;
            if (androidx.lifecycle.e.a(atomicReference, null, brVarA)) {
                break;
            }
        } while (atomicReference.get() == null);
        br brVar = (br) this.f21889c.get();
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        return (com.google.android.libraries.navigation.internal.nu.an) brVar.a();
    }

    final com.google.android.libraries.navigation.internal.nx.d b() {
        return (com.google.android.libraries.navigation.internal.nx.d) c(com.google.android.libraries.navigation.internal.nt.l.f29464a);
    }

    public final Object c(com.google.android.libraries.navigation.internal.nt.l lVar) {
        return lVar.c(this.f21888b);
    }

    final void d() {
        br brVar = (br) this.f21889c.getAndSet(null);
        if (brVar != null) {
            ah ahVar = this.f21887a;
            ahVar.f21899c.k((com.google.android.libraries.navigation.internal.nu.an) brVar.a());
        }
    }
}
