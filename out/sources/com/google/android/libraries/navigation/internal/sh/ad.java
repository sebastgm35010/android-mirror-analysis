package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.go;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f35422a = TimeUnit.SECONDS.toMillis(60);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ac f35423b = new ac();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f35424c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35425d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.z f35426e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.o f35427f = null;

    public static boolean c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i7 = 1; i7 < list.size(); i7++) {
            if (((cg) list.get(i7)).n() == null || ((cg) list2.get(i7)).n() == null || !com.google.android.libraries.geo.mapcore.api.model.z.z(((cg) list.get(i7)).n()).equals(com.google.android.libraries.geo.mapcore.api.model.z.z(((cg) list2.get(i7)).n()))) {
                return false;
            }
        }
        return true;
    }

    public final int a(ab abVar) {
        double dE = this.f35427f.e(abVar.f35411d);
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f35426e;
        ar.q(zVar);
        double dH = ((double) zVar.h(abVar.f35411d)) / abVar.f35411d.e();
        return (int) Math.round(((dH - dE) / dH) * 100.0d);
    }

    public final ab b() {
        if (this.f35424c.size() == 1) {
            return (ab) this.f35424c.get(0);
        }
        al alVar = ((ab) this.f35424c.get(0)).f35409b;
        Iterator it = this.f35424c.iterator();
        while (it.hasNext()) {
            if (((ab) it.next()).f35409b != alVar) {
                alVar = al.MIXED;
                break;
            }
        }
        ab abVar = new ab(0L, alVar, ((ab) go.d(this.f35424c)).f35410c, ((ab) go.d(this.f35424c)).f35411d);
        abVar.f35413f = true;
        Iterator it2 = this.f35424c.iterator();
        while (it2.hasNext()) {
            abVar.f35413f = abVar.f35413f && ((ab) it2.next()).f35413f;
        }
        for (ab abVar2 : this.f35424c) {
            abVar.f35414g += abVar2.f35414g;
            abVar.f35416i += abVar2.f35416i;
            if (abVar.f35413f) {
                abVar.f35415h += abVar2.f35415h;
            }
        }
        return abVar;
    }

    public final String toString() {
        if (this.f35424c.isEmpty()) {
            return "RouteStats{}";
        }
        ab abVarB = b();
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        abVarB.a(akVarB);
        for (int i7 = 0; i7 < this.f35425d.size(); i7++) {
            akVarB.g(Integer.toString(i7), (com.google.android.libraries.navigation.internal.yu.cg) this.f35425d.get(i7));
        }
        if (this.f35426e != null && this.f35427f != null) {
            akVarB.c("PROGRESS_PERCENTAGE", a(abVarB));
        }
        akVarB.g("ROUTE_SOURCES", this.f35423b.toString());
        return akVarB.toString();
    }
}
