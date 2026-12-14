package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yv.bi;
import com.google.android.libraries.navigation.internal.yv.bj;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cx;
import com.google.android.libraries.navigation.internal.yv.dq;
import com.google.android.libraries.navigation.internal.yv.dr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f35716a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f35717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f35718c = new ArrayList();

    public final synchronized List a() {
        if (this.f35718c.isEmpty()) {
            int i7 = er.f39868d;
            return lr.f40142a;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f35718c) {
            if (bVar.f35715d - 1 != 0) {
                bi biVar = (bi) bj.f41546a.q();
                er erVar = bVar.f35712a;
                if (!biVar.f15117b.G()) {
                    biVar.x();
                }
                bj bjVar = (bj) biVar.f15117b;
                bz bzVar = bjVar.f41549c;
                if (!bzVar.c()) {
                    bjVar.f41549c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                }
                com.google.android.libraries.navigation.internal.adh.b.n(erVar, bjVar.f41549c);
                Long l6 = bVar.f35713b;
                if (l6 != null) {
                    long jLongValue = l6.longValue();
                    if (!biVar.f15117b.G()) {
                        biVar.x();
                    }
                    bj bjVar2 = (bj) biVar.f15117b;
                    bjVar2.f41548b |= 1;
                    bjVar2.f41550d = jLongValue;
                }
                cv cvVar = (cv) cx.f41661a.q();
                if (!cvVar.f15117b.G()) {
                    cvVar.x();
                }
                cx cxVar = (cx) cvVar.f15117b;
                bj bjVar3 = (bj) biVar.v();
                bjVar3.getClass();
                cxVar.f41665d = bjVar3;
                cxVar.f41664c = 26;
                ed edVarB = com.google.android.libraries.navigation.internal.adj.d.b(bVar.f35714c);
                if (!cvVar.f15117b.G()) {
                    cvVar.x();
                }
                cx cxVar2 = (cx) cvVar.f15117b;
                edVarB.getClass();
                cxVar2.f41667f = edVarB;
                cxVar2.f41663b |= 2;
                arrayList.add(cvVar);
            } else {
                dq dqVar = (dq) dr.f41718a.q();
                er erVar2 = bVar.f35712a;
                if (!dqVar.f15117b.G()) {
                    dqVar.x();
                }
                dr drVar = (dr) dqVar.f15117b;
                bz bzVar2 = drVar.f41721c;
                if (!bzVar2.c()) {
                    drVar.f41721c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                }
                com.google.android.libraries.navigation.internal.adh.b.n(erVar2, drVar.f41721c);
                Long l7 = bVar.f35713b;
                if (l7 != null) {
                    long jLongValue2 = l7.longValue();
                    if (!dqVar.f15117b.G()) {
                        dqVar.x();
                    }
                    dr drVar2 = (dr) dqVar.f15117b;
                    drVar2.f41720b |= 1;
                    drVar2.f41722d = jLongValue2;
                }
                cv cvVar2 = (cv) cx.f41661a.q();
                if (!cvVar2.f15117b.G()) {
                    cvVar2.x();
                }
                cx cxVar3 = (cx) cvVar2.f15117b;
                dr drVar3 = (dr) dqVar.v();
                drVar3.getClass();
                cxVar3.f41665d = drVar3;
                cxVar3.f41664c = 25;
                ed edVarB2 = com.google.android.libraries.navigation.internal.adj.d.b(bVar.f35714c);
                if (!cvVar2.f15117b.G()) {
                    cvVar2.x();
                }
                cx cxVar4 = (cx) cvVar2.f15117b;
                edVarB2.getClass();
                cxVar4.f41667f = edVarB2;
                cxVar4.f41663b |= 2;
                arrayList.add(cvVar2);
            }
        }
        this.f35718c.clear();
        return er.o(arrayList);
    }

    public final synchronized void b(long j7, List list) {
        this.f35718c.add(new b(2, j7, list, this.f35717b));
    }

    public final synchronized void c(long j7, List list) {
        this.f35718c.add(new b(1, j7, list, this.f35717b));
    }

    public final synchronized void d(long j7) {
        this.f35717b = Long.valueOf(j7);
    }
}
