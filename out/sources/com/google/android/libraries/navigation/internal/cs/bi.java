package com.google.android.libraries.navigation.internal.cs;

import android.graphics.Bitmap;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bm f21989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bitmap f21990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference f21991c = new AtomicReference();

    public bi(bm bmVar, Bitmap bitmap) {
        this.f21989a = bmVar;
        this.f21990b = bitmap;
    }

    final com.google.android.libraries.navigation.internal.nu.an a() {
        AtomicReference atomicReference;
        br brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.bh
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                bi biVar = this.f21988a;
                return (com.google.android.libraries.navigation.internal.nu.an) biVar.c(biVar.f21989a.f22004c);
            }
        });
        do {
            atomicReference = this.f21991c;
            if (androidx.lifecycle.e.a(atomicReference, null, brVarA)) {
                break;
            }
        } while (atomicReference.get() == null);
        br brVar = (br) this.f21991c.get();
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        return (com.google.android.libraries.navigation.internal.nu.an) brVar.a();
    }

    final com.google.android.libraries.navigation.internal.nx.d b() {
        return (com.google.android.libraries.navigation.internal.nx.d) c(com.google.android.libraries.navigation.internal.nt.l.f29464a);
    }

    public final Object c(com.google.android.libraries.navigation.internal.nt.l lVar) {
        return lVar.f(this.f21990b);
    }

    final void d() {
        br brVar = (br) this.f21991c.getAndSet(null);
        if (brVar != null) {
            bm bmVar = this.f21989a;
            bmVar.f22003b.k((com.google.android.libraries.navigation.internal.nu.an) brVar.a());
        }
    }
}
