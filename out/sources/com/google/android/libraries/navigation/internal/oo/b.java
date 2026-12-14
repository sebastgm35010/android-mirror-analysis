package com.google.android.libraries.navigation.internal.oo;

import com.google.android.libraries.geo.mapcore.api.model.bk;
import com.google.android.libraries.geo.mapcore.api.model.l;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.x;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.afc.hc;
import com.google.android.libraries.navigation.internal.oj.j;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f30113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final z f30114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private t f30115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private bk f30116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f30117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f30118k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30119l;

    public b(an anVar, int i7, cm cmVar) {
        super(anVar, cmVar);
        this.f30113f = new hc();
        this.f30114g = new z();
        this.f30119l = true;
        this.f30118k = i7 * i7;
    }

    private final void g(List list, bx bxVar, z zVar, boolean z6) {
        ar.q(this.f30116i);
        if (!z6 || this.f30116i.j(bxVar.d())) {
            ar.q(this.f30115h);
            int i7 = bxVar.f32585a;
            int i8 = 536870912 >> i7;
            this.f30114g.J(bxVar.f32589e + i8, bxVar.f32590f + i8);
            float fK = this.f30115h.k(this.f30114g, true);
            t tVar = this.f30115h;
            float fRound = Math.round((((i8 + i8) * tVar.i()) * tVar.p()) / fK);
            if (Math.round(fRound * this.f30117j * fRound) <= this.f30118k || i7 >= 30) {
                list.add(bxVar);
                h(bxVar);
                return;
            }
            List listD = d(bxVar, zVar);
            if (listD.isEmpty()) {
                list.add(bxVar);
                h(bxVar);
            } else {
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    g(list, (bx) it.next(), zVar, true);
                }
            }
        }
    }

    private final void h(bx bxVar) {
        if (!this.f30119l || this.f30113f.contains(bxVar)) {
            return;
        }
        this.f30119l = false;
        this.f30131b++;
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final synchronized long a(t tVar, List list) {
        list.clear();
        x xVarV = tVar.v();
        if (xVarV == this.f30133d) {
            Set set = this.f30113f;
            if (!set.isEmpty()) {
                list.addAll(set);
                return this.f30131b;
            }
        }
        this.f30119l = true;
        bk bkVarT = tVar.t();
        this.f30116i = bkVarT;
        l lVar = bkVarT.f3723b;
        int iA = e(tVar.r()).a(j.g(tVar.l(), lVar.e().h(lVar.f()), tVar.q()));
        this.f30115h = tVar;
        this.f30117j = (float) Math.cos(((double) tVar.u().f30063l) * 0.017453292519943295d);
        ArrayList arrayList = new ArrayList();
        bx.j(this.f30116i.f3724c, iA, arrayList, null);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            g(list, (bx) arrayList.get(i7), tVar.r(), false);
        }
        this.f30113f.clear();
        this.f30113f.addAll(list);
        f(list, tVar.u().f30061j);
        this.f30133d = xVarV;
        return this.f30131b;
    }
}
