package com.google.android.libraries.navigation.internal.qd;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class bc implements com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f33353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final bf f33354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final be f33355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.qi.m f33356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ bi f33357e;

    public bc(bi biVar, String str, bf bfVar, be beVar, com.google.android.libraries.navigation.internal.qi.m mVar) {
        this.f33357e = biVar;
        this.f33353a = str;
        this.f33354b = bfVar;
        this.f33355c = beVar;
        this.f33356d = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final void a(final com.google.android.libraries.navigation.internal.qi.k kVar) {
        final String str;
        int i7;
        if (kVar.o()) {
            this.f33357e.f33387n.f33366e.incrementAndGet();
            this.f33357e.f33376c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.ba
                @Override // java.lang.Runnable
                public final void run() {
                    bc bcVar = this.f33349a;
                    com.google.android.libraries.navigation.internal.qi.k kVar2 = kVar;
                    com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GlobalStyleTables.handleResource");
                    try {
                        byte[] bArr = kVar2.f33737d;
                        if (bArr != null) {
                            bcVar.f33354b.a(bArr);
                        }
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
            });
            return;
        }
        this.f33357e.f33387n.f33367f.incrementAndGet();
        int iA = kVar.a();
        boolean zK = false;
        if (iA == 0) {
            str = "Resource unavailable";
            i7 = com.google.android.libraries.navigation.internal.kd.n.f27528f;
        } else if (iA == 1) {
            zK = this.f33357e.k(this.f33353a, this.f33356d, this);
            str = "Resource server error";
            i7 = com.google.android.libraries.navigation.internal.kd.n.f27529g;
        } else if (iA != 2) {
            str = "Resource fetching error";
            i7 = com.google.android.libraries.navigation.internal.kd.n.f27531i;
        } else {
            zK = this.f33357e.k(this.f33353a, this.f33356d, this);
            str = "Resource failed";
            i7 = com.google.android.libraries.navigation.internal.kd.n.f27530h;
        }
        if (!zK) {
            synchronized (this.f33357e.f33385l) {
                this.f33357e.f33385l.remove(this.f33353a);
            }
            this.f33357e.f33376c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.bb
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33351a.f33355c.a(str);
                }
            });
        }
        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f33357e.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27561n);
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        jVar.b(i8);
    }
}
