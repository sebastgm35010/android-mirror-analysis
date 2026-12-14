package com.google.android.libraries.navigation.internal.fa;

import com.google.android.libraries.navigation.internal.abb.pj;
import com.google.android.libraries.navigation.internal.abb.pt;
import com.google.android.libraries.navigation.internal.aco.at;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.aef.jh;
import com.google.android.libraries.navigation.internal.aef.jj;
import com.google.android.libraries.navigation.internal.aef.jn;
import com.google.android.libraries.navigation.internal.aef.jt;
import com.google.android.libraries.navigation.internal.kd.aj;
import com.google.android.libraries.navigation.internal.ya.bx;
import com.google.android.libraries.navigation.internal.ze.as;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
final class n implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f24338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.e f24339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.i f24340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f24341d = "getDirections";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.vv.m f24342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ q f24343f;

    public n(q qVar, cy cyVar, com.google.android.libraries.navigation.internal.gs.e eVar, com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.vv.m mVar) {
        this.f24338a = cyVar;
        this.f24339b = eVar;
        this.f24340c = iVar;
        this.f24342e = mVar;
        this.f24343f = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(final Throwable th) {
        if (th instanceof CancellationException) {
            this.f24343f.f24347b.a(4, 71);
            this.f24339b.a(this.f24340c, com.google.android.libraries.navigation.internal.gs.o.b(th));
            return;
        }
        if (th instanceof p) {
            this.f24343f.f24347b.a(4, 72);
            this.f24339b.a(this.f24340c, com.google.android.libraries.navigation.internal.gs.o.b(th));
            return;
        }
        if (th instanceof com.google.android.libraries.navigation.internal.vv.i) {
            this.f24343f.f24347b.a(4, 73);
            this.f24339b.a(this.f24340c, com.google.android.libraries.navigation.internal.gs.o.f25222j.c(th));
            return;
        }
        if (th instanceof Error) {
            com.google.android.libraries.navigation.internal.vv.m mVar = this.f24342e;
            mVar.f38112a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.fa.j
                @Override // java.lang.Runnable
                public final void run() {
                    Throwable th2 = th;
                    bx.c(th2);
                    throw new RuntimeException(th2);
                }
            });
        }
        this.f24343f.f24347b.a(4, 0);
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 418)).p("Unexpected Throwable from offline backend");
        this.f24339b.a(this.f24340c, com.google.android.libraries.navigation.internal.gs.o.f25222j.c(th));
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        cy cyVar = (cy) obj;
        boolean z6 = cyVar instanceof ij;
        com.google.android.libraries.navigation.internal.fd.a aVar = this.f24343f.f24347b;
        if (z6) {
            aVar.a(4, -1);
            com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) aVar.f24367a.a(aj.f27377i);
            hp hpVar = ((ij) cyVar).f17219c;
            if (hpVar == null) {
                hpVar = hp.f17126a;
            }
            hl hlVar = hpVar.f17129c;
            if (hlVar == null) {
                hlVar = hl.f17090a;
            }
            at atVarB = at.b(hlVar.f17097g);
            if (atVarB == null) {
                atVarB = at.SUCCESS;
            }
            jVar.b(atVarB.f13398i);
        } else if (cyVar instanceof pj) {
            aVar.a(5, -1);
        } else if (cyVar instanceof pt) {
            aVar.a(6, -1);
        } else if (cyVar instanceof jj) {
            if (((jh) this.f24338a).f17294b == 0) {
                aVar.a(7, -1);
                ((com.google.android.libraries.navigation.internal.kb.j) aVar.f24367a.a(aj.f27378j)).b(((jj) cyVar).f17303b.size());
            }
        } else if (cyVar instanceof jt) {
            aVar.a(8, -1);
            com.google.android.libraries.navigation.internal.kb.j jVar2 = (com.google.android.libraries.navigation.internal.kb.j) aVar.f24367a.a(aj.f27379k);
            jn jnVar = ((jt) cyVar).f17341b;
            if (jnVar == null) {
                jnVar = jn.f17318a;
            }
            jVar2.b(jnVar.f17320b.size());
        }
        this.f24339b.b(this.f24340c, cyVar);
    }
}
