package com.google.android.libraries.navigation.internal.pl;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.ps.ca;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends x {
    private ScheduledFuture P;
    private final float Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31957a;

    public aa(ax axVar, com.google.android.libraries.navigation.internal.oj.t tVar, aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar, com.google.android.libraries.navigation.internal.po.j jVar, k kVar2, com.google.android.libraries.navigation.internal.pn.d dVar, com.google.android.libraries.navigation.internal.mb.b bVar, ScheduledExecutorService scheduledExecutorService, com.google.android.libraries.navigation.internal.oo.f fVar, com.google.android.libraries.navigation.internal.ql.f fVar2, int i7, boolean z6, long j7, com.google.android.libraries.navigation.internal.qb.a aVar, ba baVar, boolean z7, com.google.android.libraries.navigation.internal.aei.a aVar2, boolean z8) {
        super(axVar, tVar, awVar, caVar, kVar, jVar, kVar2, dVar, bVar, scheduledExecutorService, fVar2, fVar, null, null, i7, true, 256, false, z6, null, aVar, baVar, z7, aVar2, false, false, null, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        this.f31957a = j7;
        this.Q = 30.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x
    public final synchronized void D(com.google.android.libraries.navigation.internal.oj.t tVar, Set set) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TrafficTileOverlay.updateCamera");
        try {
            if (tVar.u().f30062k < this.Q) {
                super.D(tVar, set);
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

    @Override // com.google.android.libraries.navigation.internal.pl.x
    public final x g(ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar) {
        return new aa(this.B, this.I, this.f32049d, caVar, kVar, this.f32052g.c(caVar, kVar), this.A, this.E, this.f32056k, this.D, this.f32067v, this.f32051f, this.f32054i, this.f32063r, this.f31957a, this.O, this.H, this.K, this.L, false);
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x
    public final void h() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TrafficTileOverlay.cancelTileRefresh");
        try {
            ScheduledFuture scheduledFuture = this.P;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.P = null;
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

    @Override // com.google.android.libraries.navigation.internal.pl.x
    public final void i() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TrafficTileOverlay.startTileRefresh");
        try {
            this.P = this.D.scheduleAtFixedRate(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pl.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32098a.y();
                }
            }, 0L, this.f31957a, TimeUnit.MILLISECONDS);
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

    @Override // com.google.android.libraries.navigation.internal.pl.x, com.google.android.libraries.navigation.internal.pl.d
    public final void m(com.google.android.libraries.navigation.internal.pz.f fVar, boolean z6) {
        if (fVar.b() == com.google.android.libraries.navigation.internal.pz.e.f33098a) {
            fVar = com.google.android.libraries.navigation.internal.pz.e.f33099b.a(false);
        }
        super.m(fVar, z6);
    }
}
