package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.opengl.GLES20;
import android.view.animation.AnimationUtils;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
public final class GmmTextureStyleIdShaderState extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.az f4014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f4015c;

    @UsedByReflection
    public static class GmmTextureStyleIdShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final au f4020e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f4021f;

        public GmmTextureStyleIdShaderProgram() {
            au auVar = new au();
            this.f4020e = auVar;
            as asVar = auVar.f4131d;
            this.f4021f = new String[]{asVar.f4120a, "unused", "unused", asVar.f4121b, asVar.f4122c};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f4020e.f4129b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f4020e.f4128a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            at atVar = this.f4020e.f4130c;
            this.f4950x = brVar.b(i7, atVar.f4123a);
            this.f4016a = brVar.b(i7, atVar.f4124b);
            this.f4017b = brVar.b(i7, atVar.f4125c);
            this.f4018c = brVar.b(i7, atVar.f4126d);
            this.f4019d = brVar.b(i7, atVar.f4127e);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f4021f;
        }
    }

    public GmmTextureStyleIdShaderState() {
        super(GmmTextureStyleIdShaderProgram.class);
        this.f4014b = new com.google.android.libraries.geo.mapcore.renderer.az(true);
        this.f4015c = new int[8];
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        GmmTextureStyleIdShaderProgram gmmTextureStyleIdShaderProgram = (GmmTextureStyleIdShaderProgram) this.f4952l;
        com.google.android.libraries.navigation.internal.ya.ar.q(gmmTextureStyleIdShaderProgram);
        ev evVarC = akVar.c(0);
        if (evVarC != null) {
            br.T(gmmTextureStyleIdShaderProgram.f4016a, evVarC.f5036d.f33884a);
        }
        brVar.R(gmmTextureStyleIdShaderProgram.f4017b, this.f4013a, this.f4015c);
        com.google.android.libraries.geo.mapcore.renderer.az azVar = this.f4014b;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (!azVar.c(jCurrentAnimationTimeMillis)) {
            brVar.f4663i = true;
        }
        GLES20.glUniform1f(gmmTextureStyleIdShaderProgram.f4018c, azVar.a(jCurrentAnimationTimeMillis));
        GLES20.glUniform1i(gmmTextureStyleIdShaderProgram.f4019d, 0);
    }
}
