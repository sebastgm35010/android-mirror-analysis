package com.google.android.libraries.navigation.internal.bt;

import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.geo.mapcore.api.model.bl;
import com.google.android.libraries.geo.mapcore.api.model.h;
import com.google.android.libraries.geo.mapcore.api.model.t;
import com.google.android.libraries.navigation.internal.afa.de;
import com.google.android.libraries.navigation.internal.afa.er;
import com.google.android.libraries.navigation.internal.bs.av;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bg;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c implements av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f21221a = j.e("com.google.android.libraries.navigation.internal.bt.c");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bg f21222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ak f21223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f21224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final er f21225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f21226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yc.er f21227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ak[][] f21228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t[][] f21229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yc.er f21230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f21231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final bd f21232l;

    public c(b bVar) {
        ak akVarL = ak.l(bVar.f21217f);
        this.f21223c = akVarL;
        this.f21224d = h(akVarL, bVar.f21215d, bVar.f21216e);
        er erVar = bVar.f21218g;
        int i7 = ((de) erVar).f19180b;
        if (i7 > 2) {
            this.f21225e = erVar.subList(1, i7);
        } else {
            de deVar = new de(1);
            this.f21225e = deVar;
            deVar.c(akVarL.e() - 1);
        }
        ArrayList arrayList = new ArrayList(this.f21225e.size());
        this.f21226f = arrayList;
        arrayList.addAll(Collections.nCopies(this.f21225e.size(), null));
        com.google.android.libraries.navigation.internal.yc.er erVar2 = bVar.f21219h;
        this.f21227g = erVar2;
        this.f21228h = new ak[erVar2.size()][];
        this.f21229i = new t[erVar2.size()][];
        for (int i8 = 0; i8 < this.f21227g.size(); i8++) {
            int size = ((er) this.f21227g.get(i8)).size();
            this.f21228h[i8] = new ak[size];
            this.f21229i[i8] = new t[size];
        }
        this.f21230j = com.google.android.libraries.navigation.internal.yc.er.o(bVar.f21220i);
        this.f21231k = bVar.f21214c;
        this.f21232l = bVar.f21212a;
        this.f21222b = bVar.f21213b;
    }

    private static t h(ak akVar, Integer num, Integer num2) {
        ap apVarM = ap.m(akVar);
        if (apVarM == null) {
            return null;
        }
        if (num == null || num2 == null) {
            return h.b(new bl(apVarM));
        }
        if (apVarM.f3650a.l(apVarM.f3651b) < num.intValue()) {
            apVarM = apVarM.f((int) (((double) num2.intValue()) * apVarM.f3650a.e()));
        }
        return h.b(new bl(apVarM));
    }

    private static t i(ak akVar) {
        return h(akVar, null, null);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.av
    public final bd a() {
        return this.f21232l;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.av
    public final bg b() {
        return this.f21222b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.av
    public final com.google.android.libraries.navigation.internal.yc.er c() {
        return this.f21230j;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.av
    public final boolean d() {
        return this.f21231k;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.av
    public final void e() {
    }

    @Override // com.google.android.libraries.navigation.internal.bs.av
    public final t f() {
        ao aoVar;
        int size = this.f21225e.size();
        if (size <= 0) {
            aoVar = null;
        } else if (size == 1) {
            aoVar = new ao(this.f21223c, this.f21224d);
        } else {
            ao aoVar2 = (ao) this.f21226f.get(0);
            if (aoVar2 == null) {
                ak akVarC = new au(this.f21223c, 0, this.f21225e.B(0).intValue() + 1).c();
                ao aoVar3 = new ao(akVarC, i(akVarC));
                this.f21226f.set(0, aoVar3);
                aoVar = aoVar3;
            } else {
                aoVar = aoVar2;
            }
        }
        if (aoVar == null) {
            return null;
        }
        return (t) aoVar.f39445b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.av
    public final t g() {
        t[] tVarArr;
        ak[] akVarArr;
        ak akVarC;
        t[][] tVarArr2 = this.f21229i;
        if (tVarArr2.length <= 0 || (tVarArr = tVarArr2[0]) == null || tVarArr.length <= 0) {
            return null;
        }
        t tVar = tVarArr[0];
        if (tVar != null) {
            return tVar;
        }
        ak[][] akVarArr2 = this.f21228h;
        if (akVarArr2.length > 0 && (akVarArr = akVarArr2[0]) != null && akVarArr.length > 0) {
            akVarC = akVarArr[0];
            if (akVarC == null) {
                akVarC = new au(this.f21223c, 0, ((er) this.f21227g.get(0)).B(0).intValue() + 1).c();
                akVarArr[0] = akVarC;
            }
        } else {
            akVarC = null;
        }
        if (akVarC == null) {
            return null;
        }
        t tVarI = i(akVarC);
        tVarArr[0] = tVarI;
        return tVarI;
    }
}
