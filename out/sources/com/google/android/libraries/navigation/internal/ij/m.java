package com.google.android.libraries.navigation.internal.ij;

import android.content.Context;
import android.os.Build;
import com.google.android.libraries.navigation.internal.acg.ab;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.kd.am;
import com.google.android.libraries.navigation.internal.ya.aq;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.fz.h f26386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Locale f26387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f f26388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f26389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f26390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f26391f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ o f26392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.gs.b f26393h;

    public m(o oVar, com.google.android.libraries.navigation.internal.fz.h hVar, Locale locale, f fVar, String str, boolean z6) {
        this.f26392g = oVar;
        this.f26386a = hVar;
        this.f26387b = locale;
        this.f26388c = fVar;
        this.f26389d = str;
        this.f26390e = z6;
    }

    final void a() {
        this.f26391f = true;
        if (this.f26393h != null) {
            this.f26393h.a();
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.libraries.navigation.internal.gk.d, com.google.android.libraries.navigation.internal.gk.g, com.google.android.libraries.navigation.internal.ie.e] */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f26391f) {
            return;
        }
        com.google.android.libraries.navigation.internal.ye.j jVar = o.f26394a;
        if (this.f26392g.f26401f != null) {
            this.f26386a.f();
        }
        o oVar = this.f26392g;
        com.google.android.libraries.navigation.internal.fz.h hVar = this.f26386a;
        Locale locale = this.f26387b;
        l lVar = new l(this);
        com.google.android.libraries.navigation.internal.nk.e.g("ClientParametersFetcher.fetch");
        b bVar = oVar.f26400e;
        ((com.google.android.libraries.navigation.internal.hc.e) bVar.f26347a.a()).b().f25241e = hVar;
        com.google.android.libraries.navigation.internal.kb.l lVarA = ((com.google.android.libraries.navigation.internal.kb.m) ((com.google.android.libraries.navigation.internal.kc.a) bVar.f26348b.a()).a(am.f27408c)).a();
        com.google.android.libraries.navigation.internal.aef.u uVar = (com.google.android.libraries.navigation.internal.aef.u) com.google.android.libraries.navigation.internal.aef.v.f17668a.q();
        ?? r6 = bVar.f26352f;
        uVar.c(((com.google.android.libraries.navigation.internal.ie.c) r6).ab().Y());
        com.google.android.libraries.navigation.internal.adh.x xVarW = r6.W();
        if (!uVar.f15117b.G()) {
            uVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.v vVar = (com.google.android.libraries.navigation.internal.aef.v) uVar.f15117b;
        xVarW.getClass();
        vVar.f17670b |= 4;
        vVar.f17673e = xVarW;
        com.google.android.libraries.navigation.internal.gd.b.a();
        com.google.android.libraries.navigation.internal.aef.s sVar = (com.google.android.libraries.navigation.internal.aef.s) com.google.android.libraries.navigation.internal.aef.t.f17652a.q();
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        Context context = bVar.f26351e;
        com.google.android.libraries.navigation.internal.aef.t.e((com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b);
        boolean z6 = e.a(context) >= 131072;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        tVar.f17654b |= 2;
        tVar.f17656d = z6;
        boolean z7 = e.a(context) >= 196608;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        bi biVar = sVar.f15117b;
        com.google.android.libraries.navigation.internal.aef.t tVar2 = (com.google.android.libraries.navigation.internal.aef.t) biVar;
        tVar2.f17654b |= 4;
        tVar2.f17657e = z7;
        if (!biVar.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t.g((com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b);
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar3 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        tVar3.f17654b |= 16;
        tVar3.f17659g = true;
        String str = true == aq.c(null) ? "" : null;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar4 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        str.getClass();
        tVar4.f17654b |= 64;
        tVar4.f17661i = str;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aei.a aVar = bVar.f26349c;
        com.google.android.libraries.navigation.internal.aef.t tVar5 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        tVar5.f17654b |= 128;
        tVar5.f17662j = false;
        ab abVarA = ((com.google.android.libraries.navigation.internal.ik.b) aVar.a()).a(com.google.android.libraries.navigation.internal.gk.b.b(r6), locale);
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar6 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        abVarA.getClass();
        tVar6.f17660h = abVarA;
        tVar6.f17654b |= 32;
        String str2 = Build.DEVICE;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar7 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        str2.getClass();
        tVar7.f17654b |= 512;
        tVar7.f17664l = str2;
        String str3 = Build.FINGERPRINT;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar8 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        str3.getClass();
        tVar8.f17654b |= 1024;
        tVar8.f17665m = str3;
        String str4 = Build.MANUFACTURER;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar9 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        str4.getClass();
        tVar9.f17654b |= 2048;
        tVar9.f17666n = str4;
        String str5 = Build.MODEL;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.t tVar10 = (com.google.android.libraries.navigation.internal.aef.t) sVar.f15117b;
        str5.getClass();
        tVar10.f17654b |= 4096;
        tVar10.f17667o = str5;
        com.google.android.libraries.navigation.internal.aef.t tVar11 = (com.google.android.libraries.navigation.internal.aef.t) sVar.v();
        if (!uVar.f15117b.G()) {
            uVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.v vVar2 = (com.google.android.libraries.navigation.internal.aef.v) uVar.f15117b;
        tVar11.getClass();
        vVar2.f17672d = tVar11;
        vVar2.f17670b |= 1;
        this.f26393h = ((com.google.android.libraries.navigation.internal.hc.e) bVar.f26347a.a()).c().a((com.google.android.libraries.navigation.internal.aef.v) uVar.v(), new a(bVar, lVarA, lVar, locale), bVar.f26353g);
    }
}
