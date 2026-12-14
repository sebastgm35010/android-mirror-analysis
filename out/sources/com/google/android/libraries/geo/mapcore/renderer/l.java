package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f5091a = {"pos"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final br f5092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bs f5094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bs f5095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f5100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f5101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f5102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f5103m;

    public l(br brVar) {
        this.f5092b = brVar;
        int iA = brVar.a("precision highp float;attribute vec2 pos;uniform vec2 blitSourceSize;uniform float blitSourceScale;uniform vec2 blitTargetSize;uniform vec2 blitTargetPos;uniform float blitFlipY;varying vec2 texCoord;void main(void) {  vec2 pixelPos = (pos * blitSourceSize * blitSourceScale) + blitTargetPos;  vec2 devicePos = 2.0 * (pixelPos / blitTargetSize) - 1.0;  devicePos.y *= blitFlipY;  gl_Position = vec4(devicePos, 0.0, 1.0);  texCoord = pos;}", "precision highp float;varying vec2 texCoord;uniform sampler2D blitTextureUnit;uniform float blitAlphaScale;uniform float blitAlphaBias;void main(void) {  gl_FragColor = texture2D(blitTextureUnit, texCoord);  gl_FragColor.a = gl_FragColor.a * blitAlphaScale + blitAlphaBias;}", f5091a);
        this.f5093c = iA;
        brVar.j(iA);
        this.f5096f = brVar.b(iA, "blitSourceSize");
        this.f5097g = brVar.b(iA, "blitSourceScale");
        this.f5098h = brVar.b(iA, "blitTargetSize");
        this.f5099i = brVar.b(iA, "blitTargetPos");
        this.f5100j = brVar.b(iA, "blitFlipY");
        this.f5101k = brVar.b(iA, "blitTextureUnit");
        this.f5102l = brVar.b(iA, "blitAlphaScale");
        this.f5103m = brVar.b(iA, "blitAlphaBias");
        bs bsVarF = brVar.f("blitter_square");
        this.f5094d = bsVarF;
        brVar.k(bsVarF);
        brVar.L(new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f}, 8);
        bs bsVarE = brVar.e("checker");
        this.f5095e = bsVarE;
        brVar.Y(bsVarE, 4, 4, 1, 2, new int[]{-1, ViewCompat.MEASURED_STATE_MASK, -1, ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK, -1, ViewCompat.MEASURED_STATE_MASK, -1, -1, ViewCompat.MEASURED_STATE_MASK, -1, ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK, -1, ViewCompat.MEASURED_STATE_MASK, -1});
    }

    public final void a(bs bsVar, double d7) {
        this.f5092b.r(770, 771);
        this.f5092b.x(true, 517, 2, 2);
        this.f5092b.t(519);
        this.f5092b.j(this.f5093c);
        this.f5092b.C(1, bsVar);
        GLES20.glUniform2f(this.f5096f, 1.0f, 1.0f);
        GLES20.glUniform1f(this.f5097g, 1.0f);
        GLES20.glUniform2f(this.f5098h, 1.0f, 1.0f);
        GLES20.glUniform2f(this.f5099i, 0.0f, 0.0f);
        GLES20.glUniform1f(this.f5100j, -1.0f);
        GLES20.glUniform1i(this.f5101k, 0);
        GLES20.glUniform1f(this.f5102l, (float) d7);
        GLES20.glUniform1f(this.f5103m, 0.0f);
        this.f5092b.k(this.f5094d);
        this.f5092b.o(0);
        int i7 = bp.a().f4648f;
        for (int i8 = 1; i8 < i7; i8++) {
            this.f5092b.n(i8);
        }
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, 0);
        this.f5092b.P(5, 4);
    }
}
