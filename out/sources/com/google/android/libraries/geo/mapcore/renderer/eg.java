package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class eg {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f4966f = {"pos"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f4967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bs f4968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f4971e = new float[16];

    public eg(br brVar) {
        this.f4967a = brVar;
        bs bsVarF = brVar.f("stencil");
        this.f4968b = bsVarF;
        brVar.k(bsVarF);
        brVar.L(new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f}, 8);
        int iA = brVar.a("precision highp float;\nuniform mat4 matrix;\nattribute vec4 pos;\nvoid main() {\n  gl_Position = matrix * pos;\n}\n", "precision mediump float;\nvoid main() {\n  gl_FragColor = vec4(0.0, 0.0, 0.0, 0.0);\n}\n", f4966f);
        this.f4969c = iA;
        this.f4970d = brVar.b(iA, "matrix");
    }

    public static int a(int i7, int i8, int i9) {
        int i10 = i7 % 2 == 0 ? 8 : 0;
        if (i8 % 2 == 0) {
            i10 |= 16;
        }
        return i10 | ((i9 % 8) << 5);
    }
}
