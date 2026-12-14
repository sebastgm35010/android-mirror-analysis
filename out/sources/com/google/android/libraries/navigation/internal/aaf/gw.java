package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class gw extends com.google.android.libraries.navigation.internal.aae.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ gx f6829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.abd.bw f6831d;

    public gw(gx gxVar, boolean z6, com.google.android.libraries.navigation.internal.abd.bw bwVar) {
        this.f6829b = gxVar;
        this.f6830c = z6;
        this.f6831d = bwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final boolean e() {
        return this.f6830c;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final int h() {
        return 75;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void i(DataOutputStream dataOutputStream) throws IOException {
        com.google.android.libraries.navigation.internal.aef.u uVar = (com.google.android.libraries.navigation.internal.aef.u) com.google.android.libraries.navigation.internal.aef.v.f17668a.q();
        synchronized (this.f6829b) {
            try {
                for (com.google.android.libraries.navigation.internal.aef.en enVar : this.f6829b.f6836d) {
                    com.google.android.libraries.navigation.internal.aef.ek ekVar = (com.google.android.libraries.navigation.internal.aef.ek) com.google.android.libraries.navigation.internal.aef.en.f16800a.q();
                    if ((enVar.f16801b & 1) != 0) {
                        com.google.android.libraries.navigation.internal.aef.em emVarB = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
                        if (emVarB == null) {
                            emVarB = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
                        }
                        if (!ekVar.f15117b.G()) {
                            ekVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.en enVar2 = (com.google.android.libraries.navigation.internal.aef.en) ekVar.f15117b;
                        enVar2.f16804e = emVarB.dX;
                        enVar2.f16801b = 1 | enVar2.f16801b;
                    }
                    if ((enVar.f16801b & 2) != 0) {
                        long j7 = enVar.f16805f;
                        if (!ekVar.f15117b.G()) {
                            ekVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.en enVar3 = (com.google.android.libraries.navigation.internal.aef.en) ekVar.f15117b;
                        enVar3.f16801b |= 2;
                        enVar3.f16805f = j7;
                    }
                    uVar.d(ekVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        gx gxVar = this.f6829b;
        com.google.android.libraries.navigation.internal.aef.s sVar = (com.google.android.libraries.navigation.internal.aef.s) com.google.android.libraries.navigation.internal.aef.t.f17652a.q();
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        Context context = gxVar.f6850r;
        com.google.android.libraries.navigation.internal.aef.t.e((com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b);
        boolean z6 = com.google.android.libraries.navigation.internal.aad.y.c(context) || com.google.android.libraries.navigation.internal.aad.y.b();
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = sVar.f15117b;
        com.google.android.libraries.navigation.internal.aef.t tVar = (com.google.android.libraries.navigation.internal.aef.t) biVar;
        tVar.f17654b |= 2;
        tVar.f17656d = z6;
        if (!biVar.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t.g((com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b);
        com.google.android.libraries.navigation.internal.acg.ab abVar = (com.google.android.libraries.navigation.internal.acg.ab) this.f6829b.f6852t.a();
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar2 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        abVar.getClass();
        tVar2.f17660h = abVar;
        tVar2.f17654b |= 32;
        com.google.android.libraries.navigation.internal.abd.bw bwVar = this.f6831d;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar3 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        bwVar.getClass();
        tVar3.f17663k = bwVar;
        tVar3.f17654b |= 256;
        com.google.android.libraries.navigation.internal.aef.t tVar4 = (com.google.android.libraries.navigation.internal.aef.t) sVar.v();
        if (!uVar.f15117b.G()) {
            uVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.v vVar = (com.google.android.libraries.navigation.internal.aef.v) uVar.f15117b;
        tVar4.getClass();
        vVar.f17672d = tVar4;
        vVar.f17670b |= 1;
        if (com.google.android.libraries.navigation.internal.aad.p.f(gx.f6832a, 4)) {
            gx.k(uVar);
        }
        com.google.android.libraries.navigation.internal.aad.u.f6120a.b(dataOutputStream, uVar.v());
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void j(DataInputStream dataInputStream) throws IOException {
        com.google.android.libraries.navigation.internal.abd.cg cgVar;
        gx gxVar;
        gt gtVar;
        com.google.android.libraries.navigation.internal.aef.y yVar = (com.google.android.libraries.navigation.internal.aef.y) com.google.android.libraries.navigation.internal.aad.u.f6120a.a((com.google.android.libraries.navigation.internal.adh.dg) com.google.android.libraries.navigation.internal.aef.y.f17677a.H(7), dataInputStream);
        if (com.google.android.libraries.navigation.internal.aad.p.f(gx.f6832a, 4)) {
            gx.l(yVar);
        }
        synchronized (this.f6829b) {
            try {
                cgVar = null;
                boolean z6 = false;
                for (com.google.android.libraries.navigation.internal.aef.en enVar : yVar.f17680c) {
                    if ((enVar.f16801b & 2) != 0 && this.f6829b.j(enVar)) {
                        this.f6829b.i(enVar);
                        com.google.android.libraries.navigation.internal.aef.em emVarB = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
                        if (emVarB == null) {
                            emVarB = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
                        }
                        if (emVarB == com.google.android.libraries.navigation.internal.aef.em.MAPS_API_PARAMETERS && (enVar.f16803d & 262144) != 0 && (cgVar = enVar.Q) == null) {
                            cgVar = com.google.android.libraries.navigation.internal.abd.cg.f10081a;
                        }
                        z6 = true;
                    }
                }
                if (z6) {
                    gx gxVar2 = this.f6829b;
                    com.google.android.libraries.navigation.internal.aef.x xVar = (com.google.android.libraries.navigation.internal.aef.x) com.google.android.libraries.navigation.internal.aef.y.f17677a.q();
                    xVar.c(gxVar2.f6836d);
                    gxVar2.f6854v = (com.google.android.libraries.navigation.internal.aef.y) xVar.v();
                    ((com.google.android.libraries.navigation.internal.aad.h) gxVar2.f6853u.a()).b(gxVar2.f6854v);
                }
                gxVar = this.f6829b;
                gxVar.f6848p = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        gxVar.d();
        if (cgVar != null && (gtVar = this.f6829b.f6851s) != null) {
            gtVar.j(cgVar);
        }
        synchronized (this.f6829b.f6847o) {
            try {
                this.f6829b.f6846n = false;
                if (this.f6829b.f6845m) {
                    this.f6829b.g();
                } else {
                    this.f6829b.f6844l = gx.f6834c.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.gv
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6828a.k();
                        }
                    }, 3L, TimeUnit.HOURS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ void k() {
        this.f6829b.g();
    }
}
