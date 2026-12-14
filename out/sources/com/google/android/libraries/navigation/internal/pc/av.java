package com.google.android.libraries.navigation.internal.pc;

import android.app.ActivityManager;
import android.content.Context;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.aef.ce;
import com.google.android.libraries.navigation.internal.ig.az;
import com.google.android.libraries.navigation.internal.qd.bt;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Map;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class av implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31115m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31116n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31118p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31120r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31121s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31122t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31123u;

    public av(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aff.a aVar10, com.google.android.libraries.navigation.internal.aff.a aVar11, com.google.android.libraries.navigation.internal.aff.a aVar12, com.google.android.libraries.navigation.internal.aff.a aVar13, com.google.android.libraries.navigation.internal.aff.a aVar14, com.google.android.libraries.navigation.internal.aff.a aVar15, com.google.android.libraries.navigation.internal.aff.a aVar16, com.google.android.libraries.navigation.internal.aff.a aVar17, com.google.android.libraries.navigation.internal.aff.a aVar18, com.google.android.libraries.navigation.internal.aff.a aVar19, com.google.android.libraries.navigation.internal.aff.a aVar20, com.google.android.libraries.navigation.internal.aff.a aVar21) {
        this.f31103a = aVar;
        this.f31104b = aVar2;
        this.f31105c = aVar3;
        this.f31106d = aVar4;
        this.f31107e = aVar5;
        this.f31108f = aVar6;
        this.f31109g = aVar7;
        this.f31110h = aVar8;
        this.f31111i = aVar9;
        this.f31112j = aVar10;
        this.f31113k = aVar11;
        this.f31114l = aVar12;
        this.f31115m = aVar13;
        this.f31116n = aVar14;
        this.f31117o = aVar15;
        this.f31118p = aVar16;
        this.f31119q = aVar17;
        this.f31120r = aVar18;
        this.f31121s = aVar19;
        this.f31122t = aVar20;
        this.f31123u = aVar21;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        final Context context = (Context) this.f31103a.a();
        ba baVar = (ba) this.f31104b.a();
        com.google.android.libraries.navigation.internal.qe.a aVar = (com.google.android.libraries.navigation.internal.qe.a) this.f31105c.a();
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) this.f31106d.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f31107e);
        com.google.android.libraries.navigation.internal.gb.f fVar = (com.google.android.libraries.navigation.internal.gb.f) this.f31108f.a();
        com.google.android.libraries.navigation.internal.kc.b bVar = (com.google.android.libraries.navigation.internal.kc.b) this.f31109g.a();
        Runnable runnable = (Runnable) this.f31111i.a();
        com.google.android.libraries.navigation.internal.ou.c cVar = (com.google.android.libraries.navigation.internal.ou.c) this.f31112j.a();
        com.google.android.libraries.navigation.internal.mb.b bVar2 = (com.google.android.libraries.navigation.internal.mb.b) this.f31113k.a();
        bl blVarA = ((com.google.android.libraries.navigation.internal.ip.ac) this.f31114l).a();
        bl blVarA2 = ((com.google.android.libraries.navigation.internal.mz.b) this.f31115m).a();
        br brVar = (br) this.f31116n.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f31117o);
        com.google.android.libraries.navigation.internal.aei.a aVarC3 = com.google.android.libraries.navigation.internal.ael.e.c(this.f31118p);
        bt btVar = (bt) this.f31119q.a();
        com.google.android.libraries.navigation.internal.abd.m mVarA = ((com.google.android.libraries.navigation.internal.ig.n) this.f31120r).a();
        com.google.android.libraries.navigation.internal.abd.k kVarA = ((com.google.android.libraries.navigation.internal.ig.k) this.f31121s).a();
        ce ceVarA = ((com.google.android.libraries.navigation.internal.ig.ap) this.f31122t).a();
        com.google.android.libraries.navigation.internal.gk.q qVarA = ((az) this.f31123u).a();
        return new com.google.android.libraries.navigation.internal.qd.ce(context.getResources(), baVar, aVar, (Map) anVar.e(lw.f40155b), aVarC, fVar, bVar, this.f31110h, runnable, cVar, bVar2, blVarA, blVarA2, brVar, bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pc.ai
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
                com.google.android.libraries.navigation.internal.ya.ar.q(activityManager);
                return Integer.valueOf(activityManager.getMemoryClass());
            }
        }), aVarC2, aVarC3, btVar, mVarA, kVarA, ceVarA, qVarA);
    }
}
