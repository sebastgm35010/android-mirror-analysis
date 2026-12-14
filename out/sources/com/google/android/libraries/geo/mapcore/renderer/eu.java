package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes4.dex */
public final class eu extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f5032b;

    public eu() {
        super(TextureShaderState$TextureShaderProgram.class);
        float[] fArr = new float[4];
        this.f5032b = fArr;
        this.f5031a = 0.0f;
        System.arraycopy(new float[]{1.0f, 1.0f, 1.0f, 1.0f}, 0, fArr, 0, 4);
    }

    public final void a(float f7) {
        if (e()) {
            dx dxVar = dx.INVALID;
        }
        float[] fArr = this.f5032b;
        fArr[0] = 1.0f;
        fArr[1] = 1.0f;
        fArr[2] = 1.0f;
        fArr[3] = f7;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, ak akVar, w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        TextureShaderState$TextureShaderProgram textureShaderState$TextureShaderProgram = (TextureShaderState$TextureShaderProgram) this.f4952l;
        com.google.android.libraries.navigation.internal.ya.ar.q(textureShaderState$TextureShaderProgram);
        GLES20.glUniform1i(textureShaderState$TextureShaderProgram.f4478b, 0);
        GLES20.glUniform1f(textureShaderState$TextureShaderProgram.f4479c, this.f5031a);
        ev evVarC = akVar.c(0);
        if (evVarC != null) {
            br.T(textureShaderState$TextureShaderProgram.f4477a, evVarC.f5036d.f33884a);
        }
        br.V(this.f5032b);
    }

    public final void g(float f7, float f8, float f9, float f10) {
        if (e()) {
            dx dxVar = dx.INVALID;
        }
        float[] fArr = this.f5032b;
        fArr[0] = f7;
        fArr[1] = f8;
        fArr[2] = f9;
        fArr[3] = f10;
    }
}
