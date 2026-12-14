package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aaf.ew;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements com.google.android.libraries.navigation.internal.nu.ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ew f7261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Executor f7262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    com.google.android.libraries.navigation.internal.nu.t f7263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nu.y f7264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final dw f7265e;

    public aj(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull ew ewVar) {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7264d = yVar;
        this.f7261a = ewVar;
        this.f7262b = executorA;
        this.f7263c = null;
        this.f7265e = (dw) ed.f11866a.q();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void C(Object obj) {
        this.f7262b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.ai
            @Override // java.lang.Runnable
            public final void run() {
                aj ajVar = this.f7260a;
                if (ajVar.f7263c == null) {
                    return;
                }
                ew ewVar = ajVar.f7261a;
                ewVar.f6631b.h(ewVar);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        this.f7262b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.ag
            @Override // java.lang.Runnable
            public final void run() {
                aj ajVar = this.f7258a;
                if (ajVar.f7263c == null) {
                    return;
                }
                ew ewVar = ajVar.f7261a;
                ewVar.f6631b.f(ewVar);
            }
        });
    }

    public final void c(int i7, int i8) {
        if (this.f7263c != null) {
            return;
        }
        ew ewVar = this.f7261a;
        Bitmap bitmapA = ewVar.f6631b.f6670g.a(ewVar, i7, i8);
        if (bitmapA != null) {
            if ((((ed) this.f7265e.f15117b).f11868b & 128) == 0) {
                com.google.android.libraries.navigation.internal.acj.v vVar = (com.google.android.libraries.navigation.internal.acj.v) com.google.android.libraries.navigation.internal.acj.x.f13031a.q();
                if (!vVar.f15117b.G()) {
                    vVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.x.c((com.google.android.libraries.navigation.internal.acj.x) vVar.f15117b);
                if (!vVar.f15117b.G()) {
                    vVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.x xVar = (com.google.android.libraries.navigation.internal.acj.x) vVar.f15117b;
                xVar.f13033b |= 65536;
                xVar.f13046o = true;
                dw dwVar = this.f7265e;
                fv fvVar = (fv) fy.f12099a.q();
                com.google.android.libraries.navigation.internal.ace.da daVar = (com.google.android.libraries.navigation.internal.ace.da) com.google.android.libraries.navigation.internal.ace.db.f11764a.q();
                if (!daVar.f15117b.G()) {
                    daVar.x();
                }
                com.google.android.libraries.navigation.internal.ace.db dbVar = (com.google.android.libraries.navigation.internal.ace.db) daVar.f15117b;
                dbVar.f11766b |= 1;
                dbVar.f11767c = 0;
                eh ehVar = (eh) em.f11905a.q();
                if (!ehVar.f15117b.G()) {
                    ehVar.x();
                }
                em.c((em) ehVar.f15117b);
                if (!daVar.f15117b.G()) {
                    daVar.x();
                }
                com.google.android.libraries.navigation.internal.ace.db dbVar2 = (com.google.android.libraries.navigation.internal.ace.db) daVar.f15117b;
                em emVar = (em) ehVar.v();
                emVar.getClass();
                dbVar2.f11769e = emVar;
                dbVar2.f11766b |= 4;
                fvVar.c(daVar);
                int iA = this.f7264d.e().a((fy) fvVar.v()).a();
                if (!dwVar.f15117b.G()) {
                    dwVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = dwVar.f15117b;
                ed edVar = (ed) biVar;
                edVar.f11868b |= 8192;
                edVar.f11878l = iA;
                if (!biVar.G()) {
                    dwVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar2 = dwVar.f15117b;
                ed edVar2 = (ed) biVar2;
                edVar2.f11868b |= 32768;
                edVar2.f11880n = Integer.MAX_VALUE;
                if (!biVar2.G()) {
                    dwVar.x();
                }
                ed edVar3 = (ed) dwVar.f15117b;
                edVar3.f11868b |= 128;
                edVar3.f11874h = 3;
                dwVar.E(com.google.android.libraries.navigation.internal.acj.k.f12999a, (com.google.android.libraries.navigation.internal.acj.x) vVar.v());
                dwVar.E(com.google.android.libraries.navigation.internal.acj.k.f13004f, Boolean.TRUE);
            }
            dw dwVar2 = this.f7265e;
            com.google.android.libraries.navigation.internal.ace.dq dqVar = (com.google.android.libraries.navigation.internal.ace.dq) dt.f11815a.q();
            Cdo cdo = (Cdo) com.google.android.libraries.navigation.internal.ace.dp.f11800a.q();
            int i9 = ((com.google.android.libraries.navigation.internal.ow.dr) this.f7264d.e().c(bitmapA)).f30632e;
            if (!cdo.f15117b.G()) {
                cdo.x();
            }
            com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
            dpVar.f11802b |= 2;
            dpVar.f11804d = i9;
            dqVar.d(cdo);
            if (!dwVar2.f15117b.G()) {
                dwVar2.x();
            }
            ed edVar4 = (ed) dwVar2.f15117b;
            dt dtVar = (dt) dqVar.v();
            dtVar.getClass();
            edVar4.f11869c = dtVar;
            edVar4.f11868b |= 1;
            com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
            com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(com.google.android.libraries.geo.mapcore.api.model.z.A(this.f7261a.g().latitude, this.f7261a.g().longitude));
            if (!cVar.f15117b.G()) {
                cVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
            fVarA.getClass();
            dVar.f11759c = fVarA;
            dVar.f11758b = 1 | dVar.f11758b;
            com.google.android.libraries.navigation.internal.ace.b bVar = com.google.android.libraries.navigation.internal.ace.b.TOP;
            if (!cVar.f15117b.G()) {
                cVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
            dVar2.f11760d = bVar.f11546j;
            dVar2.f11758b |= 2;
            if (!dwVar2.f15117b.G()) {
                dwVar2.x();
            }
            ed edVar5 = (ed) dwVar2.f15117b;
            com.google.android.libraries.navigation.internal.ace.d dVar3 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
            dVar3.getClass();
            edVar5.f11871e = dVar3;
            edVar5.f11868b |= 8;
            com.google.android.libraries.navigation.internal.ow.bc bcVarB = ((com.google.android.libraries.navigation.internal.ow.di) this.f7264d.b()).b((ed) this.f7265e.v(), jn.WORLD_ENCODING_LAT_LNG_E7);
            this.f7263c = bcVarB;
            bcVarB.o(this);
        }
    }

    public final void d() {
        if (this.f7263c == null) {
            return;
        }
        this.f7264d.b().h(this.f7263c);
        this.f7264d.b().f(this.f7263c);
        this.f7263c = null;
    }

    public final void e() {
        if (this.f7263c != null) {
            ew ewVar = this.f7261a;
            if (ewVar.f6631b.o(ewVar)) {
                return;
            }
            this.f7264d.b().k(this.f7263c);
        }
    }
}
