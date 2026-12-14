package com.google.android.libraries.navigation.internal.dl;

/* JADX INFO: loaded from: classes4.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f22830a = Long.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f22832c;

    public final boolean a(long j7, float f7, float f8, com.google.android.libraries.navigation.internal.dd.n nVar) {
        boolean z6 = true;
        if (this.f22830a != Long.MIN_VALUE) {
            if ((f8 == -1000.0f) == (this.f22832c == -1000.0f)) {
                if ((f7 == -1.0f) == (this.f22831b == -1.0f)) {
                    com.google.android.libraries.navigation.internal.dd.n nVar2 = com.google.android.libraries.navigation.internal.dd.n.UPDATE_FREQUENCY_NONE;
                    float f9 = nVar.ordinal() != 2 ? 2.0f : 0.2f;
                    float fAbs = Math.abs(com.google.android.libraries.navigation.internal.hp.l.e(f7 - this.f22831b));
                    float fAbs2 = Math.abs(f8 - this.f22832c);
                    if (fAbs <= f9 && fAbs2 <= f9) {
                        z6 = false;
                    }
                }
            }
        }
        if (z6) {
            this.f22830a = j7;
            this.f22831b = f7;
            this.f22832c = f8;
        }
        return z6;
    }
}
