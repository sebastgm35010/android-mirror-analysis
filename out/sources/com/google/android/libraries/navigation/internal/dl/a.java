package com.google.android.libraries.navigation.internal.dl;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f22771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22772b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f22773c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22774d;

    public a(boolean z6) {
        this.f22774d = z6;
    }

    public final float a(long j7, float f7) {
        float f8 = f7;
        long j8 = this.f22773c;
        if (j8 == 0 || j7 < j8) {
            this.f22771a = f8;
        } else {
            if (this.f22774d) {
                float f9 = this.f22771a;
                float fAbs = Math.abs(f8 - f9);
                if (fAbs + fAbs > 360.0f) {
                    f8 = f8 < f9 ? f8 + 360.0f : f8 - 360.0f;
                }
            }
            float f10 = (j7 - j8) / 100.0f;
            if (f10 > 10.0f || f10 < 0.0f) {
                this.f22771a = f8;
                this.f22772b = 0.0f;
            } else {
                while (f10 > 0.0f) {
                    float fMin = Math.min(0.5f, f10);
                    float f11 = this.f22771a;
                    float f12 = (f8 - f11) / 10.0f;
                    float fAbs2 = this.f22772b + (Math.abs(f12) * f12 * fMin);
                    this.f22772b = fAbs2;
                    if (fAbs2 != 0.0f) {
                        float f13 = (f12 * 10.0f) / fAbs2;
                        float fExp = (float) (Math.exp((-f13) * f13) + 0.5d);
                        if (fExp * fMin >= 1.0f) {
                            this.f22772b = 0.0f;
                        } else {
                            float f14 = fAbs2 - ((fExp * fAbs2) * fMin);
                            this.f22772b = f14;
                            this.f22771a = f11 + (f14 * fMin);
                        }
                    }
                    f10 -= 0.5f;
                }
            }
        }
        this.f22773c = j7;
        if (this.f22774d) {
            while (true) {
                float f15 = this.f22771a;
                if (f15 < 360.0f) {
                    break;
                }
                this.f22771a = f15 - 360.0f;
            }
            while (true) {
                float f16 = this.f22771a;
                if (f16 >= 0.0f) {
                    break;
                }
                this.f22771a = f16 + 360.0f;
            }
        }
        return this.f22771a;
    }
}
