package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends y implements com.google.android.libraries.navigation.internal.nu.j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.qt.d f30940m = new com.google.android.libraries.navigation.internal.qt.d((byte[]) null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.i f30941n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30942o;

    public z(com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.geo.mapcore.api.model.k kVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.navigation.internal.ps.by byVar, com.google.android.libraries.navigation.internal.nu.an anVar, he heVar, x xVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.oj.t tVar, gn gnVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.nu.a aVar, boolean z6) {
        super(aoVar, kVar, hVar, byVar, anVar, heVar, xVar, axVar, tVar, gnVar, sVar, aVar);
        com.google.android.libraries.navigation.internal.nu.i iVar = new com.google.android.libraries.navigation.internal.nu.i();
        this.f30941n = iVar;
        this.f30942o = true;
        iVar.b(this.f30923i);
        iVar.c(0.0f, this.f30923i);
        iVar.d(1.0f, com.google.android.libraries.navigation.internal.nu.h.PIXEL);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.y
    public final synchronized void B() {
        com.google.android.libraries.geo.mapcore.api.model.z zVarC;
        az azVar;
        try {
            com.google.android.libraries.geo.mapcore.renderer.dx dxVar = com.google.android.libraries.geo.mapcore.renderer.dx.INVALID;
            if (this.f30383a) {
                super.B();
                if (this.f30942o) {
                    this.f30942o = false;
                    com.google.android.libraries.navigation.internal.nu.i iVar = this.f30941n;
                    com.google.android.libraries.geo.mapcore.api.model.z zVarV = com.google.android.libraries.geo.mapcore.api.model.z.v(iVar.f29515a);
                    float f7 = -iVar.f29518d;
                    com.google.android.libraries.geo.mapcore.api.model.z zVarV2 = com.google.android.libraries.geo.mapcore.api.model.z.v(iVar.f29519e);
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar = iVar.f29516b;
                    float f8 = bgVar.f3713b;
                    float f9 = bgVar.f3714c;
                    com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f30923i;
                    com.google.android.libraries.navigation.internal.nu.h hVar = iVar.f29517c;
                    if (f7 != 0.0f) {
                        zVarC = zVarV.C(zVarV2);
                        zVarC.S(Math.toRadians(f7));
                        zVarC.Q(zVarV2);
                    } else {
                        zVarC = zVarV;
                    }
                    this.f30921g.k(zVarC);
                    Iterator it = f().iterator();
                    while (it.hasNext()) {
                        ((com.google.android.libraries.navigation.internal.pz.j) it.next()).k(zVarC);
                    }
                    this.f30921g.j(f7);
                    Iterator it2 = f().iterator();
                    while (it2.hasNext()) {
                        ((com.google.android.libraries.navigation.internal.pz.j) it2.next()).j(f7);
                    }
                    if (hVar == com.google.android.libraries.navigation.internal.nu.h.PIXEL) {
                        this.f30921g.m(f8, f9);
                        Iterator it3 = f().iterator();
                        while (it3.hasNext()) {
                            ((com.google.android.libraries.navigation.internal.pz.j) it3.next()).m(f8, f9);
                        }
                        az azVar2 = this.f30922h;
                        if (azVar2 != null) {
                            float f10 = (1.0f / f8) * azVar2.f30363g;
                            ax axVar = azVar2.f30372p;
                            axVar.f30355a = true;
                            axVar.f30356b = f10;
                            azVar2.d();
                        }
                    } else {
                        if (hVar != com.google.android.libraries.navigation.internal.nu.h.WORLD) {
                            throw new UnsupportedOperationException("This scale type is not supported yet.");
                        }
                        this.f30921g.l(f8);
                        Iterator it4 = f().iterator();
                        while (it4.hasNext()) {
                            ((com.google.android.libraries.navigation.internal.pz.j) it4.next()).l(f8);
                        }
                        if (f8 != 0.0f && (azVar = this.f30922h) != null) {
                            azVar.f30373q = 1.0f / f8;
                            ax axVar2 = azVar.f30372p;
                            axVar2.f30355a = false;
                            axVar2.f30356b = 1.0f;
                            azVar.d();
                        }
                    }
                    com.google.android.libraries.navigation.internal.qt.c cVar = new com.google.android.libraries.navigation.internal.qt.c();
                    cVar.g(zVar.f3783a - zVarV.f3783a, zVar.f3784b - zVarV.f3784b, 0.0f);
                    cVar.g(zVarV2.f3783a, zVarV2.f3784b, 0.0f);
                    cVar.b(f30940m, -f7);
                    cVar.g(-zVarV2.f3783a, -zVarV2.f3784b, 0.0f);
                    com.google.android.libraries.navigation.internal.pz.o oVar = ((y) this).f30920f;
                    if (oVar != null) {
                        if (hVar == com.google.android.libraries.navigation.internal.nu.h.WORLD) {
                            oVar.c(cVar, f8);
                        } else {
                            oVar.b(cVar, f8, f9);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.j
    public final com.google.android.libraries.navigation.internal.nu.i c() {
        com.google.android.libraries.navigation.internal.nu.i iVar = new com.google.android.libraries.navigation.internal.nu.i();
        synchronized (this) {
            iVar.a(this.f30941n);
        }
        return iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.j
    public final void d(com.google.android.libraries.navigation.internal.nu.i iVar) {
        synchronized (this) {
            try {
                boolean z6 = !this.f30941n.f29515a.equals(iVar.f29515a);
                boolean z7 = (this.f30941n.f29516b.equals(iVar.f29516b) && this.f30941n.f29517c == iVar.f29517c) ? false : true;
                com.google.android.libraries.navigation.internal.nu.i iVar2 = this.f30941n;
                boolean z8 = (iVar2.f29518d == iVar.f29518d && iVar2.f29519e.equals(iVar.f29519e)) ? false : true;
                this.f30941n.a(iVar);
                if (z6 || z8 || z7) {
                    this.f30942o = true;
                    this.f30926l.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ow.y
    protected final az e(y yVar, x xVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.geo.mapcore.api.model.k kVar, com.google.android.libraries.navigation.internal.ps.g gVar, com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.navigation.internal.nu.an anVar) {
        com.google.android.libraries.navigation.internal.ace.gi giVar = aoVar.f11487c;
        if (giVar == null) {
            giVar = com.google.android.libraries.navigation.internal.ace.gi.f12135a;
        }
        List listC = y.C(giVar, kVar);
        int i7 = gVar.f32676c;
        int i8 = aoVar.f11496l;
        int iA = com.google.android.libraries.navigation.internal.ace.cz.a(aoVar.f11490f);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.ace.cz.f11752a;
        }
        com.google.android.libraries.navigation.internal.ace.ff ffVar = (com.google.android.libraries.navigation.internal.ace.ff) com.google.android.libraries.navigation.internal.ace.fg.f12033a.q();
        nk it = ((com.google.android.libraries.navigation.internal.yc.er) listC).iterator();
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.google.android.libraries.navigation.internal.adh.x xVar2 = (com.google.android.libraries.navigation.internal.adh.x) it.next();
            int iB = kVar.b(xVar2);
            nk nkVar = it;
            y.D(ffVar, iB, xVar2, anVar, i7, i8, iA);
            int i9 = iB + iB;
            float[] fArr = new float[i9];
            kVar.i(xVar2, 0, fArr);
            for (int i10 = 0; i10 < i9 - 1; i10 += 2) {
                fMin = Math.min(fArr[i10], fMin);
                fMin2 = Math.min(fArr[i10 + 1], fMin2);
            }
            it = nkVar;
        }
        com.google.android.libraries.navigation.internal.nu.r rVarA = xVar.a(yVar, hVar, kVar, (com.google.android.libraries.navigation.internal.ace.fg) ffVar.v());
        if (rVarA == dp.f30616a) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        az azVar = (az) rVarA;
        azVar.b(arrayList);
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            com.google.android.libraries.navigation.internal.pz.j jVar = (com.google.android.libraries.navigation.internal.pz.j) arrayList.get(i11);
            if (jVar.f4535s) {
                com.google.android.libraries.geo.mapcore.renderer.dx dxVar = com.google.android.libraries.geo.mapcore.renderer.dx.INVALID;
            }
            float[] fArr2 = jVar.f33130f;
            fArr2[0] = fMin;
            fArr2[1] = fMin2;
            fArr2[2] = 0.0f;
            jVar.f4532p = true;
        }
        return azVar;
    }
}
