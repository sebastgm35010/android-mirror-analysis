package com.google.android.libraries.geo.mapcore.renderer;

import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
public final class LabelRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayeredLabelRenderer f4457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aa f4458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4460d;

    @UsedByReflection
    static class LabelShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f4462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f4463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final cu f4464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String[] f4465e;

        public LabelShaderProgram(br brVar) {
            cu cuVar = new cu();
            this.f4464d = cuVar;
            cs csVar = cuVar.f4824d;
            String[] strArr = {csVar.f4816a, csVar.f4817b};
            this.f4465e = strArr;
            int iA = brVar.a(cuVar.f4821a, cuVar.f4822b, strArr);
            this.f4949w = iA;
            this.f4461a = brVar.b(iA, cuVar.f4823c.f4820c);
            this.f4462b = brVar.b(this.f4949w, cuVar.f4823c.f4819b);
            this.f4463c = brVar.b(this.f4949w, cuVar.f4823c.f4818a);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f4464d.f4822b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f4464d.f4821a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f4465e;
        }
    }

    public LabelRenderer(ax axVar, br brVar) {
        LabelShaderProgram labelShaderProgram = new LabelShaderProgram(brVar);
        LayeredLabelRenderer layeredLabelRenderer = null;
        if (LayeredLabelRenderer.b()) {
            try {
                layeredLabelRenderer = new LayeredLabelRenderer(axVar, brVar);
            } catch (ew unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1294)).p("Non fatal exception - could not instantiate LayeredLabelRenderer");
            }
        }
        this.f4457a = layeredLabelRenderer;
        this.f4458b = new aa(4096, 5, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.geo.mapcore.renderer.cr
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return new cq((ag) obj);
            }
        }, brVar, labelShaderProgram, axVar, "label");
    }

    public final com.google.android.libraries.navigation.internal.ya.an a(em emVar, ag agVar, int i7) {
        return this.f4458b.b(emVar, agVar, i7);
    }

    public final void b(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, y yVar) {
        float f18 = f11 * 0.5f;
        float f19 = f18 * f10;
        float f20 = f8 + f19;
        float f21 = 0.5f * f12;
        float f22 = f18 * f9;
        float f23 = f7 + f22;
        float f24 = f8 - f19;
        float f25 = f21 * f9;
        float f26 = f7 - f22;
        float f27 = f21 * (-f10);
        c(f26 + f27, f24 + f25, f26 - f27, f24 - f25, f23 - f27, f20 - f25, f23 + f27, f20 + f25, f13, f14, f15, f16, f17, yVar);
    }

    public final void c(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, y yVar) {
        if (f7 >= 0.0f || f9 >= 0.0f || f11 >= 0.0f || f13 >= 0.0f) {
            if (f8 >= 0.0f || f10 >= 0.0f || f12 >= 0.0f || f14 >= 0.0f) {
                float f20 = this.f4459c;
                if (f7 <= f20 || f9 <= f20 || f11 <= f20 || f13 <= f20) {
                    float f21 = this.f4460d;
                    if (f8 <= f21 || f10 <= f21 || f12 <= f21 || f14 <= f21) {
                        float[] fArr = yVar.f5200a;
                        int i7 = yVar.f5201b;
                        fArr[i7] = f7;
                        fArr[i7 + 1] = f8;
                        fArr[i7 + 2] = f19;
                        fArr[i7 + 3] = f15;
                        float f22 = f16 + f18;
                        fArr[i7 + 4] = f22;
                        fArr[i7 + 5] = f9;
                        fArr[i7 + 6] = f10;
                        fArr[i7 + 7] = f19;
                        fArr[i7 + 8] = f15;
                        fArr[i7 + 9] = f16;
                        fArr[i7 + 10] = f11;
                        fArr[i7 + 11] = f12;
                        fArr[i7 + 12] = f19;
                        float f23 = f15 + f17;
                        fArr[i7 + 13] = f23;
                        fArr[i7 + 14] = f16;
                        fArr[i7 + 15] = f13;
                        fArr[i7 + 16] = f14;
                        fArr[i7 + 17] = f19;
                        fArr[i7 + 18] = f23;
                        yVar.f5201b = i7 + 20;
                        fArr[i7 + 19] = f22;
                    }
                }
            }
        }
    }

    public final void d(y yVar) {
        this.f4458b.f(yVar);
    }

    public final void e(eo eoVar, ag agVar, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        com.google.android.libraries.navigation.internal.ya.an anVarA = this.f4458b.a(eoVar.f5001i, agVar);
        if (anVarA.g()) {
            b(f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, (y) anVarA.c());
            this.f4458b.f((y) anVarA.c());
        }
    }

    public final void f(eo eoVar, ag agVar, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        com.google.android.libraries.navigation.internal.ya.an anVarA = this.f4458b.a(eoVar.f5001i, agVar);
        if (anVarA.g()) {
            float f16 = f9 * 0.5f;
            float f17 = 0.5f * f10;
            float f18 = f7 - f16;
            float f19 = f8 + f17;
            float f20 = f8 - f17;
            float f21 = f7 + f16;
            c(f18, f19, f18, f20, f21, f20, f21, f19, f11, f12, f13, f14, f15, (y) anVarA.c());
            this.f4458b.f((y) anVarA.c());
        }
    }
}
