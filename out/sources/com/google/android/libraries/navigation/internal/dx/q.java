package com.google.android.libraries.navigation.internal.dx;

/* JADX INFO: loaded from: classes4.dex */
final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f23289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f23290c = -1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f23288a = -1.0f;

    public final void a(float f7) {
        this.f23290c = com.google.android.libraries.navigation.internal.hp.l.d(f7);
        if (this.f23288a == -1.0f || this.f23289b == 0) {
            this.f23288a = f7;
        }
    }

    public final void b(long j7) {
        if (c()) {
            this.f23289b = j7;
            return;
        }
        long j8 = this.f23289b;
        long jMin = 0;
        if (j8 == 0) {
            jMin = 16;
        } else {
            long j9 = j7 - j8;
            if (j9 > 0) {
                jMin = Math.min(j9, 40L);
            }
        }
        this.f23289b = j7;
        float f7 = this.f23288a;
        float fD = this.f23290c;
        float fE = com.google.android.libraries.navigation.internal.hp.l.e(fD - f7);
        if (Math.abs(fE) > 0.05f) {
            fD = com.google.android.libraries.navigation.internal.hp.l.d(f7 + (fE * (jMin / 1000.0f) * 10.0f));
        }
        this.f23288a = fD;
    }

    public final boolean c() {
        return Math.abs(this.f23288a - this.f23290c) < 1.0E-4f;
    }
}
