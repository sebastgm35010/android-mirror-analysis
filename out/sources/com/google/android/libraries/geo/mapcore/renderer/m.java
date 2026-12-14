package com.google.android.libraries.geo.mapcore.renderer;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements ak {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final fc f5104r = new fc(0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f5113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5115k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f5117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f5118n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    br f5105a = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5116l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f5119o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f5120p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.afa.de f5121q = new com.google.android.libraries.navigation.internal.afa.de();

    public m(int i7, int i8, int i9, float f7, ArrayList arrayList, ArrayList arrayList2, r rVar, boolean z6, boolean z7, dn dnVar) {
        int i10;
        this.f5106b = i7;
        this.f5107c = i8;
        this.f5108d = i9;
        this.f5112h = f7;
        int i11 = 1073741824 >> i9;
        this.f5109e = i11;
        this.f5110f = (i7 * i11) - 536870912;
        this.f5111g = -((i11 * (i8 + 1)) - 536870912);
        this.f5113i = rVar;
        this.f5114j = z6;
        this.f5115k = z7;
        this.f5117m = arrayList;
        this.f5118n = arrayList2;
        int size = arrayList.size();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i10 = true != z7 ? 3 : 4;
            if (i12 >= size) {
                break;
            }
            i13 += ((com.google.android.libraries.navigation.internal.afa.de) arrayList.get(i12)).f19180b / i10;
            i12++;
        }
        int size2 = arrayList2.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size2; i15++) {
            i14 += ((com.google.android.libraries.navigation.internal.afd.o) arrayList2.get(i15)).f20154b;
        }
        dnVar.f4900c++;
        dnVar.f4898a += (i13 * i10 * 4) + i14 + i14;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void B(boolean z6) {
        this.f5116l = z6;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final af D() {
        return af.f4511a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final fc E() {
        return f5104r;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void F(ak akVar, ak akVar2, w wVar) {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void b(long j7) {
        r rVar = this.f5113i;
        if (!rVar.f5162j) {
            rVar.f5164l = 1.0f;
            return;
        }
        float f7 = (j7 - rVar.f5163k) / 500.0f;
        rVar.f5164l = f7;
        if (f7 > 1.0f) {
            rVar.f5164l = 1.0f;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final ev c(int i7) {
        throw null;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void d(boolean z6) {
        if (o()) {
            br brVar = this.f5105a;
            com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
            if (!z6) {
                ArrayList arrayList = this.f5119o;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    brVar.l((bs) arrayList.get(i7));
                }
                ArrayList arrayList2 = this.f5120p;
                int size2 = arrayList2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    brVar.l((bs) arrayList2.get(i8));
                }
            }
            this.f5119o.clear();
            this.f5120p.clear();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final dl g() {
        return null;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final int h() {
        return this.f5108d;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final ag i() {
        return cb.BUILDING;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean n() {
        return true;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean o() {
        return this.f5105a != null;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean p() {
        return true;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final dv x() {
        return dv.BUILDING_PASS;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void y() {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void z(br brVar) {
        if (o()) {
            return;
        }
        ArrayList arrayList = this.f5117m;
        ArrayList arrayList2 = this.f5118n;
        if (arrayList == null || arrayList2 == null) {
            return;
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            com.google.android.libraries.navigation.internal.afa.de deVar = (com.google.android.libraries.navigation.internal.afa.de) arrayList.get(i7);
            com.google.android.libraries.navigation.internal.afd.o oVar = (com.google.android.libraries.navigation.internal.afd.o) arrayList2.get(i7);
            if (!deVar.isEmpty()) {
                this.f5105a = brVar;
                bs bsVarF = brVar.f(MapExtensionsKt.BUILDING_LAYER);
                this.f5105a.k(bsVarF);
                this.f5105a.M(34962, deVar.f19179a, deVar.f19180b);
                bs bsVarD = this.f5105a.d(MapExtensionsKt.BUILDING_LAYER);
                this.f5105a.i(bsVarD);
                this.f5105a.N(oVar.f20153a, oVar.f20154b, 35044);
                this.f5119o.add(bsVarF);
                this.f5120p.add(bsVarD);
                this.f5121q.c(oVar.f20154b);
            }
        }
        this.f5117m = null;
        this.f5118n = null;
    }
}
