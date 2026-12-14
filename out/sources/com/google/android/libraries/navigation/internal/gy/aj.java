package com.google.android.libraries.navigation.internal.gy;

import android.accounts.Account;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.di.ar;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f25449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f25450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f25451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f25452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f25453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ao f25454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final am f25455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ac f25456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f25457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f25458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f25459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Executor f25460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25461m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Account f25463o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f25464p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.k f25465q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final j f25467s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f25468t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gt.e f25469u;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25462n = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f25466r = new AtomicBoolean(false);

    public aj(x xVar, z zVar, d dVar, g gVar, q qVar, ao aoVar, am amVar, ac acVar, j jVar, m mVar, u uVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ya.an anVar, Executor executor, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.gt.e eVar) {
        this.f25449a = xVar;
        this.f25450b = zVar;
        this.f25451c = dVar;
        this.f25454f = aoVar;
        this.f25455g = amVar;
        this.f25456h = acVar;
        this.f25467s = jVar;
        this.f25469u = eVar;
        Account account = eVar.f25253e;
        account = true != Intrinsics.e(account != null ? account.type : null, "com.google") ? null : account;
        com.google.android.libraries.navigation.internal.ir.e eVar2 = (com.google.android.libraries.navigation.internal.ir.e) gVar.f25524a.a();
        eVar2.getClass();
        this.f25452d = new f(eVar2, account);
        this.f25453e = qVar;
        this.f25457i = mVar;
        this.f25460l = executor;
        this.f25458j = uVar;
        this.f25459k = bVar;
        this.f25468t = anVar;
        this.f25461m = aVar;
    }

    public final void a() {
        if (this.f25466r.get()) {
            this.f25454f.c();
            am amVar = this.f25455g;
            synchronized (amVar) {
                try {
                    if (amVar.f25502a != null) {
                        com.google.android.libraries.navigation.internal.gt.b bVarB = amVar.b();
                        by byVar = null;
                        if (bVarB != null) {
                            by byVar2 = amVar.f25502a;
                            amVar.f25502a = null;
                            byVar = byVar2;
                        }
                        if (byVar != null) {
                            byVar.d(bVarB);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            f fVar = this.f25452d;
            if (fVar.f25520b.get()) {
                fVar.f25519a.e(fVar);
            }
            this.f25466r.set(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    public final void b(ai aiVar) {
        com.google.android.libraries.navigation.internal.gt.b bVarB;
        ar arVar;
        com.google.android.libraries.navigation.internal.gt.b bVar = aiVar.f25447a;
        com.google.android.libraries.navigation.internal.go.i iVar = this.f25469u.f25249a;
        if (iVar.f25082f) {
            ArrayList arrayList = new ArrayList();
            com.google.android.libraries.navigation.internal.gt.b bVarD = this.f25453e.d();
            if (bVarD != null) {
                arrayList.addAll((Collection) ((com.google.android.libraries.navigation.internal.gt.a) bVarD).f25235a);
            }
            com.google.android.libraries.navigation.internal.gt.b bVarB2 = this.f25456h.b();
            bVarB = null;
            if (bVarB2 == null) {
                j jVar = this.f25467s;
                synchronized (jVar) {
                    try {
                        com.google.android.libraries.navigation.internal.ado.h hVar = (com.google.android.libraries.navigation.internal.ado.h) jVar.f25528b.f(com.google.android.libraries.navigation.internal.hi.y.bh, (dg) com.google.android.libraries.navigation.internal.ado.h.f15459a.H(7), null);
                        if (hVar == null) {
                            arVar = null;
                        } else {
                            arVar = new ar(hVar);
                            long jB = jVar.f25528b.b(com.google.android.libraries.navigation.internal.hi.y.bi, -1L);
                            if (jB >= 0 && ((arVar.f22634a.f15461b & 4) == 0 || jVar.f25527a.c() - arVar.f22635b >= TimeUnit.MINUTES.toMillis(jB))) {
                                arVar = null;
                            }
                        }
                        if (arVar != null) {
                            bVarB2 = new com.google.android.libraries.navigation.internal.gt.a("X-Geo", ht.d(arVar));
                        } else {
                            bVarB2 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (bVarB2 != null) {
                arrayList.addAll((Collection) ((com.google.android.libraries.navigation.internal.gt.a) bVarB2).f25235a);
            }
            if (!arrayList.isEmpty()) {
                bVarB = new com.google.android.libraries.navigation.internal.gt.a("X-Geo", arrayList);
            }
        } else {
            bVarB = iVar.f25081e ? this.f25456h.b() : this.f25453e.d();
        }
        if (bVarB != null || bVar != null) {
            aiVar.f25447a = (com.google.android.libraries.navigation.internal.gt.b) com.google.android.libraries.navigation.internal.ya.al.c(bVarB, bVar);
        }
        this.f25465q = this.f25453e.b();
        com.google.android.libraries.navigation.internal.gt.b bVarA = aiVar.a("Authorization");
        com.google.android.libraries.navigation.internal.gt.b bVarC = this.f25452d.c();
        if (bVarC != null || bVarA != null) {
            com.google.android.libraries.navigation.internal.gt.b bVar2 = (com.google.android.libraries.navigation.internal.gt.b) com.google.android.libraries.navigation.internal.ya.al.c(bVarC, bVarA);
            aiVar.b(bVar2);
            this.f25464p = (String) bVar2.a();
            this.f25463o = this.f25452d.b();
        }
        aiVar.b(new com.google.android.libraries.navigation.internal.gt.a("X-Device-Elapsed-Time", String.valueOf(this.f25459k.d())));
        com.google.android.libraries.navigation.internal.ya.an anVar = this.f25468t;
        if (anVar.g()) {
            com.google.android.libraries.navigation.internal.ya.an anVarA = ((com.google.android.libraries.navigation.internal.kc.d) anVar.c()).a();
            if (anVarA.g()) {
                aiVar.b(new com.google.android.libraries.navigation.internal.gt.a("X-Device-Boot-Count", anVarA.c().toString()));
            }
        }
    }
}
