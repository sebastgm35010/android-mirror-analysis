package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import android.opengl.GLES20;
import com.google.android.libraries.geo.mapcore.renderer.ak;
import com.google.android.libraries.geo.mapcore.renderer.bp;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.w;
import com.google.android.libraries.navigation.UsedByReflection;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class RoadStrokeShaderState extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f3830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final float f3832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f3833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f3839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3840k;

    @UsedByReflection
    public static class RoadShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final boolean f3841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f3842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f3843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f3844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f3845e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f3846f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f3847g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f3848h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected int f3849i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected int f3850j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected int f3851k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final v f3852l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String[] f3853m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final String[] f3854n;

        public RoadShaderProgram() {
            v vVar = new v();
            this.f3852l = vVar;
            this.f3841a = bp.a().b();
            t tVar = vVar.f3976d;
            String str = tVar.f3957a;
            String str2 = tVar.f3958b;
            String str3 = tVar.f3959c;
            this.f3853m = new String[]{str, "unused", "unused", "unused", str2, str3};
            this.f3854n = new String[]{str, "unused", "unused", "unused", str2, str3, tVar.f3960d, tVar.f3961e};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return (true != this.f3841a ? "" : "#define VERTEX_TEXTURES\n").concat(String.valueOf(this.f3852l.f3974b));
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return (true != this.f3841a ? "" : "#define VERTEX_TEXTURES\n").concat(String.valueOf(this.f3852l.f3973a));
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            u uVar = this.f3852l.f3975c;
            this.f4950x = brVar.b(i7, uVar.f3968g);
            int iB = brVar.b(i7, uVar.f3972k);
            this.f3842b = iB;
            GLES20.glUniform1i(iB, 1);
            if (this.f3841a) {
                int iB2 = brVar.b(i7, uVar.f3969h);
                this.f3843c = iB2;
                GLES20.glUniform1i(iB2, 0);
            }
            int iB3 = brVar.b(i7, uVar.f3971j);
            this.f3844d = iB3;
            GLES20.glUniform1i(iB3, 0);
            this.f3845e = brVar.b(i7, uVar.f3967f);
            this.f3847g = brVar.b(i7, uVar.f3966e);
            this.f3848h = brVar.b(i7, uVar.f3965d);
            this.f3849i = brVar.b(i7, uVar.f3970i);
            this.f3846f = brVar.b(i7, uVar.f3964c);
            this.f3850j = brVar.b(i7, uVar.f3963b);
            this.f3851k = brVar.b(i7, uVar.f3962a);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f3841a ? this.f3853m : this.f3854n;
        }
    }

    public RoadStrokeShaderState(Class cls, float f7) {
        super(cls);
        this.f3833d = new float[4];
        this.f3835f = 1.0f;
        this.f3838i = 1.0f;
        this.f3837h = f7;
        this.f3836g = 1.0f;
        this.f3834e = 0.1875f;
        this.f3832c = 0.03125f;
        this.f3839j = 0.125f;
    }

    public final void a(int i7) {
        this.f3830a = i7;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, ak akVar, w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        RoadShaderProgram roadShaderProgram = (RoadShaderProgram) this.f4952l;
        ar.q(roadShaderProgram);
        GLES20.glUniform1f(roadShaderProgram.f3845e, this.f3830a);
        GLES20.glUniform1f(roadShaderProgram.f3847g, this.f3838i);
        GLES20.glUniform1f(roadShaderProgram.f3848h, 0.03125f);
        GLES20.glUniform4fv(roadShaderProgram.f3849i, 1, this.f3833d, 0);
        GLES20.glUniform1f(roadShaderProgram.f3846f, this.f3835f);
        GLES20.glUniform1f(roadShaderProgram.f3850j, this.f3831b);
        GLES20.glUniform1f(roadShaderProgram.f3851k, this.f3840k);
    }
}
