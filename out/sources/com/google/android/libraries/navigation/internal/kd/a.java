package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.kq.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27320c;

    public a(long j7, long j8, int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        this.f27318a = j7;
        this.f27319b = j8;
        this.f27320c = (-1) << (64 - i7);
    }

    private final long b(long j7) {
        return j7 & (this.f27320c >>> Long.numberOfLeadingZeros(j7));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v4 long) = (r0v0 long), (r0v1 long) binds: [B:3:0x0004, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.libraries.navigation.internal.kq.x
    public final long a(long j7) {
        long j8 = this.f27318a;
        if (j7 < j8) {
            j7 = j8;
        } else {
            j8 = this.f27319b;
            if (j7 > j8) {
                j7 = j8;
            }
        }
        return j7 < 0 ? -b(1L) : b(j7);
    }
}
