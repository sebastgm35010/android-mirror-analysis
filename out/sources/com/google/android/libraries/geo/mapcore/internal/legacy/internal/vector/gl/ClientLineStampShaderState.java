package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import android.opengl.GLES20;
import com.google.android.libraries.geo.mapcore.renderer.ak;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.cp;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.geo.mapcore.renderer.w;
import com.google.android.libraries.navigation.UsedByReflection;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class ClientLineStampShaderState extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f3792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.q f3793k;

    @UsedByReflection
    public static class ClientInjectedStrokeShader extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f3794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f3795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f3796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f3797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f3798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f3799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f3800g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f3801h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected int f3802i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected int f3803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected int f3804k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected int f3805l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected int f3806m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected int f3807n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected int f3808o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected int f3809p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected int f3810q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        protected int f3811r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        protected int f3812s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        protected int f3813t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        protected int f3814u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        protected int f3815v;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final h f3816y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final String[] f3817z;

        public ClientInjectedStrokeShader() {
            h hVar = new h();
            this.f3816y = hVar;
            f fVar = hVar.f3917d;
            this.f3817z = new String[]{fVar.f3888a, "unused", "unused", "unused", fVar.f3889b, fVar.f3890c};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f3816y.f3915b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f3816y.f3914a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            g gVar = this.f3816y.f3916c;
            this.f3798e = brVar.b(i7, gVar.f3905o);
            this.f3794a = brVar.b(i7, gVar.f3901k);
            this.f3795b = brVar.b(i7, gVar.f3902l);
            this.f3796c = brVar.b(i7, gVar.f3903m);
            this.f3797d = brVar.b(i7, gVar.f3904n);
            this.f3799f = brVar.b(i7, gVar.f3900j);
            GLES20.glUniform1i(this.f3798e, 5);
            GLES20.glUniform1i(this.f3794a, 1);
            GLES20.glUniform1i(this.f3795b, 2);
            GLES20.glUniform1i(this.f3796c, 3);
            GLES20.glUniform1i(this.f3797d, 4);
            brVar.R(this.f3799f, 7, i.f3918a);
            this.f3800g = brVar.b(i7, gVar.f3891a);
            this.f3801h = brVar.b(i7, gVar.f3892b);
            this.f4950x = brVar.b(i7, gVar.f3893c);
            this.f3802i = brVar.b(i7, gVar.f3894d);
            this.f3803j = brVar.b(i7, gVar.f3895e);
            this.f3804k = brVar.b(i7, gVar.f3896f);
            this.f3805l = brVar.b(i7, gVar.f3897g);
            this.f3806m = brVar.b(i7, gVar.f3899i);
            this.f3807n = brVar.b(i7, gVar.f3898h);
            this.f3808o = brVar.b(i7, gVar.f3913w);
            this.f3809p = brVar.b(i7, gVar.f3906p);
            this.f3810q = brVar.b(i7, gVar.f3907q);
            this.f3811r = brVar.b(i7, gVar.f3908r);
            this.f3812s = brVar.b(i7, gVar.f3909s);
            this.f3813t = brVar.b(i7, gVar.f3910t);
            this.f3814u = brVar.b(i7, gVar.f3911u);
            this.f3815v = brVar.b(i7, gVar.f3912v);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f3817z;
        }
    }

    public ClientLineStampShaderState(float f7, com.google.android.libraries.navigation.internal.pz.d dVar, com.google.android.libraries.navigation.internal.nu.q qVar) {
        super(ClientInjectedStrokeShader.class, f7, dVar);
        this.f3791i = -3.4028235E38f;
        this.f3792j = new float[16];
        this.f3793k = qVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, ak akVar, w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        cp cpVar;
        int i7;
        super.b(brVar, this.f3884e, wVar, fArr, fArr2, fArr3);
        ClientInjectedStrokeShader clientInjectedStrokeShader = (ClientInjectedStrokeShader) this.f4952l;
        ar.q(clientInjectedStrokeShader);
        com.google.android.libraries.navigation.internal.nu.q qVar = this.f3793k;
        if (qVar != null) {
            this.f3791i = qVar.b();
        }
        br.U(clientInjectedStrokeShader.f3800g, fArr);
        br.U(clientInjectedStrokeShader.f3801h, fArr2);
        GLES20.glUniform1f(clientInjectedStrokeShader.f3815v, this.f3791i);
        com.google.android.libraries.navigation.internal.pz.d dVar = this.f3884e;
        com.google.android.libraries.navigation.internal.pz.c cVar = (com.google.android.libraries.navigation.internal.pz.c) dVar.f33094b.get(dVar.f33095c);
        for (int i8 = 0; i8 < 8; i8++) {
            float[] fArr4 = cVar.f33090b;
            if (i8 >= 8) {
                break;
            }
            this.f3792j[i8 + i8] = fArr4[i8];
        }
        GLES20.glUniform2fv(clientInjectedStrokeShader.f3802i, 8, this.f3792j, 0);
        GLES20.glUniform1f(clientInjectedStrokeShader.f3803j, this.f3881b);
        float f7 = fArr[0];
        GLES20.glUniform1f(clientInjectedStrokeShader.f3804k, 5.368709E8f * f7);
        GLES20.glUniform1f(clientInjectedStrokeShader.f3805l, f7 * 1.0737418E9f);
        float f8 = 1.0f;
        GLES20.glUniform1f(clientInjectedStrokeShader.f3807n, 1.0f);
        GLES20.glUniform1i(clientInjectedStrokeShader.f3806m, this.f3887h ? 1 : 0);
        GLES20.glUniform1i(clientInjectedStrokeShader.f3808o, 0);
        GLES20.glUniform1f(clientInjectedStrokeShader.f3809p, this.f3885f);
        GLES20.glUniform1f(clientInjectedStrokeShader.f3810q, this.f3886g);
        int i9 = clientInjectedStrokeShader.f3811r;
        ev evVarC = this.f3884e.c(3);
        if (evVarC != null && (cpVar = evVarC.f5034b) != null && (i7 = cpVar.f4802g) > 0) {
            f8 = cpVar.f4801f / i7;
        }
        GLES20.glUniform1f(i9, f8);
        GLES20.glUniform1i(clientInjectedStrokeShader.f3812s, this.f3884e.f33095c);
        GLES20.glUniform1f(clientInjectedStrokeShader.f3813t, cVar.f33091c);
        GLES20.glUniform1f(clientInjectedStrokeShader.f3814u, cVar.f33092d);
    }
}
