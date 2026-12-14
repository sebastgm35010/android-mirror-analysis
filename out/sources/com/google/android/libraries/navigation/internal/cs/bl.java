package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bm f21999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fy f22000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference f22001c = new AtomicReference();

    public bl(bm bmVar, fy fyVar) {
        this.f21999a = bmVar;
        this.f22000b = fyVar;
    }

    final com.google.android.libraries.navigation.internal.nu.an a() {
        AtomicReference atomicReference;
        br brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.bk
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                bl blVar = this.f21998a;
                return (com.google.android.libraries.navigation.internal.nu.an) blVar.c(blVar.f21999a.f22004c);
            }
        });
        do {
            atomicReference = this.f22001c;
            if (androidx.lifecycle.e.a(atomicReference, null, brVarA)) {
                break;
            }
        } while (atomicReference.get() == null);
        br brVar = (br) this.f22001c.get();
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        return (com.google.android.libraries.navigation.internal.nu.an) brVar.a();
    }

    final com.google.android.libraries.navigation.internal.nx.d b() {
        return (com.google.android.libraries.navigation.internal.nx.d) c(com.google.android.libraries.navigation.internal.nt.l.f29464a);
    }

    public final Object c(com.google.android.libraries.navigation.internal.nt.l lVar) {
        return lVar.c(this.f22000b);
    }

    final void d() {
        br brVar = (br) this.f22001c.getAndSet(null);
        if (brVar != null) {
            bm bmVar = this.f21999a;
            bmVar.f22003b.k((com.google.android.libraries.navigation.internal.nu.an) brVar.a());
        }
    }
}
