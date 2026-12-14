package com.google.android.libraries.navigation.internal.oo;

import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.geo.mapcore.api.model.bk;
import com.google.android.libraries.geo.mapcore.api.model.bl;
import com.google.android.libraries.geo.mapcore.api.model.w;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.x;
import com.google.android.libraries.navigation.internal.afc.gt;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ck;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class c extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j f30120f = j.e("com.google.android.libraries.navigation.internal.oo.c");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f30121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final bl f30122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f30123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f30124j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private an f30125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ap f30126l;

    public c(com.google.android.libraries.navigation.internal.acg.an anVar, cm cmVar, an anVar2) {
        super(anVar, cmVar);
        this.f30121g = new gt();
        this.f30122h = new bl(new ap(new z(), new z()));
        this.f30123i = -1.0f;
        this.f30124j = -1;
        this.f30125k = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f30126l = new ap(new z(), new z());
        this.f30125k = anVar2;
    }

    private final long g(List list) {
        list.addAll(this.f30121g);
        return this.f30131b;
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final synchronized long a(t tVar, List list) {
        com.google.android.libraries.navigation.internal.ol.d dVar;
        int i7;
        int i8;
        boolean zJ;
        try {
            list.clear();
            Set set = this.f30121g;
            x xVarV = tVar.v();
            boolean zIsEmpty = set.isEmpty();
            com.google.android.libraries.navigation.internal.ol.d dVar2 = xVarV.f5175a;
            z zVar = new z(xVarV.f5182h, xVarV.f5183i, xVarV.f5184j);
            float f7 = dVar2.f30062k;
            ck ckVarA = this.f30134e.a(zVar, this.f30130a);
            int iA = ckVarA != null ? ckVarA.a(f7) : (int) f7;
            boolean z6 = !zIsEmpty;
            if (z6 && xVarV == this.f30133d && iA == this.f30124j) {
                return g(list);
            }
            bk bkVar = xVarV.f5195u;
            if (this.f30125k.g()) {
                float fB = w.b(tVar.m()) * ((Float) this.f30125k.c()).floatValue();
                double d7 = xVarV.f5175a.f30063l;
                float f8 = xVarV.f5191q;
                double d8 = fB + f8;
                double dAtan2 = Math.atan2(d8 - ((double) f8), d8 * Math.tan(0.017453292519943295d * d7)) * 57.29577951308232d;
                bk bkVar2 = new bk(new z[]{new z(), new z(), new z(), new z()});
                com.google.android.libraries.geo.mapcore.renderer.w.F(xVarV.f5175a, xVarV.f5182h, xVarV.f5183i, xVarV.f5185k, xVarV.f5186l, xVarV.f5187m, xVarV.f5176b, xVarV.f5177c, xVarV.f5181g, xVarV.f5192r, (float) (dAtan2 + d7), xVarV.f5199y, bkVar2, new float[8]);
                bkVar = bkVar2;
                dVar = dVar2;
            } else {
                dVar = dVar2;
            }
            if (dVar.f30063l == 0.0f && dVar.f30064m == 0.0f) {
                if (z6 && this.f30123i == dVar.f30062k) {
                    i7 = iA;
                    if (this.f30124j == i7) {
                        i8 = 0;
                        if (this.f30122h.g(bkVar.c(0)) && this.f30122h.g(bkVar.c(2))) {
                            return g(list);
                        }
                        list = list;
                    }
                    zJ = bx.j(bkVar.f3724c, i7, list, this.f30122h);
                    this.f30123i = dVar.f30062k;
                } else {
                    i7 = iA;
                }
                i8 = 0;
                zJ = bx.j(bkVar.f3724c, i7, list, this.f30122h);
                this.f30123i = dVar.f30062k;
            } else {
                list = list;
                i7 = iA;
                i8 = 0;
                zJ = bx.j(bkVar.f3724c, i7, list, null);
                int size = list.size();
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    bx bxVar = (bx) list.get(i10);
                    bxVar.i(this.f30126l);
                    if (bkVar.j(this.f30126l)) {
                        list.set(i9, bxVar);
                        i9++;
                    }
                }
                while (true) {
                    size--;
                    if (size < i9) {
                        break;
                    }
                    list.remove(size);
                }
                this.f30123i = -1.0f;
            }
            if (!zJ) {
                ((com.google.android.libraries.navigation.internal.ye.h) f30120f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(796)).x("Excessive tile coordinate count from rect %s and %s", bkVar.f3724c, dVar);
            }
            f(list, dVar.f30061j);
            int size2 = list.size();
            for (int i11 = i8; i11 < size2; i11++) {
                if (!this.f30121g.contains(list.get(i11))) {
                    this.f30131b++;
                    break;
                }
            }
            this.f30121g.clear();
            this.f30121g.addAll(list);
            this.f30133d = xVarV;
            this.f30124j = i7;
            return this.f30131b;
        } catch (Throwable th) {
            throw th;
        }
    }
}
