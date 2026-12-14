package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.opengl.GLES20;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.navigation.UsedByReflection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class GmmStyleIdShaderState extends ec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f3998b = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f3999a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f4000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4001d;

    @UsedByReflection
    public static class GmmStyleIdShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f4002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f4003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ao f4004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String[] f4005d;

        public GmmStyleIdShaderProgram() {
            ao aoVar = new ao();
            this.f4004c = aoVar;
            am amVar = aoVar.f4109d;
            this.f4005d = new String[]{amVar.f4101a, "unused", "unused", "unused", amVar.f4102b};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f4004c.f4107b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f4004c.f4106a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            an anVar = this.f4004c.f4108c;
            this.f4950x = brVar.b(i7, anVar.f4103a);
            this.f4002a = brVar.b(i7, anVar.f4104b);
            this.f4003b = brVar.b(i7, anVar.f4105c);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f4005d;
        }
    }

    public GmmStyleIdShaderState() {
        super(GmmStyleIdShaderProgram.class);
        this.f4000c = f3998b;
    }

    public final void a(List list) {
        int i7 = this.f4001d;
        int iMin = Math.min(list.size(), 64);
        this.f4001d = iMin;
        if (iMin != i7) {
            this.f4000c = new int[iMin * 4];
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.f4001d; i9++) {
            com.google.android.libraries.navigation.internal.pp.b bVar = (com.google.android.libraries.navigation.internal.pp.b) list.get(i9);
            int i10 = bVar.f32281a;
            int i11 = bVar.f32282b;
            int[] iArr = this.f4000c;
            iArr[i8] = i10 >>> 16;
            iArr[i8 + 1] = (char) i10;
            iArr[i8 + 2] = i11 >>> 16;
            iArr[i8 + 3] = (char) i11;
            i8 += 4;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        GmmStyleIdShaderProgram gmmStyleIdShaderProgram = (GmmStyleIdShaderProgram) this.f4952l;
        com.google.android.libraries.navigation.internal.ya.ar.q(gmmStyleIdShaderProgram);
        br.S(gmmStyleIdShaderProgram.f4002a, this.f4001d, this.f4000c);
        GLES20.glUniform1f(gmmStyleIdShaderProgram.f4003b, this.f3999a);
    }
}
