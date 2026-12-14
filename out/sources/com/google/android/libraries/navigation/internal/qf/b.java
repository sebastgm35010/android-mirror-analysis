package com.google.android.libraries.navigation.internal.qf;

import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.az;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.dv.o;
import com.google.android.libraries.navigation.internal.dv.r;
import com.google.android.libraries.navigation.internal.dv.s;
import com.google.android.libraries.navigation.internal.gb.f;
import com.google.android.libraries.navigation.internal.gb.h;
import com.google.android.libraries.navigation.internal.gb.k;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.cb;
import com.google.android.libraries.navigation.internal.ps.t;
import com.google.android.libraries.navigation.internal.qe.g;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bx f33616a = new bx(-1, -1, -1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f33617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f33618c;

    public b(f fVar, aw awVar, int i7) {
        an anVar = awVar.f3671c;
        this.f33618c = new k(i7, h.SOFT_IN_MEMORY_TILE, fVar, com.google.android.libraries.navigation.internal.wo.b.e(anVar));
        r rVar = (r) s.f23223a.q();
        ca caVar = ca.f32604g;
        bx bxVar = f33616a;
        o oVarA = cb.a(awVar, caVar, bxVar, "", "");
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        s sVar = (s) rVar.f15117b;
        oVarA.getClass();
        sVar.f23226c = oVarA;
        sVar.f23225b |= 1;
        this.f33617b = new t((s) rVar.v(), anVar, bxVar, az.UNKNOWN);
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final bw b(bx bxVar) {
        synchronized (this.f33618c) {
            try {
                a aVar = (a) this.f33618c.f(bxVar);
                bw bwVar = null;
                if (aVar == null) {
                    return null;
                }
                bw bwVar2 = aVar.f33615b;
                if (bwVar2 != null) {
                    bwVar = bwVar2;
                } else {
                    SoftReference softReference = aVar.f33614a;
                    if (softReference != null) {
                        bwVar = (bw) softReference.get();
                    }
                }
                if (bwVar == null) {
                    this.f33618c.g(bxVar);
                }
                return bwVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void e(bx bxVar, bw bwVar) {
        synchronized (this.f33618c) {
            this.f33618c.m(bxVar, new a(bwVar));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void f(bx bxVar) {
        e(bxVar, this.f33617b);
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean h(bx bxVar) {
        return b(bxVar) != null;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean j(bw bwVar) {
        return bwVar == this.f33617b;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void t() {
        synchronized (this.f33618c) {
            this.f33618c.k();
        }
    }
}
