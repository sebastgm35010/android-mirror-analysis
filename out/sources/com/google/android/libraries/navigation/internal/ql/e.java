package com.google.android.libraries.navigation.internal.ql;

import com.google.android.libraries.geo.mapcore.api.model.j;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.fs;
import com.google.android.libraries.navigation.internal.ace.ga;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adz.o;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.ac;
import com.google.android.libraries.navigation.internal.ju.y;
import com.google.android.libraries.navigation.internal.pf.cj;
import com.google.android.libraries.navigation.internal.pf.dj;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ml;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.yu.av;
import com.google.android.libraries.navigation.internal.yu.ax;
import com.google.android.libraries.navigation.internal.yu.ay;
import com.google.android.libraries.navigation.internal.yw.ao;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f33763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.d f33764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f33765c;

    public e(n nVar) {
        ml.h();
        this.f33764b = com.google.android.libraries.navigation.internal.jp.d.f26924a;
        ar.q(nVar);
        this.f33763a = nVar;
        y yVar = new y();
        cf cfVar = o.f16003r;
        yVar.f27003c = cfVar;
        ay ayVar = ay.f41040a;
        av avVar = (av) ayVar.q();
        int i7 = ax.f41037b;
        if (!avVar.f15117b.G()) {
            avVar.x();
        }
        ay ayVar2 = (ay) avVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        ayVar2.f41043c = i8;
        ayVar2.f41042b |= 1;
        yVar.f((ay) avVar.v());
        yVar.a();
        y yVar2 = new y();
        yVar2.f27003c = cfVar;
        av avVar2 = (av) ayVar.q();
        int i9 = ax.f41038c;
        if (!avVar2.f15117b.G()) {
            avVar2.x();
        }
        ay ayVar3 = (ay) avVar2.f15117b;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        ayVar3.f41043c = i10;
        ayVar3.f41042b |= 1;
        yVar2.f((ay) avVar2.v());
        yVar2.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ak
    public final void a(cj cjVar) {
        this.f33765c = cjVar.f31624b;
    }

    @Override // com.google.android.libraries.navigation.internal.ql.c
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.ob.a b(ed edVar, fq fqVar, j jVar, boolean z6, dj djVar) {
        fq fqVar2 = edVar.f11887u;
        if (fqVar2 == null) {
            fqVar2 = fq.f12061a;
        }
        bh bhVarS = bi.s(fs.f12084u);
        fqVar2.h(bhVarS);
        Object objK = fqVar2.A.k(bhVarS.f15126d);
        if (((ga) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12109b) {
            return null;
        }
        return new a(edVar, fqVar, z6, djVar, jVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ql.c
    public final com.google.android.libraries.navigation.internal.jp.e c() throws b {
        ar.a(true);
        throw new b();
    }

    @Override // com.google.android.libraries.navigation.internal.ql.c
    public final void d() {
        this.f33763a.d(this.f33764b, new ac(ao.LONG_PRESS), ab.c(o.f16003r));
    }
}
