package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import android.opengl.GLES20;
import com.google.android.libraries.geo.mapcore.renderer.ak;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.w;
import com.google.android.libraries.navigation.UsedByReflection;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class RoadStrokePointSpriteShaderState extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.q f3819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3820c;

    @UsedByReflection
    public static class StrokeShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f3821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f3822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f3823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f3824d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f3825e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f3826f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f3827g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final s f3828h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String[] f3829i;

        public StrokeShaderProgram() {
            s sVar = new s();
            this.f3828h = sVar;
            q qVar = sVar.f3956d;
            this.f3829i = new String[]{qVar.f3943a, "unused", "unused", qVar.f3944b, "unused", "unused"};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f3828h.f3954b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f3828h.f3953a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            r rVar = this.f3828h.f3955c;
            this.f4950x = brVar.b(i7, rVar.f3945a);
            this.f3821a = brVar.b(i7, rVar.f3946b);
            this.f3822b = brVar.b(i7, rVar.f3947c);
            this.f3823c = brVar.b(i7, rVar.f3948d);
            this.f3824d = brVar.b(i7, rVar.f3949e);
            this.f3825e = brVar.b(i7, rVar.f3950f);
            this.f3826f = brVar.b(i7, rVar.f3951g);
            this.f3827g = brVar.b(i7, rVar.f3952h);
            GLES20.glUniform1i(this.f3826f, 3);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f3829i;
        }
    }

    public RoadStrokePointSpriteShaderState() {
        this(null);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, ak akVar, w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        StrokeShaderProgram strokeShaderProgram = (StrokeShaderProgram) this.f4952l;
        ar.q(strokeShaderProgram);
        br.U(strokeShaderProgram.f3821a, fArr);
        br.U(strokeShaderProgram.f3822b, fArr2);
        GLES20.glUniform1i(strokeShaderProgram.f3825e, this.f3818a ? 1 : 0);
        float f7 = fArr[0];
        GLES20.glUniform1f(strokeShaderProgram.f3823c, 5.368709E8f * f7);
        GLES20.glUniform1f(strokeShaderProgram.f3824d, f7 * 1.0737418E9f);
        com.google.android.libraries.navigation.internal.nu.q qVar = this.f3819b;
        if (qVar != null) {
            this.f3820c = qVar.b();
        }
        GLES20.glUniform1f(strokeShaderProgram.f3827g, this.f3820c);
    }

    public RoadStrokePointSpriteShaderState(com.google.android.libraries.navigation.internal.nu.q qVar) {
        super(StrokeShaderProgram.class);
        this.f3818a = false;
        this.f3820c = -3.4028235E38f;
        this.f3819b = qVar;
    }
}
