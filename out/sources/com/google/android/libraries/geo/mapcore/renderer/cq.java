package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cq extends am implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final af f4807a = new af(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ag f4808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f4809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bs f4810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bs f4811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4814h;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f4815y;

    public cq(ag agVar) {
        super(agVar.c(), f4807a);
        this.f4809c = new ArrayList();
        this.f4808b = agVar;
        bs bsVar = bs.f4679a;
        this.f4810d = bsVar;
        this.f4811e = bsVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final void F(ak akVar, ak akVar2, w wVar) {
        br brVar = this.f4528l;
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        if (!(akVar instanceof cq)) {
            brVar.r(1, 771);
            brVar.x(false, 0, 0, 0);
            brVar.t(519);
            brVar.u(0);
            brVar.j(this.f4812f);
            GLES20.glUniform1i(this.f4813g, 0);
            GLES20.glUniform2f(this.f4815y, wVar.q(), wVar.p());
            brVar.k(this.f4810d);
            brVar.i(this.f4811e);
            brVar.o(0);
            GLES20.glVertexAttribPointer(0, 3, 5126, false, 20, 0);
            brVar.o(1);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 20, 12);
            int i7 = bp.a().f4648f;
            for (int i8 = 2; i8 < i7; i8++) {
                brVar.n(i8);
            }
        }
        for (int i9 = 0; i9 < this.f4809c.size(); i9++) {
            z zVar = (z) this.f4809c.get(i9);
            em emVar = zVar.f5202a;
            if (emVar != null) {
                bs bsVarE = emVar.e();
                int iD = zVar.f5202a.d();
                int iC = zVar.f5202a.c();
                if (bsVarE != null && bsVarE.b()) {
                    brVar.C(1, bsVarE);
                    GLES20.glUniform2f(this.f4814h, 1.0f / iD, 1.0f / iC);
                    brVar.Q(4, zVar.f5203b, zVar.f5204c);
                }
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final ag i() {
        return this.f4808b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean p() {
        return true;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ab
    public final List q() {
        return this.f4809c;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ab
    public final /* bridge */ /* synthetic */ void r(bs bsVar, bs bsVar2, eb ebVar) {
        LabelRenderer.LabelShaderProgram labelShaderProgram = (LabelRenderer.LabelShaderProgram) ebVar;
        this.f4810d = bsVar;
        this.f4811e = bsVar2;
        this.f4812f = labelShaderProgram.f4949w;
        this.f4813g = labelShaderProgram.f4461a;
        this.f4814h = labelShaderProgram.f4462b;
        this.f4815y = labelShaderProgram.f4463c;
    }
}
