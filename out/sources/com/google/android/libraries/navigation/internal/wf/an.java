package com.google.android.libraries.navigation.internal.wf;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.NavigationView;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import com.google.android.libraries.navigation.internal.aaf.hw;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends com.google.android.libraries.navigation.internal.aak.bb implements com.google.android.libraries.navigation.internal.aaf.cm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.environment.ak f38265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.environment.x f38266b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dl f38267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ai f38268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final am f38269f;

    public an(com.google.android.libraries.navigation.environment.ak akVar, dl dlVar, ai aiVar, am amVar) {
        this.f38265a = akVar;
        this.f38267d = dlVar;
        this.f38268e = aiVar;
        this.f38269f = amVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aak.bb
    public final com.google.android.libraries.navigation.internal.oe.k a(com.google.android.libraries.navigation.internal.aaf.be beVar, com.google.android.libraries.navigation.internal.aaf.m mVar, com.google.android.libraries.navigation.internal.aaf.fy fyVar) {
        return this.f38265a;
    }

    @Override // com.google.android.libraries.navigation.internal.aak.bb
    public final com.google.android.libraries.navigation.internal.aaf.bq b(Context context, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.no.i iVar, float f7) {
        return new aj(this.f38268e);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cm
    public final com.google.android.libraries.navigation.internal.aaf.bv c(com.google.android.libraries.navigation.internal.aaf.af afVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.aaf.bq bqVar, com.google.android.libraries.navigation.internal.aaf.fh fhVar) {
        ak akVar = new ak(afVar, acVar, bqVar, fhVar, this.f38267d);
        NavigationView navigationView = (NavigationView) ((com.google.android.libraries.navigation.ar) this.f38269f).f5735a.get();
        if (navigationView != null) {
            navigationView.f5619h = akVar;
        }
        return akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cm
    public final com.google.android.libraries.navigation.internal.aaf.dn d(Context context, Cif cif) {
        return fh.f38515a;
    }

    @Override // com.google.android.libraries.navigation.internal.aak.bb
    public final com.google.android.libraries.navigation.internal.aaf.ee e(com.google.android.libraries.navigation.internal.oe.k kVar, com.google.android.libraries.navigation.internal.aal.as asVar, String str, @Nullable Integer num, boolean z6, boolean z7, @Nullable com.google.android.libraries.navigation.internal.vg.e eVar, com.google.android.libraries.navigation.internal.aaf.be beVar) {
        com.google.android.libraries.navigation.environment.h hVarBu = this.f38265a.bu();
        hVarBu.f5920b = asVar;
        hVarBu.f5921c = str;
        hVarBu.f5922d = num;
        hVarBu.f5924f = Boolean.valueOf(z7);
        com.google.android.libraries.navigation.internal.ael.j.b(beVar);
        hVarBu.f5925g = beVar;
        hVarBu.f5923e = Boolean.valueOf(z6);
        com.google.android.libraries.navigation.internal.ael.j.a(hVarBu.f5920b, com.google.android.libraries.navigation.internal.ov.j.class);
        com.google.android.libraries.navigation.internal.ael.j.a(hVarBu.f5921c, String.class);
        com.google.android.libraries.navigation.internal.ael.j.a(hVarBu.f5923e, Boolean.class);
        com.google.android.libraries.navigation.internal.ael.j.a(hVarBu.f5924f, Boolean.class);
        com.google.android.libraries.navigation.internal.ael.j.a(hVarBu.f5925g, com.google.android.libraries.navigation.internal.aaf.be.class);
        com.google.android.libraries.navigation.environment.i iVar = new com.google.android.libraries.navigation.environment.i(hVarBu.f5919a, hVarBu.f5920b, hVarBu.f5921c, hVarBu.f5922d, hVarBu.f5923e, hVarBu.f5924f, hVarBu.f5925g);
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f38266b == null);
        this.f38266b = iVar;
        return iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cm
    public final com.google.android.libraries.navigation.internal.aaf.fh f(@NonNull com.google.android.libraries.navigation.internal.aaf.be beVar, @NonNull com.google.android.libraries.navigation.internal.aaf.ac acVar, @NonNull com.google.android.libraries.navigation.internal.aaf.ff ffVar, @NonNull com.google.android.libraries.navigation.internal.aaf.fj fjVar, @NonNull com.google.android.libraries.navigation.internal.lq.o oVar, @NonNull hw hwVar, @NonNull com.google.android.libraries.navigation.internal.ya.br brVar, @Nullable com.google.android.libraries.navigation.internal.aaf.bq bqVar) {
        return new at(beVar, acVar, ffVar, fjVar, oVar, hwVar, brVar, bqVar, this.f38265a);
    }

    @Override // com.google.android.libraries.navigation.internal.aak.bb
    public final com.google.android.libraries.navigation.internal.aaf.fj g(com.google.android.libraries.navigation.internal.nu.y yVar, com.google.android.libraries.navigation.internal.aaf.be beVar, com.google.android.libraries.navigation.internal.aak.al alVar, com.google.android.libraries.navigation.internal.nw.h hVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.np.f fVar, com.google.android.libraries.navigation.internal.oq.s sVar) {
        as asVar = new as(this.f38265a.aQ(), sVar, this.f38265a.B(), this.f38265a.G(), this.f38265a.ah(), this.f38265a.ag(), fVar, new com.google.android.libraries.navigation.internal.oj.i(new com.google.android.libraries.navigation.internal.oj.m(beVar.f6308a.getResources().getDisplayMetrics(), ((com.google.android.libraries.navigation.internal.nv.b) this.f38265a.H().a()).f29527a)), acVar, com.google.android.libraries.navigation.internal.iv.a.b(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wf.al
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f38264a.f38265a.am().n();
            }
        }));
        NavigationView navigationView = (NavigationView) ((com.google.android.libraries.navigation.ar) this.f38269f).f5735a.get();
        if (navigationView != null) {
            navigationView.f5618g = asVar;
        }
        return new av(asVar);
    }
}
