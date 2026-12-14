package com.google.android.libraries.navigation.internal.sc;

import android.app.Application;
import android.content.Context;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f35170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f35171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final af f35172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f35173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f35174e = com.google.android.libraries.navigation.internal.ze.ac.INSTANCE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f35175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f35176g;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f35170a = timeUnit.toMillis(3L);
        f35171b = timeUnit.toMillis(6L);
    }

    public ah(af afVar, q qVar, Application application, com.google.android.libraries.navigation.internal.gk.d dVar) {
        this.f35172c = afVar;
        this.f35175f = qVar;
        this.f35173d = application;
        this.f35176g = dVar;
    }

    public final bh a(com.google.android.libraries.navigation.internal.di.o oVar, er erVar, bd bdVar, com.google.android.libraries.navigation.internal.adh.x xVar, boolean z6, hx hxVar) {
        if (b()) {
            a aVar = new a();
            aVar.f35125e = bdVar.N;
            aVar.f35123c = oVar;
            aVar.c(z6);
            aVar.f35126f = erVar;
            aVar.b(true);
            aVar.f35124d = hxVar;
            aVar.f35122b = xVar;
            aVar.f35135o = Long.valueOf(f35170a);
            return this.f35175f.a(aVar.d());
        }
        af afVar = this.f35172c;
        com.google.android.libraries.navigation.internal.acv.al alVar = bdVar.f20980h;
        hv hvVar = bdVar.N;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cg.M(null, oVar == null ? null : oVar.p()));
        arrayList.addAll(erVar);
        com.google.android.libraries.navigation.internal.bv.a aVar2 = new com.google.android.libraries.navigation.internal.bv.a();
        aVar2.f21307d = com.google.android.libraries.navigation.internal.sw.a.a(oVar);
        aVar2.f21308e = oVar == null ? null : oVar.r();
        aVar2.f21310g = z6;
        aVar2.f21309f = afVar.c();
        com.google.android.libraries.navigation.internal.acv.c cVar = (com.google.android.libraries.navigation.internal.acv.c) com.google.android.libraries.navigation.internal.acv.h.f14831a.q();
        int i7 = com.google.android.libraries.navigation.internal.acv.e.f14795e;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        bi biVar = cVar.f15117b;
        com.google.android.libraries.navigation.internal.acv.h hVar = (com.google.android.libraries.navigation.internal.acv.h) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        hVar.f14834c = i8;
        hVar.f14833b |= 1;
        int i9 = com.google.android.libraries.navigation.internal.acv.g.f14809e;
        if (!biVar.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.acv.h hVar2 = (com.google.android.libraries.navigation.internal.acv.h) cVar.f15117b;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        hVar2.f14835d = i10;
        hVar2.f14833b |= 2;
        aVar2.f21306c = (com.google.android.libraries.navigation.internal.acv.h) cVar.v();
        com.google.android.libraries.navigation.internal.bx.b bVarA = afVar.f35162e.a(hvVar, alVar);
        bVarA.f21420a = xVar;
        aVar2.f21304a = bVarA.a();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            aVar2.b((cg) arrayList.get(i11));
        }
        id idVarD = afVar.d(aVar2.a(), null, hxVar);
        n nVarA = afVar.f35161d.a(null, null, null);
        nVarA.g(idVarD, af.e(oVar), true, false);
        return nVarA.a();
    }

    public final boolean b() {
        return this.f35176g.b().f25036a.aX;
    }
}
