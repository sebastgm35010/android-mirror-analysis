package com.google.android.libraries.navigation.internal.tf;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.th.n;
import com.google.android.libraries.navigation.internal.to.aa;
import com.google.android.libraries.navigation.internal.to.p;
import com.google.android.libraries.navigation.internal.to.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.us.c f36500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f36501b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f36503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final aa f36504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p f36505f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36502c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36506g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f36507h = false;

    public h(List list, aa aaVar, com.google.android.libraries.navigation.internal.us.c cVar, n nVar, p pVar) {
        this.f36503d = new ArrayList(list);
        this.f36504e = aaVar;
        this.f36500a = cVar;
        this.f36501b = nVar;
        this.f36505f = pVar;
    }

    public final void a() {
        if (this.f36507h) {
            if (this.f36506g && this.f36502c) {
                return;
            }
            Iterator it = this.f36503d.iterator();
            while (it.hasNext()) {
                ((com.google.android.libraries.navigation.internal.to.c) it.next()).aB();
            }
            this.f36504e.o(null);
            this.f36507h = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aA() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationControllers.onHostStarted()");
        try {
            this.f36506g = true;
            b();
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aB() {
        this.f36506g = false;
        a();
    }

    @Override // com.google.android.libraries.navigation.internal.to.s
    public final void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
        Iterator it = this.f36503d.iterator();
        while (it.hasNext()) {
            ((s) it.next()).aE(aVar, aVar2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void ax(Configuration configuration) {
        Iterator it = this.f36503d.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.to.c) it.next()).ax(configuration);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void az(Bundle bundle) {
        Iterator it = this.f36503d.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.to.c) it.next()).az(bundle);
        }
    }

    public final void b() {
        if (this.f36506g && this.f36502c && !this.f36507h) {
            Iterator it = this.f36503d.iterator();
            while (it.hasNext()) {
                ((com.google.android.libraries.navigation.internal.to.c) it.next()).aA();
            }
            this.f36504e.n();
            this.f36507h = true;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void d(Bundle bundle) {
        Iterator it = this.f36503d.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.to.c) it.next()).d(bundle);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void e() {
        Iterator it = this.f36503d.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.to.c) it.next()).e();
        }
    }

    public final void j(bb bbVar) {
        p pVar = this.f36505f;
        pVar.f36711f = bbVar;
        if (pVar.f36715j != null) {
            pVar.a();
        }
    }

    public final void k(bc bcVar) {
        p pVar = this.f36505f;
        pVar.f36712g = bcVar;
        if (pVar.f36715j != null) {
            pVar.f36713h.b(((com.google.android.libraries.navigation.internal.to.n) pVar.f36714i).a());
        }
    }
}
