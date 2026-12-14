package com.google.android.libraries.navigation.internal.pz;

import com.google.android.libraries.geo.mapcore.renderer.dx;

/* JADX INFO: loaded from: classes4.dex */
public class j extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.qt.d f33126a = new com.google.android.libraries.navigation.internal.qt.d((byte[]) null);
    private float A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f33127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f33128c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f33129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f33130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.internal.vector.gl.r f33131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f33132h;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float[] f33133y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f33134z;

    public j(com.google.android.libraries.geo.mapcore.renderer.ag agVar) {
        this(agVar, new com.google.android.libraries.geo.mapcore.renderer.af(agVar.a(), 0L, 0L, 0L));
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public void F(com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar2, com.google.android.libraries.geo.mapcore.renderer.w wVar) {
        if (this.f4532p || wVar.v() != this.f4534r) {
            if (this.f33134z) {
                this.f33128c = com.google.android.libraries.navigation.internal.oj.j.s((com.google.android.libraries.navigation.internal.oj.t) wVar, wVar.k(this.f33129e, this.f33132h));
            } else {
                float[] fArr = this.f33133y;
                fArr[2] = 1.0f;
                fArr[1] = 1.0f;
                fArr[0] = 1.0f;
            }
            this.f33131g.a((com.google.android.libraries.navigation.internal.oj.t) wVar, this.f33129e, this.f33128c, this.f33127b);
            this.f4531o.e();
            com.google.android.libraries.navigation.internal.qt.c cVar = this.f4531o;
            float[] fArr2 = this.f33127b;
            cVar.f(fArr2[0], fArr2[1], fArr2[2]);
            float f7 = this.A;
            if (f7 != 0.0f) {
                this.f4531o.b(f33126a, f7);
            }
            float[] fArr3 = this.f33127b;
            com.google.android.libraries.navigation.internal.qt.c cVar2 = this.f4531o;
            float[] fArr4 = this.f33133y;
            float f8 = fArr3[3];
            cVar2.c(fArr4[0] * f8, fArr4[1] * f8, fArr4[2] * f8);
            com.google.android.libraries.navigation.internal.qt.c cVar3 = this.f4531o;
            float[] fArr5 = this.f33130f;
            cVar3.g(fArr5[0], fArr5[1], fArr5[2]);
        }
        super.F(akVar, akVar2, wVar);
    }

    public final void j(float f7) {
        if (this.f4535s) {
            dx dxVar = dx.INVALID;
        }
        this.A = f7;
        this.f4532p = true;
    }

    public final void k(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        if (this.f4535s) {
            dx dxVar = dx.INVALID;
        }
        this.f33129e.U(zVar);
        this.f4532p = true;
    }

    public final void l(float f7) {
        if (this.f4535s) {
            dx dxVar = dx.INVALID;
        }
        this.f33128c = f7;
        this.f33134z = false;
        this.f4532p = true;
    }

    public final void m(float f7, float f8) {
        if (this.f4535s) {
            dx dxVar = dx.INVALID;
        }
        float[] fArr = this.f33133y;
        fArr[0] = f7;
        fArr[1] = f8;
        fArr[2] = 1.0f;
        this.f33134z = true;
        this.f4532p = true;
    }

    public j(com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.geo.mapcore.renderer.af afVar) {
        super(agVar, afVar, 0);
        this.f33127b = new float[4];
        this.f33129e = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.f33133y = new float[]{1.0f, 1.0f, 1.0f};
        this.f33130f = new float[3];
        this.f33134z = true;
        this.f33132h = true;
        this.f33131g = new com.google.android.libraries.geo.mapcore.internal.vector.gl.r() { // from class: com.google.android.libraries.navigation.internal.pz.i
            @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.r
            public final void a(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, float[] fArr) {
                com.google.android.libraries.geo.mapcore.internal.vector.gl.t.a(tVar, zVar, null, f7, true, false, fArr);
            }
        };
    }
}
