package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
public final class Qa extends com.huawei.hms.scankit.aiscan.common.z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f44164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f44165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f44166g;

    Qa(float f7, float f8, float f9, boolean z6) {
        this(f7, f8, f9, z6, 1);
    }

    boolean a(float f7, float f8, float f9) {
        if (Math.abs(f8 - c()) > f7 || Math.abs(f9 - b()) > f7) {
            return false;
        }
        float fAbs = Math.abs(f7 - this.f44164e);
        return fAbs <= 1.0f || fAbs <= this.f44164e;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.z
    public boolean d() {
        return this.f44166g;
    }

    public float e() {
        return this.f44164e;
    }

    public Qa(float f7, float f8, float f9, boolean z6, int i7) {
        super(f7, f8, i7);
        this.f44164e = f9;
        this.f44165f = i7;
        this.f44166g = z6;
    }

    Qa a(float f7, float f8, float f9, boolean z6) {
        int i7 = this.f44165f;
        int i8 = i7 + 1;
        float fB = (i7 * b()) + f8;
        float f10 = i8;
        float f11 = fB / f10;
        float fC = ((this.f44165f * c()) + f7) / f10;
        float f12 = ((this.f44165f * this.f44164e) + f9) / f10;
        boolean z7 = this.f44166g;
        return new Qa(f11, fC, f12, z7 ? z6 : z7, i8);
    }
}
