package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.opengl.GLES20;
import com.google.android.libraries.geo.mapcore.renderer.bp;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.cp;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
public final class GmmStyleTextureShaderState extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f4006a;

    @UsedByReflection
    public static class StyleTextureShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final boolean f4007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f4008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f4009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f4010d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ar f4011e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f4012f;

        public StyleTextureShaderProgram() {
            ar arVar = new ar();
            this.f4011e = arVar;
            this.f4007a = bp.a().b();
            ap apVar = arVar.f4119d;
            this.f4012f = new String[]{apVar.f4110a, "unused", "unused", "unused", apVar.f4111b};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return (true != this.f4007a ? "" : "#define VERTEX_TEXTURES\n").concat(String.valueOf(this.f4011e.f4117b));
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return (true != this.f4007a ? "" : "#define VERTEX_TEXTURES\n").concat(String.valueOf(this.f4011e.f4116a));
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            aq aqVar = this.f4011e.f4118c;
            this.f4950x = brVar.b(i7, aqVar.f4112a);
            this.f4010d = brVar.b(i7, aqVar.f4113b);
            this.f4008b = brVar.b(i7, aqVar.f4114c);
            this.f4009c = brVar.b(i7, aqVar.f4115d);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f4012f;
        }
    }

    protected GmmStyleTextureShaderState() {
        super(StyleTextureShaderProgram.class);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        cp cpVar;
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        StyleTextureShaderProgram styleTextureShaderProgram = (StyleTextureShaderProgram) this.f4952l;
        com.google.android.libraries.navigation.internal.ya.ar.q(styleTextureShaderProgram);
        ev evVarC = akVar.c(0);
        if (evVarC != null && (cpVar = evVarC.f5034b) != null) {
            GLES20.glUniform2f(styleTextureShaderProgram.f4008b, 1.0f / cpVar.f4801f, 1.0f / cpVar.f4802g);
        }
        GLES20.glUniform1f(styleTextureShaderProgram.f4010d, this.f4006a);
        GLES20.glUniform1i(styleTextureShaderProgram.f4009c, 0);
    }
}
