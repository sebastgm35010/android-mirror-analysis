package com.google.android.libraries.navigation.internal.ro;

import android.app.Application;
import android.content.Context;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class eq implements dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34569a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.eq");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f34570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f34571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cn f34572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gm.a f34574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sz.f f34575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f34576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.sz.e f34577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private eo f34578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final eu f34579k;

    public eq(cn cnVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gm.a aVar, com.google.android.libraries.navigation.internal.sz.f fVar, eu euVar, Context context) {
        this.f34572d = cnVar;
        this.f34576h = dVar;
        this.f34573e = dVar2;
        this.f34571c = bVar;
        this.f34574f = aVar;
        this.f34575g = fVar;
        this.f34579k = euVar;
        this.f34570b = context;
    }

    private final long j() {
        try {
            return this.f34570b.getPackageManager().getPackageInfo("com.google.android.tts", 0).versionCode;
        } catch (Exception unused) {
            return -1L;
        }
    }

    private final en k(com.google.android.libraries.navigation.internal.sy.r rVar) {
        File fileA;
        boolean z6 = false;
        if (!n() || h() == null) {
            fileA = null;
        } else {
            com.google.android.libraries.navigation.internal.sy.q qVar = (com.google.android.libraries.navigation.internal.sy.q) h();
            com.google.android.libraries.navigation.internal.sy.w wVar = qVar.f36312d;
            Application application = qVar.f36310b;
            fileA = wVar.a(com.google.android.libraries.navigation.internal.sy.q.b(qVar.f36311c, rVar, qVar.f36316h));
            if (fileA != null) {
                z6 = true;
            }
        }
        if (fileA == null && m() && g() != null) {
            fileA = g().a(rVar);
        }
        if (fileA != null && fileA.exists() && fileA.canRead()) {
            return new en(fileA, this.f34572d, this.f34573e, z6);
        }
        return null;
    }

    private final synchronized void l() {
        if (this.f34577i == null) {
            this.f34577i = this.f34575g.a(new ep(this), this.f34576h);
        }
    }

    private final boolean m() {
        if (!this.f34579k.e() || this.f34579k.d()) {
            return true;
        }
        return j() >= Math.max(210316363L, this.f34576h.O().f17384s);
    }

    private final boolean n() {
        if (this.f34574f.a()) {
            return false;
        }
        return !this.f34576h.O().f17382q || j() < Math.max(210316363L, this.f34576h.O().f17384s);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ai
    public final c a(com.google.android.libraries.navigation.internal.rs.d dVar) {
        return k(dVar.f34792a);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ai
    public final void b() {
        eo eoVar;
        boolean z6;
        synchronized (this) {
            try {
                eoVar = this.f34578j;
                z6 = true;
                if (eoVar != null) {
                    if (eoVar.f34565b == com.google.android.libraries.navigation.internal.rp.g.f34676j) {
                        z6 = false;
                    }
                    if (z6) {
                        this.f34578j = null;
                    }
                } else {
                    eoVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eoVar != null && z6) {
            eoVar.c();
        }
        if (g() != null && z6) {
            g().c();
        }
        if (h() == null || !z6) {
            return;
        }
        com.google.android.libraries.navigation.internal.sy.q qVar = (com.google.android.libraries.navigation.internal.sy.q) h();
        qVar.f36315g.size();
        qVar.f36315g.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ea
    public final void c(Locale locale) {
        if (g() != null) {
            com.google.android.libraries.navigation.internal.sz.d dVarG = g();
            synchronized (dVarG) {
                ((com.google.android.libraries.navigation.internal.sy.d) dVarG).f36256c = false;
            }
            com.google.android.libraries.navigation.internal.sy.d dVar = (com.google.android.libraries.navigation.internal.sy.d) dVarG;
            dVar.c();
            dVar.f36254a.d(locale, new com.google.android.libraries.navigation.internal.sy.b(dVar));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r0 != false) goto L14;
     */
    @Override // com.google.android.libraries.navigation.internal.ro.dz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(com.google.android.libraries.navigation.internal.rs.d r7, com.google.android.libraries.navigation.internal.ro.dx r8, com.google.android.libraries.navigation.internal.sz.c r9, com.google.android.libraries.navigation.internal.rp.g r10) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.ro.eq.d(com.google.android.libraries.navigation.internal.rs.d, com.google.android.libraries.navigation.internal.ro.dx, com.google.android.libraries.navigation.internal.sz.c, com.google.android.libraries.navigation.internal.rp.g):void");
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ea
    public final void e(com.google.android.libraries.navigation.internal.rs.d dVar, com.google.android.libraries.navigation.internal.sz.c cVar) {
        d(dVar, null, cVar, null);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.dz
    public final boolean f(com.google.android.libraries.navigation.internal.rs.d dVar) {
        c cVarA = a(dVar);
        if (cVarA == null) {
            return false;
        }
        if (!n() || h() == null) {
            return true;
        }
        return ((en) cVarA).f34559b == b.f34304b;
    }

    public final com.google.android.libraries.navigation.internal.sz.d g() {
        l();
        return ((com.google.android.libraries.navigation.internal.sz.a) this.f34577i).f36363a;
    }

    public final com.google.android.libraries.navigation.internal.sz.d h() {
        l();
        return ((com.google.android.libraries.navigation.internal.sz.a) this.f34577i).f36364b;
    }

    public final void i(com.google.android.libraries.navigation.internal.sy.r rVar) {
        eo eoVar;
        boolean z6;
        synchronized (this) {
            try {
                eoVar = this.f34578j;
                z6 = false;
                if (eoVar != null && rVar.equals(eoVar.a())) {
                    this.f34578j = null;
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            eoVar.b(k(eoVar.a()));
        } else if (eoVar != null) {
            eoVar.c();
        }
    }
}
