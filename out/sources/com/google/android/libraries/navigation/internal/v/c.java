package com.google.android.libraries.navigation.internal.v;

import com.google.android.libraries.navigation.internal.di.p;
import com.google.android.libraries.navigation.internal.gk.j;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.io.q;
import com.google.android.libraries.navigation.internal.io.r;
import com.google.android.libraries.navigation.internal.no.i;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.ac;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f37822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f37823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f37824c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f37825d;

    public c(com.google.android.libraries.navigation.internal.ir.e eVar, i iVar) {
        this.f37822a = eVar;
        this.f37825d = iVar;
        this.f37823b = new b(iVar);
    }

    public final void a() {
        q qVar = new q() { // from class: com.google.android.libraries.navigation.internal.v.a
            @Override // com.google.android.libraries.navigation.internal.io.q
            public final void a(Object obj) {
                fv fvVar = new fv();
                c cVar = this.f37820a;
                b bVar = cVar.f37823b;
                ap apVar = ap.DANGEROUS_PUBLISHER_THREAD;
                fvVar.b(com.google.android.libraries.navigation.internal.o.b.class, new d(0, com.google.android.libraries.navigation.internal.o.b.class, bVar, apVar));
                ap apVar2 = ap.UI_THREAD;
                fvVar.b(com.google.android.libraries.navigation.internal.pu.b.class, new d(1, com.google.android.libraries.navigation.internal.pu.b.class, bVar, apVar2));
                fvVar.b(com.google.android.libraries.navigation.internal.hl.c.class, new d(2, com.google.android.libraries.navigation.internal.hl.c.class, bVar, apVar));
                fvVar.b(j.class, new d(3, j.class, bVar, apVar));
                fvVar.b(p.class, new d(4, p.class, bVar, apVar2));
                cVar.f37822a.c(bVar, fvVar.a());
                cVar.f37824c.set(true);
            }
        };
        ac acVar = ac.INSTANCE;
        com.google.android.libraries.navigation.internal.xw.c.c(this.f37825d.f29377n, new r(qVar), acVar);
    }

    public final void b() {
        if (this.f37824c.compareAndSet(true, false)) {
            this.f37822a.e(this.f37823b);
        }
    }
}
