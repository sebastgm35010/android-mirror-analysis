package com.google.android.libraries.navigation.internal.rt;

import android.content.Context;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.l;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rl.f f34805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final af f34809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f34810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rz.d f34811g;

    public d(c cVar) {
        com.google.android.libraries.navigation.internal.rl.f fVar = cVar.f34798a;
        this.f34805a = fVar;
        af afVar = cVar.f34799b;
        this.f34809e = afVar;
        this.f34810f = cVar.f34800c;
        this.f34806b = cVar.f34801d;
        this.f34807c = cVar.f34802e;
        com.google.android.libraries.navigation.internal.rz.d dVar = cVar.f34803f;
        this.f34811g = dVar;
        this.f34808d = cVar.f34804g;
        if (fVar == com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV) {
            ar.q(afVar);
        } else {
            if (fVar != com.google.android.libraries.navigation.internal.rl.f.FREE_NAV) {
                throw new IllegalStateException("Unrecognized mode: ".concat(String.valueOf(fVar)));
            }
            ar.q(dVar);
        }
    }

    public final be a(Context context) {
        ar.q(this.f34809e);
        af afVar = this.f34809e;
        List listD = afVar.d(context);
        al alVarA = afVar.a();
        j jVar = be.f20999b;
        if (listD.isEmpty()) {
            return be.f21000c;
        }
        int i7 = this.f34810f;
        lr lrVar = (lr) listD;
        if (i7 < lrVar.f40144c) {
            return new l(er.o(listD), i7, alVarA);
        }
        ((h) be.f20999b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(83)).t("selectedIndex %d not in loaded RouteList, which has size %d.", i7, lrVar.f40144c);
        return be.f21000c;
    }

    public final com.google.android.libraries.navigation.internal.rz.d b() {
        com.google.android.libraries.navigation.internal.rz.d dVar = this.f34811g;
        ar.q(dVar);
        return dVar;
    }
}
