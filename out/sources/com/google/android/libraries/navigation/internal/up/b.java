package com.google.android.libraries.navigation.internal.up;

import android.content.Context;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.tz.y;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.mapbox.maps.plugin.viewport.ViewportConstantsKt;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class b extends y<com.google.android.libraries.navigation.internal.sn.j> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.d f37652x;

    public b(Context context, com.google.android.libraries.navigation.internal.bq.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.navigation.internal.rp.d dVar3, com.google.android.libraries.navigation.internal.rr.h hVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, at atVar, com.google.android.libraries.navigation.internal.cq.a aVar, com.google.android.libraries.navigation.internal.sn.j jVar) {
        super(jVar, context, eVar, dVar2, dVar3, hVar, context.getResources(), bVar, nVar, hVar2, blVar, executor, ViewportConstantsKt.DEFAULT_TRANSITION_MAX_DURATION_MS, aVar);
        this.f37652x = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public List<com.google.android.libraries.navigation.internal.ua.d.b> G() {
        int i7 = er.f39868d;
        return lr.f40142a;
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public void b() {
        this.f37212m = ((com.google.android.libraries.navigation.internal.sn.j) this.f37200a).f35875a;
        this.f37213n = this.f37206g.getString(com.google.android.libraries.navigation.internal.ef.h.U);
        J(X().a());
        com.google.android.libraries.navigation.internal.un.b bVar = ((com.google.android.libraries.navigation.internal.sn.j) this.f37200a).f35876b;
        ar.q(bVar);
        ah ahVarA = com.google.android.libraries.navigation.internal.cf.d.a(bVar.b(), bVar.a(), this.f37652x, new com.google.android.libraries.navigation.internal.bq.b() { // from class: com.google.android.libraries.navigation.internal.up.a
            @Override // com.google.android.libraries.navigation.internal.bq.b
            public final void a(ah ahVar) {
                this.f37651a.M(ahVar);
            }
        });
        if (ahVarA == null) {
            ahVarA = ai.c();
        }
        M(ahVarA);
        super.b();
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.c f() {
        return com.google.android.libraries.navigation.internal.ua.d.c.DEFAULT;
    }
}
