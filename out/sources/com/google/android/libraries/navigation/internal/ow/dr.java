package com.google.android.libraries.navigation.internal.ow;

import androidx.core.math.MathUtils;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.hx;
import com.google.android.libraries.navigation.internal.yc.lx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class dr implements com.google.android.libraries.navigation.internal.ox.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f30629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ps.bn f30630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gt f30631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f30633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f30634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f30635h;

    public dr(gt gtVar, com.google.android.libraries.navigation.internal.ps.bn bnVar, int i7) {
        this(gtVar, bnVar, i7, lx.f40159a);
    }

    private static void l(com.google.android.libraries.navigation.internal.ps.bm bmVar, com.google.android.libraries.navigation.internal.yc.fs fsVar) {
        if (!bmVar.f32548i.c()) {
            fsVar.c(bmVar.f32548i);
        }
        if (!bmVar.f32549j.c()) {
            fsVar.c(bmVar.f32549j);
        }
        if (bmVar.f32550k.c()) {
            return;
        }
        fsVar.c(bmVar.f32550k);
    }

    private final synchronized boolean m(Runnable runnable) {
        boolean z6;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("addRunnableIfNotCachedIsReady");
        try {
            if (this.f30633f) {
                z6 = true;
            } else {
                if (runnable != null) {
                    this.f30629b.add(runnable);
                }
                z6 = false;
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
        return z6;
    }

    private final boolean n(Runnable runnable) {
        boolean zM;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("isReadyAddRunnableIfNot");
        try {
            synchronized (this) {
                try {
                    zM = true;
                    if (!this.f30633f) {
                        if (g() != null && this.f30635h) {
                            synchronized (this) {
                                this.f30633f = true;
                            }
                        } else {
                            zM = m(runnable);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return zM;
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public int a() {
        return this.f30632e;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public Cdo b() {
        Cdo cdo = (Cdo) com.google.android.libraries.navigation.internal.ace.dp.f11800a.q();
        int iA = a();
        if (!cdo.f15117b.G()) {
            cdo.x();
        }
        com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
        dpVar.f11802b |= 2;
        dpVar.f11804d = iA;
        return cdo;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public com.google.android.libraries.navigation.internal.ace.dq c() {
        com.google.android.libraries.navigation.internal.ace.dq dqVar = (com.google.android.libraries.navigation.internal.ace.dq) com.google.android.libraries.navigation.internal.ace.dt.f11815a.q();
        int iA = a();
        if (!dqVar.f15117b.G()) {
            dqVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.dt dtVar = (com.google.android.libraries.navigation.internal.ace.dt) dqVar.f15117b;
        dtVar.f11817b |= 1;
        dtVar.f11819d = iA;
        return dqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public com.google.android.libraries.navigation.internal.ace.dw d() {
        com.google.android.libraries.navigation.internal.ace.dw dwVar = (com.google.android.libraries.navigation.internal.ace.dw) com.google.android.libraries.navigation.internal.ace.ed.f11866a.q();
        int iA = a();
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
        edVar.f11868b |= 8192;
        edVar.f11878l = iA;
        return dwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final com.google.android.libraries.navigation.internal.ace.eq e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dr) {
            dr drVar = (dr) obj;
            gt gtVar = this.f30631d;
            if (gtVar.f30839d == drVar.f30631d.f30839d && this.f30632e == drVar.f30632e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final void f(Runnable runnable) {
        if (n(runnable)) {
            runnable.run();
        }
    }

    public com.google.android.libraries.navigation.internal.ps.bn g() {
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.ps.bn bnVar = this.f30630c;
                com.google.android.libraries.navigation.internal.ps.bn bnVar2 = com.google.android.libraries.navigation.internal.ps.bn.f32553a;
                if (bnVar != bnVar2) {
                    return bnVar;
                }
                int i7 = this.f30632e;
                return i7 != -1 ? this.f30631d.f(i7) : bnVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
    }

    public final int hashCode() {
        return this.f30628a;
    }

    final com.google.android.libraries.navigation.internal.yc.fu i() {
        com.google.android.libraries.navigation.internal.yc.fs fsVar = new com.google.android.libraries.navigation.internal.yc.fs();
        com.google.android.libraries.navigation.internal.ps.bn bnVarG = g();
        for (int i7 = 0; i7 < bnVarG.b(); i7++) {
            com.google.android.libraries.navigation.internal.ps.ai[] aiVarArr = bnVarG.f32559c;
            com.google.android.libraries.navigation.internal.ps.ai aiVar = aiVarArr[MathUtils.clamp(i7, 0, aiVarArr.length - 1)];
            for (com.google.android.libraries.navigation.internal.ps.bm bmVar : aiVar.f32387o) {
                l(bmVar, fsVar);
            }
            for (com.google.android.libraries.navigation.internal.ps.bm bmVar2 : aiVar.f32386n) {
                l(bmVar2, fsVar);
            }
            if (!aiVar.M.c()) {
                fsVar.c(aiVar.M);
            }
        }
        return fsVar.i();
    }

    final com.google.android.libraries.navigation.internal.yc.fu j(com.google.android.libraries.navigation.internal.yc.fu fuVar) {
        return (com.google.android.libraries.navigation.internal.yc.fu) this.f30634g.getAndSet(fuVar);
    }

    public final void k(boolean z6) {
        this.f30635h = z6;
        synchronized (this) {
            try {
                if (n(null)) {
                    this.f30633f = true;
                    com.google.android.libraries.navigation.internal.yc.er erVarO = com.google.android.libraries.navigation.internal.yc.er.o(this.f30629b);
                    this.f30629b.clear();
                    int size = erVarO.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((Runnable) erVarO.get(i7)).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.g
    public final boolean o(com.google.android.libraries.navigation.internal.nu.an anVar, boolean z6) {
        for (int i7 = 0; i7 < 22; i7++) {
            if (!(anVar instanceof dr)) {
                return false;
            }
            com.google.android.libraries.navigation.internal.ps.ai aiVarF = g().f(i7);
            com.google.android.libraries.navigation.internal.ps.ai aiVarF2 = ((dr) anVar).g().f(i7);
            if (aiVarF.H != aiVarF2.H) {
                return false;
            }
            int i8 = hx.f12258a;
            if (i8 == 0) {
                throw null;
            }
            if (com.google.android.libraries.navigation.internal.ps.ay.f(aiVarF.K, i8) != com.google.android.libraries.navigation.internal.ps.ay.f(aiVarF2.K, i8)) {
                return false;
            }
            com.google.android.libraries.navigation.internal.ps.bm[] bmVarArr = z6 ? aiVarF.f32386n : aiVarF.f32387o;
            com.google.android.libraries.navigation.internal.ps.bm[] bmVarArr2 = z6 ? aiVarF2.f32386n : aiVarF2.f32387o;
            if (bmVarArr.length != bmVarArr2.length) {
                return false;
            }
            for (int i9 = 0; i9 < bmVarArr.length; i9++) {
                com.google.android.libraries.navigation.internal.ps.bm bmVar = bmVarArr[i9];
                com.google.android.libraries.navigation.internal.ps.bm bmVar2 = bmVarArr2[i9];
                if (bmVar.f32543d != 0.0f && bmVar2.f32543d != 0.0f && (!bmVar.f32548i.equals(bmVar2.f32548i) || !bmVar.f32549j.equals(bmVar2.f32549j) || !bmVar.f32550k.equals(bmVar2.f32550k) || bmVar.f32545f != bmVar2.f32545f || bmVar.f32546g != bmVar2.f32546g)) {
                    return false;
                }
            }
        }
        return true;
    }

    public dr(gt gtVar, com.google.android.libraries.navigation.internal.ps.bn bnVar, int i7, com.google.android.libraries.navigation.internal.yc.fu fuVar) {
        this.f30633f = false;
        this.f30629b = new ArrayList();
        AtomicReference atomicReference = new AtomicReference(lx.f40159a);
        this.f30634g = atomicReference;
        this.f30631d = gtVar;
        this.f30630c = bnVar;
        this.f30632e = i7;
        this.f30628a = Arrays.hashCode(new Object[]{Integer.valueOf(gtVar.f30839d), Integer.valueOf(i7)});
        atomicReference.set(fuVar);
    }
}
