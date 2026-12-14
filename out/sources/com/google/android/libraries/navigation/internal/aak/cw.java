package com.google.android.libraries.navigation.internal.aak;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.navigation.internal.aaf.fh;
import com.google.android.libraries.navigation.internal.aaf.fj;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class cw extends com.google.android.libraries.navigation.internal.nu.ao implements fj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final al f7424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public fh f7425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    boolean f7426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nu.y f7427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aaf.be f7428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nw.h f7429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aam.a f7430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aam.b f7431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final Executor f7432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f7433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f7434k;

    public cw(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull com.google.android.libraries.navigation.internal.aaf.be beVar, @NonNull al alVar, @NonNull com.google.android.libraries.navigation.internal.nw.h hVar) {
        com.google.android.libraries.navigation.internal.aam.a aVar = new com.google.android.libraries.navigation.internal.aam.a();
        com.google.android.libraries.navigation.internal.aam.b bVar = new com.google.android.libraries.navigation.internal.aam.b();
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7427d = yVar;
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
        this.f7428e = beVar;
        this.f7424a = alVar;
        this.f7429f = hVar;
        this.f7430g = aVar;
        this.f7431h = bVar;
        this.f7432i = executorA;
        this.f7426c = false;
        this.f7433j = false;
        this.f7425b = null;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        this.f7432i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.cv
            @Override // java.lang.Runnable
            public final void run() {
                cw cwVar = this.f7423a;
                fh fhVar = cwVar.f7425b;
                if (fhVar != null) {
                    fhVar.i();
                }
                al alVar = cwVar.f7424a;
                alVar.f7267a.a();
                alVar.f7269c.c();
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void a() {
        this.f7430g.f7897c.a(0.0f);
        com.google.android.libraries.navigation.internal.aam.b bVar = this.f7431h;
        bVar.f7905d.a(0.0f);
        bVar.f7906e.a().d(bVar.f7905d);
        bVar.f7911j = false;
        this.f7434k = false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void b() {
        boolean z6;
        if (this.f7426c) {
            z6 = true;
        } else {
            com.google.android.libraries.navigation.internal.aam.a aVar = this.f7430g;
            com.google.android.libraries.navigation.internal.nu.y yVar = this.f7427d;
            com.google.android.libraries.navigation.internal.aaf.be beVar = this.f7428e;
            com.google.android.libraries.navigation.internal.nw.h hVar = this.f7429f;
            f fVar = f.f7530a;
            cu cuVar = cu.f7421b;
            com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
            com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
            com.google.android.libraries.navigation.internal.aad.s.k(hVar, "clientRenderOpFactory");
            com.google.android.libraries.navigation.internal.aad.s.k(cuVar, "multiZoomStyleFactoryPhoenix");
            com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
            aVar.f7898d = yVar;
            com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
            aVar.f7899e = beVar;
            com.google.android.libraries.navigation.internal.aad.s.k(cuVar, "multiZoomStyleFactoryPhoenix");
            aVar.f7900f = cuVar;
            hy hyVar = (hy) hz.f12260a.q();
            int iD = aVar.f7899e.d(com.google.android.libraries.navigation.internal.aam.a.f7896b);
            if (!hyVar.f15117b.G()) {
                hyVar.x();
            }
            hz hzVar = (hz) hyVar.f15117b;
            hzVar.f12262b |= 1;
            hzVar.f12263c = iD;
            int iA = fVar.a(2.0f, aVar.f7899e.b());
            if (!hyVar.f15117b.G()) {
                hyVar.x();
            }
            hz hzVar2 = (hz) hyVar.f15117b;
            hzVar2.f12262b |= 8;
            hzVar2.f12265e = iA;
            aVar.f7901g = aVar.f7900f.b(aVar.f7898d, hyVar, aVar.f7899e.d(com.google.android.libraries.navigation.internal.aam.a.f7895a), Float.MAX_VALUE);
            com.google.android.libraries.navigation.internal.nu.j jVarD = hVar.d(0.0d, 0.0d, 100, 1.0f, true, aVar.f7898d.e().i().c(aVar.f7901g), false, true, 3, 2147483646, 0);
            aVar.f7897c = jVarD;
            jVarD.a(0.0f);
            yVar.a().e(aVar.f7897c);
            com.google.android.libraries.navigation.internal.aam.b bVar = this.f7431h;
            com.google.android.libraries.navigation.internal.nu.y yVar2 = this.f7427d;
            com.google.android.libraries.navigation.internal.aaf.be beVar2 = this.f7428e;
            com.google.android.libraries.navigation.internal.nw.h hVar2 = this.f7429f;
            com.google.android.libraries.navigation.internal.aad.s.k(yVar2, "phoenixGoogleMap");
            bVar.f7906e = yVar2;
            com.google.android.libraries.navigation.internal.aad.s.k(beVar2, "contextManager");
            bVar.f7907f = beVar2;
            com.google.android.libraries.navigation.internal.aad.s.k(cuVar, "multiZoomStyleFactoryPhoenix");
            bVar.f7908g = cuVar;
            com.google.android.libraries.navigation.internal.aad.s.k(hVar2, "clientRenderOpFactory");
            com.google.android.libraries.navigation.internal.nu.j jVarD2 = hVar2.d(0.0d, 0.0d, 4, 1.0f, true, bVar.a(com.google.android.libraries.navigation.internal.aam.b.f7902a), false, false, 3, Integer.MAX_VALUE, 0);
            bVar.f7905d = jVarD2;
            com.google.android.libraries.navigation.internal.nu.i iVarC = jVarD2.c();
            iVarC.d(beVar2.a(com.google.android.libraries.navigation.internal.aam.b.f7904c), com.google.android.libraries.navigation.internal.nu.h.PIXEL);
            bVar.f7905d.d(iVarC);
            bVar.f7905d.a(0.0f);
            bVar.f7909h = null;
            bVar.f7911j = false;
            if (this.f7433j) {
                this.f7431h.c(this);
            }
            z6 = true;
            this.f7426c = true;
        }
        this.f7430g.f7897c.a(1.0f);
        com.google.android.libraries.navigation.internal.aam.b bVar2 = this.f7431h;
        bVar2.f7911j = z6;
        bVar2.f7905d.a(1.0f);
        bVar2.b();
        this.f7434k = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void c(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void d() {
        if (this.f7426c) {
            com.google.android.libraries.navigation.internal.aam.a aVar = this.f7430g;
            aVar.f7900f.d(aVar.f7898d, aVar.f7901g);
            com.google.android.libraries.navigation.internal.aam.b bVar = this.f7431h;
            int i7 = bVar.f7912k.get(com.google.android.libraries.navigation.internal.aam.b.f7902a, -1);
            if (i7 != -1) {
                bVar.f7908g.d(bVar.f7906e, i7);
            }
            int i8 = bVar.f7912k.get(com.google.android.libraries.navigation.internal.aam.b.f7903b, -1);
            if (i8 != -1) {
                bVar.f7908g.d(bVar.f7906e, i8);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void e(boolean z6) {
        this.f7433j = z6;
        if (this.f7426c) {
            if (z6) {
                this.f7431h.c(this);
                return;
            }
            com.google.android.libraries.navigation.internal.aam.b bVar = this.f7431h;
            com.google.android.libraries.navigation.internal.aad.s.k(bVar.f7905d, TtmlNode.TEXT_EMPHASIS_MARK_DOT);
            bVar.f7905d.k();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void f(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void g(@Nullable fh fhVar) {
        this.f7425b = fhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void h(Location location) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = com.google.android.libraries.geo.mapcore.api.model.z.A(location.getLatitude(), location.getLongitude());
        float accuracy = location.getAccuracy();
        com.google.android.libraries.navigation.internal.aam.a aVar = this.f7430g;
        com.google.android.libraries.navigation.internal.nu.i iVarC = aVar.f7897c.c();
        iVarC.b(zVarA);
        iVarC.e(accuracy + accuracy, zVarA.b());
        aVar.f7897c.d(iVarC);
        com.google.android.libraries.navigation.internal.aam.b bVar = this.f7431h;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = bVar.f7909h;
        bVar.f7909h = zVarA;
        com.google.android.libraries.navigation.internal.nu.i iVarC2 = bVar.f7905d.c();
        iVarC2.b(zVarA);
        if (bVar.f7910i) {
            iVarC2.c(iVarC2.f29518d, zVarA);
        }
        bVar.f7905d.d(iVarC2);
        if (zVar == null) {
            bVar.b();
        }
        boolean zHasBearing = location.hasBearing();
        com.google.android.libraries.navigation.internal.aam.b bVar2 = this.f7431h;
        com.google.android.libraries.navigation.internal.aad.s.k(bVar2.f7907f, "contextManager");
        com.google.android.libraries.navigation.internal.aad.s.k(bVar2.f7906e, "phoenixGoogleMap");
        if (bVar2.f7910i != zHasBearing) {
            bVar2.f7910i = zHasBearing;
            if (!zHasBearing) {
                com.google.android.libraries.navigation.internal.nu.i iVarC3 = bVar2.f7905d.c();
                iVarC3.c(0.0f, new com.google.android.libraries.geo.mapcore.api.model.z());
                bVar2.f7905d.d(iVarC3);
            }
            com.google.android.libraries.navigation.internal.nu.j jVar = bVar2.f7905d;
            int i7 = zHasBearing ? com.google.android.libraries.navigation.internal.aam.b.f7903b : com.google.android.libraries.navigation.internal.aam.b.f7902a;
            int i8 = bVar2.f7912k.get(i7, -1);
            jVar.b(i8 == -1 ? bVar2.a(i7) : bVar2.f7906e.e().i().c(i8));
        }
        if (zHasBearing) {
            com.google.android.libraries.navigation.internal.aam.b bVar3 = this.f7431h;
            float bearing = location.getBearing();
            if (bVar3.f7910i) {
                com.google.android.libraries.navigation.internal.nu.i iVarC4 = bVar3.f7905d.c();
                iVarC4.c(bearing, iVarC4.f29515a);
                bVar3.f7905d.d(iVarC4);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final boolean i() {
        return this.f7434k;
    }
}
