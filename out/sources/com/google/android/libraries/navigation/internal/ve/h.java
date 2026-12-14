package com.google.android.libraries.navigation.internal.ve;

import com.google.android.libraries.navigation.internal.oq.o;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.oq.x;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements o, com.google.android.libraries.navigation.internal.or.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f37968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f37969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tg.a f37970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f37971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.sx.d f37972e;

    private final void d(com.google.android.libraries.navigation.internal.sx.d dVar) {
        this.f37972e = dVar;
        com.google.android.libraries.navigation.internal.tg.a aVar = this.f37970c;
        ar.q(aVar);
        bp bpVar = (bp) aVar;
        com.google.android.libraries.navigation.internal.sx.d dVar2 = bpVar.f38337n;
        if (dVar2 == null || ((com.google.android.libraries.navigation.internal.sx.b) dVar).f36216a != ((com.google.android.libraries.navigation.internal.sx.b) dVar2).f36216a) {
            bpVar.h(dVar);
            bpVar.f38335l.V(true);
        }
    }

    public final void a(boolean z6) {
        this.f37971d = Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.oq.o
    public final void b(x xVar) {
        com.google.android.libraries.navigation.internal.on.b bVar = xVar.f30172a;
        if (!(bVar instanceof com.google.android.libraries.navigation.internal.on.d)) {
            c();
            return;
        }
        com.google.android.libraries.navigation.internal.sx.d dVar = ((com.google.android.libraries.navigation.internal.on.d) bVar).f30112a;
        Boolean bool = this.f37971d;
        ar.q(bool);
        if (bool.booleanValue()) {
            com.google.android.libraries.navigation.internal.tg.a aVar = this.f37970c;
            ar.q(aVar);
            if (((bp) aVar).f38334k) {
                return;
            }
            com.google.android.libraries.navigation.internal.tg.a aVar2 = this.f37970c;
            ar.q(aVar2);
            if (!aVar2.d()) {
                d(dVar);
                return;
            }
            com.google.android.libraries.navigation.internal.sx.d dVar2 = this.f37972e;
            ar.q(dVar2);
            if (((com.google.android.libraries.navigation.internal.sx.b) dVar2).f36216a != ((com.google.android.libraries.navigation.internal.sx.b) dVar).f36216a) {
                d(dVar);
            }
        }
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.tg.a aVar = this.f37970c;
        ar.q(aVar);
        if (aVar.d()) {
            com.google.android.libraries.navigation.internal.tg.a aVar2 = this.f37970c;
            ar.q(aVar2);
            aVar2.b();
        }
    }
}
