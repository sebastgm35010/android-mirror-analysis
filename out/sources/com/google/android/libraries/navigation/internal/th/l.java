package com.google.android.libraries.navigation.internal.th;

import android.graphics.Rect;
import com.google.android.libraries.geo.mapcore.api.model.aa;
import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.aef.cy;
import com.google.android.libraries.navigation.internal.oj.ac;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f36569a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ti.i f36572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.m f36573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f36574f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bg f36570b = new bg(0.0f, 0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f36575g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f36576h = -1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ac f36571c = new ac(new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f), ak.l(ht.d(new z(0, 0))));

    public l(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ti.i iVar, com.google.android.libraries.navigation.internal.oj.m mVar, float f7) {
        this.f36569a = dVar;
        this.f36572d = iVar;
        this.f36573e = mVar;
        this.f36574f = f7;
    }

    private final cy c(int i7) {
        com.google.android.libraries.navigation.internal.ti.b bVar = (com.google.android.libraries.navigation.internal.ti.b) this.f36572d;
        boolean z6 = bVar.f36606c;
        cy cyVar = this.f36569a.b().Q(bVar.f36604a, bVar.f36605b, z6, i7).f16619d;
        return cyVar == null ? cy.f16620a : cyVar;
    }

    public final float a(int i7) {
        return c(i7).f16624d;
    }

    final com.google.android.libraries.navigation.internal.qo.c b(z zVar, z zVar2, List list, Rect rect, int i7, int i8, int i9, int i10, int i11, float f7, float f8) {
        z zVar3;
        z zVar4;
        if (zVar != null) {
            zVar3 = zVar;
        } else {
            if (list.isEmpty()) {
                return null;
            }
            zVar3 = new z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zVar3.Q(((au) it.next()).b(0));
            }
            zVar3.T(1.0f / list.size());
        }
        if (zVar2 != null) {
            zVar4 = zVar2;
        } else {
            if (list == null || list.isEmpty()) {
                return null;
            }
            zVar4 = new z();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                au auVar = (au) it2.next();
                zVar4.Q(auVar.b(auVar.a() - 1));
            }
            zVar4.T(1.0f / list.size());
        }
        int iMax = Math.max(i10, ((int) (25.0f * f8)) + (i9 - rect.bottom));
        float fExactCenterX = rect.exactCenterX();
        com.google.android.libraries.navigation.internal.ol.e eVar = new com.google.android.libraries.navigation.internal.ol.e(((fExactCenterX + fExactCenterX) / i8) - 1.0f, 1.0f - ((iMax + iMax) / i9));
        float fA = a(i7);
        float fA2 = this.f36573e.a(fA);
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        aVar.e(zVar3);
        aVar.f30041c = fA;
        aVar.f30042d = Math.min(fA2, c(i7).f16623c);
        aVar.f30043e = aa.c(zVar3, zVar4);
        aVar.f30044f = eVar;
        com.google.android.libraries.navigation.internal.ol.d dVarA = aVar.a();
        if (!Float.isNaN(Float.NaN)) {
            com.google.android.libraries.navigation.internal.ol.a aVar2 = new com.google.android.libraries.navigation.internal.ol.a(dVarA);
            aVar2.f30043e = Float.NaN;
            dVarA = aVar2.a();
        }
        float fA3 = a(i7);
        com.google.android.libraries.navigation.internal.qo.c cVar = new com.google.android.libraries.navigation.internal.qo.c(com.google.android.libraries.navigation.internal.ol.d.b(dVarA), i8, i9, f8);
        if (!list.isEmpty()) {
            z zVar5 = new z();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                au auVar2 = (au) it3.next();
                int iMax2 = Math.max(auVar2.a() / 10, 1);
                for (int i12 = 0; i12 < auVar2.a(); i12 += iMax2) {
                    auVar2.e(i12, zVar5);
                    cVar = com.google.android.libraries.navigation.internal.oj.j.t(cVar, this.f36573e, zVar5, rect, i11, fA3, this.f36576h, this.f36574f);
                }
            }
        }
        com.google.android.libraries.navigation.internal.qo.c cVarT = com.google.android.libraries.navigation.internal.oj.j.t(cVar, this.f36573e, zVar4, rect, i11, fA3, this.f36576h, this.f36574f);
        this.f36576h = ((com.google.android.libraries.navigation.internal.nz.b) cVarT.g()).f29705e;
        return cVarT;
    }
}
