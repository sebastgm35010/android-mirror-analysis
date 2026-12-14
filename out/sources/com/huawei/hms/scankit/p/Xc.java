package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
public class Xc implements Vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f44274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f44275b;

    public Xc(float f7, float f8) {
        this.f44275b = f7;
        this.f44274a = f8;
    }

    @Override // com.huawei.hms.scankit.p.Vc
    public void a(Pc pc) {
        float fA = this.f44274a;
        float f7 = this.f44275b;
        if (fA != f7) {
            fA = Yc.a(fA - f7) + this.f44275b;
        }
        pc.b(fA);
        pc.a(fA);
    }
}
