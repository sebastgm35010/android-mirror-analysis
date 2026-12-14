package com.google.android.libraries.navigation.internal.ro;

import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class cz implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f34456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rp.p f34457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f34459f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.k f34462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.n f34463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Executor f34464k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34460g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34461h = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final cy f34465l = new cy(this);

    public cz(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.rp.k kVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rp.p pVar, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.rc.n nVar, Executor executor) {
        this.f34454a = aVar;
        this.f34455b = aVar2;
        this.f34462i = kVar;
        this.f34456c = eVar;
        this.f34457d = pVar;
        this.f34458e = aVar3;
        this.f34459f = dVar;
        this.f34463j = nVar;
        this.f34464k = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        boolean z6 = false;
        this.f34460g = false;
        this.f34463j.a(this.f34465l, this.f34464k);
        fv fvVar = new fv();
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.UI_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.rf.a.class, new db(0, com.google.android.libraries.navigation.internal.rf.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rf.b.class, new db(1, com.google.android.libraries.navigation.internal.rf.b.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.dd.d.class, new db(2, com.google.android.libraries.navigation.internal.dd.d.class, this, apVar));
        this.f34456c.c(this, fvVar.a());
        if (cVar.f34812a == com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV) {
            com.google.android.libraries.navigation.internal.acv.al alVar = cVar.f34813b;
            com.google.android.libraries.navigation.internal.yc.er erVar = com.google.android.libraries.navigation.internal.bz.d.f21450a;
            if (alVar == com.google.android.libraries.navigation.internal.acv.al.DRIVE || alVar == com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
                z6 = true;
            }
        }
        this.f34462i.c(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        this.f34464k.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.cw
            @Override // java.lang.Runnable
            public final void run() {
                cz czVar = this.f34447a;
                ((com.google.android.libraries.navigation.internal.rp.d) czVar.f34454a.a()).s(!czVar.f34461h);
            }
        });
        this.f34463j.b(this.f34465l);
        this.f34456c.e(this);
    }

    public final com.google.android.libraries.navigation.internal.rr.h c() {
        return (com.google.android.libraries.navigation.internal.rr.h) this.f34455b.a();
    }
}
