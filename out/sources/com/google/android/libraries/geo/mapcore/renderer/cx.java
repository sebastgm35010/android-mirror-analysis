package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cx extends am implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final af f4830a = new af(0, 0, 0, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ag f4831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f4832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bs f4833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bs f4834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LayeredLabelRenderer.LayeredLabelShaderProgram f4835f;

    public cx(ag agVar) {
        super(agVar.c(), f4830a);
        this.f4832c = new ArrayList();
        this.f4835f = null;
        this.f4831b = agVar;
        bs bsVar = bs.f4679a;
        this.f4833d = bsVar;
        this.f4834e = bsVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final void F(ak akVar, ak akVar2, w wVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(this.f4835f);
        br brVar = this.f4528l;
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        if (!(akVar instanceof cx)) {
            com.google.android.libraries.navigation.internal.ya.ar.q(this.f4835f);
            br brVar2 = this.f4528l;
            com.google.android.libraries.navigation.internal.ya.ar.q(brVar2);
            brVar2.r(1, 771);
            brVar2.x(false, 0, 0, 0);
            brVar2.t(519);
            brVar2.u(0);
            brVar2.j(this.f4835f.f4949w);
            GLES20.glUniform1i(this.f4835f.f4472a, 0);
            GLES20.glUniform2f(this.f4835f.f4474c, wVar.q(), wVar.p());
            brVar2.k(this.f4833d);
            brVar2.i(this.f4834e);
            brVar2.o(0);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 132, 0);
            brVar2.o(1);
            GLES20.glVertexAttribPointer(1, 1, 5126, false, 132, 8);
            int i7 = 2;
            for (int i8 = 0; i8 < 6; i8++) {
                brVar2.o(i7);
                int i9 = i8 * 20;
                GLES20.glVertexAttribPointer(i7, 4, 5126, false, 132, i9 + 12);
                int i10 = i7 + 1;
                brVar2.o(i10);
                GLES20.glVertexAttribPointer(i10, 1, 5126, false, 132, i9 + 28);
                i7 += 2;
            }
            int i11 = bp.a().f4648f;
            while (i7 < i11) {
                brVar2.n(i7);
                i7++;
            }
        }
        for (int i12 = 0; i12 < this.f4832c.size(); i12++) {
            z zVar = (z) this.f4832c.get(i12);
            em emVar = zVar.f5202a;
            if (emVar != null) {
                bs bsVarE = emVar.e();
                int iD = zVar.f5202a.d();
                int iC = zVar.f5202a.c();
                if (bsVarE != null && bsVarE.b()) {
                    brVar.C(1, bsVarE);
                    GLES20.glUniform2f(this.f4835f.f4473b, 1.0f / iD, 1.0f / iC);
                    brVar.Q(4, zVar.f5203b, zVar.f5204c);
                }
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final ag i() {
        return this.f4831b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean p() {
        return true;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ab
    public final List q() {
        return this.f4832c;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ab
    public final /* bridge */ /* synthetic */ void r(bs bsVar, bs bsVar2, eb ebVar) {
        this.f4833d = bsVar;
        this.f4834e = bsVar2;
        this.f4835f = (LayeredLabelRenderer.LayeredLabelShaderProgram) ebVar;
    }
}
