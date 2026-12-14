package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.opengl.GLES20;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
public final class PointGeometryShaderState extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4025d;

    @UsedByReflection
    public static final class PointGeometryShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ay f4027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f4028c;

        public PointGeometryShaderProgram() {
            ay ayVar = new ay();
            this.f4027b = ayVar;
            aw awVar = ayVar.f4146d;
            this.f4028c = new String[]{awVar.f4137a, "unused", awVar.f4139c, "unused", awVar.f4140d, awVar.f4138b};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f4027b.f4144b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f4027b.f4143a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            ax axVar = this.f4027b.f4145c;
            this.f4950x = brVar.b(i7, axVar.f4141a);
            this.f4026a = brVar.b(i7, axVar.f4142b);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f4028c;
        }
    }

    public PointGeometryShaderState() {
        super(PointGeometryShaderProgram.class);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        PointGeometryShaderProgram pointGeometryShaderProgram = (PointGeometryShaderProgram) this.f4952l;
        com.google.android.libraries.navigation.internal.ya.ar.q(pointGeometryShaderProgram);
        GLES20.glUniform4f(pointGeometryShaderProgram.f4026a, this.f4022a, this.f4025d, this.f4023b, this.f4024c);
    }
}
