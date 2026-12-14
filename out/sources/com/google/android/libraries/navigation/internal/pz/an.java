package com.google.android.libraries.navigation.internal.pz;

import com.google.android.libraries.geo.mapcore.renderer.bz;
import com.google.android.libraries.geo.mapcore.renderer.dx;
import com.google.android.libraries.geo.mapcore.renderer.eg;
import com.google.android.libraries.geo.mapcore.renderer.fc;
import com.google.android.libraries.navigation.internal.ps.bl;
import com.google.android.libraries.navigation.internal.ps.bx;

/* JADX INFO: loaded from: classes4.dex */
public class an extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final fc f33067a = new fc(0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aq f33068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qt.c f33069c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final fc f33070e;

    public an(com.google.android.libraries.geo.mapcore.renderer.ag agVar, bx bxVar, aq aqVar, com.google.android.libraries.geo.mapcore.renderer.af afVar, boolean z6) {
        super(agVar, afVar, bxVar.f32585a);
        this.f33069c = new com.google.android.libraries.navigation.internal.qt.c();
        this.f33068b = aqVar;
        this.f33070e = f33067a;
        if (z6) {
            w(eg.a(bxVar.f32586b, bxVar.f32587c, bxVar.f32585a), 248);
        }
    }

    public static fc k(bl blVar, com.google.android.libraries.navigation.internal.ps.ai aiVar) {
        return new fc(aiVar.H, blVar.b(), blVar.c());
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am
    protected final float[] C(com.google.android.libraries.geo.mapcore.renderer.w wVar) {
        com.google.android.libraries.navigation.internal.qt.c cVar = this.f33069c.f33886b ? this.f33068b.f33078d : this.f4533q;
        if (this.f4532p || wVar.v() != this.f4534r) {
            if (this.f33069c.f33886b) {
                this.f4531o.d(this.f33068b.a(wVar));
                aq aqVar = this.f33068b;
                if (wVar.v() != aqVar.f33076b) {
                    aqVar.a(wVar);
                    com.google.android.libraries.navigation.internal.qw.f.c(aqVar.f33078d.f33885a, wVar.E(), aqVar.f33077c.f33885a);
                    aqVar.f33078d.a();
                    aqVar.f33076b = wVar.v();
                }
                cVar = aqVar.f33078d;
            } else {
                com.google.android.libraries.navigation.internal.qt.c cVarA = this.f33068b.a(wVar);
                com.google.android.libraries.navigation.internal.qt.c cVar2 = this.f4531o;
                com.google.android.libraries.navigation.internal.qt.c cVar3 = this.f33069c;
                if (cVarA.f33886b) {
                    cVar2.d(cVar3);
                } else if (cVar3.f33886b) {
                    cVar2.d(cVarA);
                } else {
                    com.google.android.libraries.navigation.internal.qw.f.c(cVar2.f33885a, cVarA.f33885a, cVar3.f33885a);
                    cVar2.f33886b = false;
                }
                com.google.android.libraries.navigation.internal.qw.f.c(this.f4533q.f33885a, wVar.E(), this.f4531o.f33885a);
                this.f4533q.a();
                cVar = this.f4533q;
            }
            this.f4532p = false;
            this.f4534r = wVar.v();
        }
        return cVar.f33885a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final fc E() {
        return this.f33070e;
    }

    public final void f(float f7) {
        com.google.android.libraries.navigation.internal.qt.c cVar = new com.google.android.libraries.navigation.internal.qt.c();
        cVar.e();
        cVar.g(0.0f, 0.0f, f7);
        if (this.f4535s) {
            dx dxVar = dx.INVALID;
        }
        this.f33069c.d(cVar);
        this.f4532p = true;
    }

    public an(com.google.android.libraries.geo.mapcore.renderer.ag agVar, bx bxVar, aq aqVar, fc fcVar, boolean z6) {
        super(agVar, bxVar.f32585a);
        this.f33069c = new com.google.android.libraries.navigation.internal.qt.c();
        this.f33068b = aqVar;
        this.f33070e = fcVar == null ? f33067a : fcVar;
        if (fcVar == null && (agVar instanceof bz)) {
            throw new IllegalArgumentException("GmmTileEntity in BaseTileDrawOrder does not specify sort values.");
        }
        if (z6) {
            w(eg.a(bxVar.f32586b, bxVar.f32587c, bxVar.f32585a), 248);
        }
    }
}
