package com.google.android.libraries.navigation.internal.th;

import android.graphics.Rect;
import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.aef.cy;
import com.google.android.libraries.navigation.internal.aef.dd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.yv.aq;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.android.libraries.navigation.internal.ti.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.ol.g f36591a = new com.google.android.libraries.navigation.internal.ol.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f36592c = (float) (1.0d / Math.log(2.0d));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ti.i f36593b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f36594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rl.f f36595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ol.h f36596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f36597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f36598h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f36599i;

    public p(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ti.i iVar, com.google.android.libraries.navigation.internal.rl.f fVar, com.google.android.libraries.navigation.internal.ol.h hVar) {
        this.f36594d = dVar;
        this.f36593b = iVar;
        this.f36595e = fVar;
        this.f36596f = hVar;
        int i7 = dd.f16639c;
        this.f36599i = i7;
        this.f36597g = g(i7);
    }

    private static float d(ap apVar, Rect rect, float f7, boolean z6) {
        if (apVar.e() == 0 || apVar.d() == 0) {
            return 21.0f;
        }
        float f8 = f7 * 256.0f;
        return 30.0f - (((float) Math.log(Math.max((apVar.e() * f8) / rect.width(), (apVar.d() * f8) / rect.height()) / 0.8f)) * f36592c);
    }

    private static com.google.android.libraries.navigation.internal.ol.d e(ap apVar, com.google.android.libraries.navigation.internal.ol.e eVar, float f7, float f8, float f9) {
        float fMin = Math.min(f8, f7);
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        z zVar = new z();
        apVar.q(zVar);
        aVar.e(zVar);
        aVar.f30041c = fMin;
        aVar.f30043e = 0.0f;
        aVar.f30044f = eVar;
        return aVar.a();
    }

    private static com.google.android.libraries.navigation.internal.ol.e f(Rect rect, int i7, int i8, com.google.android.libraries.navigation.internal.ol.h hVar, boolean z6) {
        float fExactCenterY;
        if (hVar != com.google.android.libraries.navigation.internal.ol.h.LOCATION_AND_BEARING || z6) {
            fExactCenterY = rect.exactCenterY();
        } else {
            int i9 = rect.bottom;
            fExactCenterY = i9 - ((i9 - rect.top) * 0.2f);
        }
        return com.google.android.libraries.navigation.internal.ol.e.c(rect.exactCenterX(), fExactCenterY, i7, i8);
    }

    private final float g(int i7) {
        com.google.android.libraries.navigation.internal.ti.b bVar = (com.google.android.libraries.navigation.internal.ti.b) this.f36593b;
        boolean z6 = bVar.f36606c;
        boolean z7 = bVar.f36605b;
        cy cyVar = this.f36594d.b().Q(bVar.f36604a, z7, z6, i7).f16619d;
        if (cyVar == null) {
            cyVar = cy.f16620a;
        }
        return cyVar.f16624d;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.l
    public final com.google.android.libraries.navigation.internal.ol.d a(bn bnVar, Rect rect, int i7, int i8) {
        z zVar = bnVar.f21035c;
        r rVar = new r(zVar.b(), zVar.d());
        float f7 = this.f36596f == com.google.android.libraries.navigation.internal.ol.h.LOCATION_ONLY ? 0.0f : bnVar.f21047o;
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        aVar.d(rVar);
        aVar.f30043e = f7;
        aVar.f30041c = g(dd.f16641e);
        aVar.f30042d = 0.0f;
        aVar.f30044f = f(rect, i7, i8, this.f36596f, ((com.google.android.libraries.navigation.internal.ti.b) this.f36593b).f36606c);
        return aVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ti.l
    public final com.google.android.libraries.navigation.internal.ti.n b(com.google.android.libraries.navigation.internal.di.o oVar, bn bnVar, com.google.android.libraries.navigation.internal.rg.b bVar, Rect rect, Float f7, int i7, int i8, float f8) {
        float fG;
        int i9 = dd.f16637a;
        if (f7 != null) {
            fG = f7.floatValue();
        } else if (bnVar != null) {
            float fLog = ((float) Math.log(((oVar.q().h(bnVar.f21035c) * 256.0f) * f8) / (Math.min(i7, i8) * 0.5f))) * f36592c;
            int i10 = dd.f16640d;
            float f9 = 30.0f - fLog;
            if (f9 >= g(i10)) {
                this.f36599i = i10;
                fG = g(i10);
            } else {
                int i11 = dd.f16639c;
                if (f9 >= g(i11)) {
                    this.f36599i = i11;
                    fG = g(i11);
                } else {
                    int i12 = dd.f16638b;
                    this.f36599i = i12;
                    fG = g(i12);
                }
            }
            i9 = this.f36599i;
        } else if (this.f36595e == com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV) {
            fG = this.f36597g;
        } else {
            i9 = dd.f16639c;
            fG = g(i9);
        }
        this.f36597g = fG;
        com.google.android.libraries.navigation.internal.ti.m mVarE = com.google.android.libraries.navigation.internal.ti.n.e();
        mVarE.b(j.c(com.google.android.libraries.navigation.internal.ti.g.FOLLOWING));
        mVarE.c(i9);
        mVarE.d(aq.f41463a);
        com.google.android.libraries.navigation.internal.ol.f fVar = new com.google.android.libraries.navigation.internal.ol.f();
        fVar.f30071a = f36591a;
        com.google.android.libraries.navigation.internal.ol.h hVar = this.f36596f;
        fVar.f30076f = hVar;
        fVar.f30072b = fG;
        fVar.f30075e = f(rect, i7, i8, hVar, ((com.google.android.libraries.navigation.internal.ti.b) this.f36593b).f36606c);
        ((com.google.android.libraries.navigation.internal.ti.c) mVarE).f36607a = fVar.a();
        return mVarE.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ti.l
    public final com.google.android.libraries.navigation.internal.ol.d c(com.google.android.libraries.navigation.internal.di.o oVar, List list, Rect rect, int i7, int i8, float f7) {
        z[] zVarArr;
        if (oVar == null) {
            int size = list.size();
            zVarArr = new z[size + size];
        } else {
            int size2 = list.size();
            int i9 = size2 + size2;
            z[] zVarArr2 = new z[i9 + 1];
            zVarArr2[i9] = oVar.q();
            zVarArr = zVarArr2;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            ap apVarD = ((au) list.get(i10)).d();
            int i11 = i10 + i10;
            zVarArr[i11] = apVarD.f3650a;
            zVarArr[i11 + 1] = apVarD.f3651b;
        }
        ap apVarI = ap.i(zVarArr);
        if (!list.isEmpty()) {
            ((au) list.get(0)).b(((au) list.get(0)).a() - 1);
            this.f36598h = 0.0f;
        }
        return e(apVarI, f(rect, i7, i8, this.f36596f, ((com.google.android.libraries.navigation.internal.ti.b) this.f36593b).f36606c), d(apVarI, rect, f7, false), g(dd.f16642f), 0.0f);
    }
}
