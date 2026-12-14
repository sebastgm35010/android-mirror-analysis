package com.google.android.libraries.navigation.internal.dl;

import android.content.Context;
import android.os.Looper;
import android.view.WindowManager;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.aef.bs;
import com.google.android.libraries.navigation.internal.dy.ab;
import com.google.android.libraries.navigation.internal.dy.y;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.jy;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.google.android.libraries.navigation.internal.dd.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f22800a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dd.p f22803d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final i f22805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.f f22806g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.dd.p f22810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.p f22811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.p f22812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k f22813n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f22807h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f22808i = jy.h(com.google.android.libraries.navigation.internal.dd.l.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22809j = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public al f22801b = al.WALK;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22802c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final h f22804e = new h(this);

    public m(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rc.f fVar, Executor executor, Context context, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.dd.a aVar, bs bsVar, bl blVar, Looper looper, bl blVar2) {
        v vVar = new v(new l(aVar), bVar, blVar2, bsVar);
        if (vVar.f22846l != context) {
            vVar.f22846l = context;
            vVar.f22847m = null;
            vVar.L = (WindowManager) context.getSystemService("window");
            int i7 = com.google.android.libraries.navigation.internal.gd.b.f24793a;
            vVar.T = false;
            if (vVar.o()) {
                vVar.S = new com.google.android.libraries.navigation.internal.ln.x(context);
            } else {
                vVar.S = null;
            }
        }
        this.f22800a = eVar;
        this.f22806g = fVar;
        this.f22803d = vVar;
        this.f22811l = new c();
        this.f22812m = new f(eVar, blVar, blVar2, bVar);
        e();
        i iVar = new i(this);
        this.f22805f = iVar;
        k kVar = new k(this);
        this.f22813n = kVar;
        fv fvVar = new fv();
        ap apVar = ap.DANGEROUS_PUBLISHER_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.au.i.class, new n(0, com.google.android.libraries.navigation.internal.au.i.class, iVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rv.a.class, new n(1, com.google.android.libraries.navigation.internal.rv.a.class, iVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.df.a.class, new n(2, com.google.android.libraries.navigation.internal.df.a.class, iVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.df.c.class, new n(3, com.google.android.libraries.navigation.internal.df.c.class, iVar, apVar));
        eVar.c(iVar, fvVar.a());
        nVar.a(kVar, executor);
        fVar.c(new j(this), executor);
    }

    private final Set f(com.google.android.libraries.navigation.internal.dd.l lVar) {
        Set set = (Set) this.f22808i.get(lVar);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.f22808i.put(lVar, hashSet);
        return hashSet;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.m
    public final synchronized void a(y yVar, com.google.android.libraries.navigation.internal.dd.l lVar) {
        try {
            if (lVar == com.google.android.libraries.navigation.internal.dd.l.FAST && com.google.android.libraries.navigation.internal.qw.d.f33905c) {
                lVar = com.google.android.libraries.navigation.internal.dd.l.SLOW;
            }
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f22800a;
            fv fvVar = new fv();
            fvVar.b(com.google.android.libraries.navigation.internal.df.g.class, new ab(com.google.android.libraries.navigation.internal.df.g.class, yVar, ap.UI_THREAD));
            eVar.c(yVar, fvVar.a());
            d(yVar);
            f(lVar).add(yVar);
            this.f22807h.put(yVar, lVar);
            com.google.android.libraries.navigation.internal.dd.l lVarC = c();
            ar.q(lVarC);
            if (!this.f22809j) {
                this.f22810k.a();
                this.f22809j = true;
            }
            this.f22810k.c(lVarC.f22452c);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dd.m
    public final synchronized void b(y yVar) {
        this.f22800a.e(yVar);
        if (this.f22809j) {
            d(yVar);
            com.google.android.libraries.navigation.internal.dd.l lVarC = c();
            if (lVarC != null) {
                this.f22810k.c(lVarC.f22452c);
            } else {
                this.f22810k.b();
                this.f22809j = false;
            }
        }
    }

    final com.google.android.libraries.navigation.internal.dd.l c() {
        com.google.android.libraries.navigation.internal.dd.l lVar = com.google.android.libraries.navigation.internal.dd.l.FAST;
        if (!f(lVar).isEmpty()) {
            return lVar;
        }
        com.google.android.libraries.navigation.internal.dd.l lVar2 = com.google.android.libraries.navigation.internal.dd.l.SLOW;
        if (f(lVar2).isEmpty()) {
            return null;
        }
        return lVar2;
    }

    final void d(Object obj) {
        com.google.android.libraries.navigation.internal.dd.l lVar = (com.google.android.libraries.navigation.internal.dd.l) this.f22807h.remove(obj);
        if (lVar != null) {
            f(lVar).remove(obj);
        }
    }

    public final synchronized void e() {
        com.google.android.libraries.navigation.internal.dd.p pVar;
        al alVar;
        try {
            com.google.android.libraries.navigation.internal.rc.f fVar = this.f22806g;
            ar.q(fVar);
            if (fVar.e() && ((alVar = this.f22801b) == al.DRIVE || alVar == al.TWO_WHEELER)) {
                pVar = this.f22811l;
                ar.q(pVar);
            } else if (this.f22802c) {
                pVar = this.f22812m;
                ar.q(pVar);
            } else {
                pVar = this.f22803d;
                ar.q(pVar);
            }
            com.google.android.libraries.navigation.internal.dd.p pVar2 = this.f22810k;
            if (pVar != pVar2) {
                if (pVar2 != null) {
                    if (this.f22809j) {
                        pVar2.b();
                    }
                    this.f22810k.e(this.f22804e);
                }
                pVar.d(this.f22804e);
                if (this.f22809j) {
                    com.google.android.libraries.navigation.internal.dd.l lVarC = c();
                    ar.q(lVarC);
                    pVar.a();
                    pVar.c(lVarC.f22452c);
                }
                this.f22810k = pVar;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
