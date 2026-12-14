package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.opengl.GLES20;
import androidx.core.math.MathUtils;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.em;
import com.google.android.libraries.navigation.UsedByReflection;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.by;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class GmmConfigurableTextureStyleIdShaderState extends ec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f3977b = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f3978a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f3979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f3980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private by f3983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private em f3984h;

    @UsedByReflection
    public static class GmmConfigurableTextureStyleIdShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f3986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f3987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f3988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f3989e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f3990f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f3991g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f3992h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected int f3993i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected int f3994j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected int f3995k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final al f3996l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String[] f3997m;

        public GmmConfigurableTextureStyleIdShaderProgram() {
            al alVar = new al();
            this.f3996l = alVar;
            aj ajVar = alVar.f4100d;
            this.f3997m = new String[]{ajVar.f4083a, "unused", "unused", "unused", ajVar.f4084b};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f3996l.f4098b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f3996l.f4097a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            ak akVar = this.f3996l.f4099c;
            this.f3985a = brVar.b(i7, akVar.f4085a);
            this.f3986b = brVar.b(i7, akVar.f4086b);
            this.f4950x = brVar.b(i7, akVar.f4087c);
            this.f3987c = brVar.b(i7, akVar.f4088d);
            this.f3988d = brVar.b(i7, akVar.f4089e);
            this.f3989e = brVar.b(i7, akVar.f4090f);
            this.f3990f = brVar.b(i7, akVar.f4091g);
            this.f3991g = brVar.b(i7, akVar.f4092h);
            this.f3992h = brVar.b(i7, akVar.f4093i);
            this.f3993i = brVar.b(i7, akVar.f4094j);
            this.f3994j = brVar.b(i7, akVar.f4095k);
            this.f3995k = brVar.b(i7, akVar.f4096l);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f3997m;
        }
    }

    public GmmConfigurableTextureStyleIdShaderState() {
        super(GmmConfigurableTextureStyleIdShaderProgram.class);
        int[] iArr = f3977b;
        this.f3979c = iArr;
        this.f3980d = iArr;
    }

    public final void a(List list, by byVar, em emVar) {
        this.f3982f = false;
        this.f3983g = byVar;
        this.f3984h = emVar;
        int i7 = this.f3981e;
        int iMin = Math.min(list.size(), 64);
        this.f3981e = iMin;
        if (iMin != i7) {
            this.f3979c = new int[iMin * 4];
            this.f3980d = new int[iMin * 8];
        }
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < this.f3981e; i10++) {
            com.google.android.libraries.navigation.internal.pp.b bVar = (com.google.android.libraries.navigation.internal.pp.b) list.get(i10);
            int i11 = bVar.f32281a;
            int i12 = bVar.f32282b;
            int[] iArr = this.f3979c;
            iArr[i8] = i11 >>> 16;
            iArr[i8 + 1] = (char) i11;
            iArr[i8 + 2] = i12 >>> 16;
            iArr[i8 + 3] = (char) i12;
            if (bVar.f32284d || bVar.f32283c) {
                this.f3982f = true;
                int[] iArr2 = this.f3980d;
                iArr2[i9] = bVar.f32294n;
                iArr2[i9 + 1] = com.google.android.libraries.navigation.internal.pp.b.a(bVar.f32292l, bVar.f32293m);
                iArr2[i9 + 2] = bVar.f32290j;
                iArr2[i9 + 3] = bVar.f32291k;
                iArr2[i9 + 4] = bVar.f32289i;
                iArr2[i9 + 5] = com.google.android.libraries.navigation.internal.pp.b.a(bVar.f32287g, bVar.f32288h);
                int i13 = i9 + 7;
                iArr2[i9 + 6] = bVar.f32285e;
                i9 += 8;
                iArr2[i13] = bVar.f32286f;
            } else {
                int i14 = 0;
                while (i14 < 8) {
                    this.f3980d[i9] = 0;
                    i14++;
                    i9++;
                }
            }
            i8 += 4;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        GmmConfigurableTextureStyleIdShaderProgram gmmConfigurableTextureStyleIdShaderProgram = (GmmConfigurableTextureStyleIdShaderProgram) this.f4952l;
        com.google.android.libraries.navigation.internal.ya.ar.q(gmmConfigurableTextureStyleIdShaderProgram);
        em emVar = this.f3984h;
        if (!this.f3982f || this.f3983g == null || emVar == null) {
            GLES20.glUniform1i(gmmConfigurableTextureStyleIdShaderProgram.f3985a, 0);
        } else {
            GLES20.glUniform1i(gmmConfigurableTextureStyleIdShaderProgram.f3985a, 1);
            float f7 = this.f3978a;
            float fFloor = (float) Math.floor(f7);
            float f8 = f7 - fFloor;
            float fPow = (float) Math.pow(2.0d, f8);
            float fClamp = MathUtils.clamp(((-0.75f) + f8) * 4.0f, 0.0f, 1.0f);
            GLES20.glUniform1f(gmmConfigurableTextureStyleIdShaderProgram.f3992h, f8);
            GLES20.glUniform4f(gmmConfigurableTextureStyleIdShaderProgram.f3993i, fClamp, fPow, 1.0f - fClamp, 1.0f - f8);
            int iMax = 1 << Math.max(this.f3983g.a(), 4);
            bx bxVar = this.f3983g.f32595a;
            GLES20.glUniform1f(gmmConfigurableTextureStyleIdShaderProgram.f3990f, 1.0f / iMax);
            GLES20.glUniform2f(gmmConfigurableTextureStyleIdShaderProgram.f3989e, bxVar.f32586b, bxVar.f32587c);
            GLES20.glUniform1f(gmmConfigurableTextureStyleIdShaderProgram.f3991g, (float) Math.pow(2.0d, fFloor - bxVar.f32585a));
            GLES20.glUniform2f(gmmConfigurableTextureStyleIdShaderProgram.f3995k, 1.0f / emVar.d(), 1.0f / emVar.c());
            brVar.C(7, emVar.e());
            GLES20.glUniform1i(gmmConfigurableTextureStyleIdShaderProgram.f3994j, 6);
        }
        br.S(gmmConfigurableTextureStyleIdShaderProgram.f3987c, this.f3981e, this.f3979c);
        int i7 = gmmConfigurableTextureStyleIdShaderProgram.f3988d;
        int i8 = this.f3981e;
        br.S(i7, i8 + i8, this.f3980d);
        GLES20.glUniform1f(gmmConfigurableTextureStyleIdShaderProgram.f3986b, this.f3978a);
    }
}
