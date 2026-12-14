package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class am implements com.google.android.libraries.navigation.internal.pt.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ez f21920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bs.bn f21921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ak f21922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.bg f21923d = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.bg f21924e = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.bg f21925f = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.bg f21926g = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f21927h = new float[8];

    static {
        ev evVar = new ev();
        evVar.e(com.google.android.libraries.navigation.internal.ace.b.BOTTOM, new com.google.android.libraries.geo.mapcore.api.model.bg(0.0f, 1.0f));
        com.google.android.libraries.navigation.internal.ace.b bVar = com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar = new com.google.android.libraries.geo.mapcore.api.model.bg(-1.0f, 1.0f);
        com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar, bgVar);
        evVar.e(bVar, bgVar);
        com.google.android.libraries.navigation.internal.ace.b bVar2 = com.google.android.libraries.navigation.internal.ace.b.BOTTOM_RIGHT;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = new com.google.android.libraries.geo.mapcore.api.model.bg(1.0f, 1.0f);
        com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar2, bgVar2);
        evVar.e(bVar2, bgVar2);
        evVar.e(com.google.android.libraries.navigation.internal.ace.b.TOP, new com.google.android.libraries.geo.mapcore.api.model.bg(0.0f, -1.0f));
        com.google.android.libraries.navigation.internal.ace.b bVar3 = com.google.android.libraries.navigation.internal.ace.b.TOP_LEFT;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = new com.google.android.libraries.geo.mapcore.api.model.bg(-1.0f, -1.0f);
        com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar3, bgVar3);
        evVar.e(bVar3, bgVar3);
        com.google.android.libraries.navigation.internal.ace.b bVar4 = com.google.android.libraries.navigation.internal.ace.b.TOP_RIGHT;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = new com.google.android.libraries.geo.mapcore.api.model.bg(1.0f, -1.0f);
        com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar4, bgVar4);
        evVar.e(bVar4, bgVar4);
        evVar.e(com.google.android.libraries.navigation.internal.ace.b.LEFT, new com.google.android.libraries.geo.mapcore.api.model.bg(-1.0f, 0.0f));
        evVar.e(com.google.android.libraries.navigation.internal.ace.b.RIGHT, new com.google.android.libraries.geo.mapcore.api.model.bg(1.0f, 0.0f));
        f21920a = evVar.d();
    }

    public am(com.google.android.libraries.navigation.internal.bs.bn bnVar, com.google.android.libraries.geo.mapcore.api.model.ak akVar) {
        this.f21921b = bnVar;
        this.f21922c = akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar;
        if (!zVar.equals(this.f21921b.f21035c)) {
            com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f21921b.f21035c;
        }
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = this.f21922c;
        com.google.android.libraries.navigation.internal.bs.bn bnVar = this.f21921b;
        List listP = akVar.p();
        int i7 = bnVar.f21043k;
        if (i7 <= 0 || i7 >= listP.size() - 1) {
            return 0.0f;
        }
        if (bVar == com.google.android.libraries.navigation.internal.ace.b.CENTER || (bgVar = (com.google.android.libraries.geo.mapcore.api.model.bg) f21920a.get(bVar)) == null || !com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, (com.google.android.libraries.geo.mapcore.api.model.z) listP.get(i7), this.f21923d, this.f21927h) || !com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, (com.google.android.libraries.geo.mapcore.api.model.z) listP.get(i7 - 1), this.f21924e, this.f21927h) || !com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, (com.google.android.libraries.geo.mapcore.api.model.z) listP.get(i7 + 1), this.f21925f, this.f21927h)) {
            return 0.5f;
        }
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = this.f21924e;
        com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar2, this.f21923d, bgVar2);
        com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar2, bgVar2);
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = this.f21925f;
        com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar3, this.f21923d, bgVar3);
        com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar3, bgVar3);
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = this.f21924e;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = this.f21925f;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar6 = this.f21926g;
        com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar4, bgVar5, bgVar6);
        com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar6, bgVar6);
        return (this.f21926g.c(bgVar) + 1.0f) / 2.0f;
    }
}
