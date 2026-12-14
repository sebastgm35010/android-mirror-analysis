package com.google.android.libraries.navigation.internal.po;

import android.content.res.Resources;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ab;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.ace.jd;
import com.google.android.libraries.navigation.internal.ace.jf;
import com.google.android.libraries.navigation.internal.nu.v;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.ps.ac;
import com.google.android.libraries.navigation.internal.ps.af;
import com.google.android.libraries.navigation.internal.ps.by;
import com.google.android.libraries.navigation.internal.ps.cj;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f32201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f32202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Resources f32203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ba f32204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final br f32205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final br f32206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f32207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f32208h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final br f32209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final br f32210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final br f32211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final gn f32212l;

    public a(s sVar, com.google.android.libraries.navigation.internal.kc.b bVar, gn gnVar, Resources resources, ba baVar, br brVar, br brVar2, com.google.android.libraries.navigation.internal.aei.a aVar, boolean z6, br brVar3, br brVar4, br brVar5) {
        this.f32201a = sVar;
        this.f32202b = bVar;
        this.f32212l = gnVar;
        this.f32203c = resources;
        this.f32204d = baVar;
        this.f32205e = brVar;
        this.f32206f = brVar2;
        this.f32207g = aVar;
        this.f32209i = brVar3;
        this.f32210j = brVar4;
        this.f32211k = brVar5;
    }

    final com.google.android.libraries.navigation.internal.pq.e a(ac acVar, com.google.android.libraries.navigation.internal.pq.f fVar, ax axVar, v vVar, com.google.android.libraries.navigation.internal.qh.h hVar) {
        by byVar = new by(acVar.f32335a, new com.google.android.libraries.navigation.internal.ps.s(), 0, jd.f12378a, jf.f12387d);
        ez ezVar = lw.f40155b;
        String str = acVar.b().f23235l;
        ab abVar = new ab(byVar, axVar, this.f32212l, this.f32203c, acVar, null, 0, null, -1L, -1L, fVar, null, null, hVar, this.f32204d, ezVar);
        abVar.r(acVar, ((com.google.android.libraries.navigation.internal.pq.a) fVar).f32305c, vVar);
        return abVar;
    }

    final com.google.android.libraries.navigation.internal.pq.e b(cj cjVar, com.google.android.libraries.navigation.internal.pq.f fVar, com.google.android.libraries.navigation.internal.ps.v vVar, ax axVar, af afVar, com.google.android.libraries.navigation.internal.qh.h hVar) {
        com.google.android.libraries.navigation.internal.pq.a aVar = (com.google.android.libraries.navigation.internal.pq.a) fVar;
        return ab.D(cjVar, aVar.f32306d, aVar.f32305c, axVar, this.f32201a, this.f32202b, this.f32212l, this.f32203c, vVar, afVar, fVar, hVar, this.f32204d, ((Boolean) this.f32205e.a()).booleanValue(), ((Boolean) this.f32206f.a()).booleanValue(), (com.google.android.libraries.navigation.internal.oh.f) this.f32207g.a(), false, ((Boolean) this.f32209i.a()).booleanValue(), ((Boolean) this.f32210j.a()).booleanValue(), ((Boolean) this.f32211k.a()).booleanValue());
    }
}
