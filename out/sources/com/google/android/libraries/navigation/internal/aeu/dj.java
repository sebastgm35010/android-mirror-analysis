package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.aw f18752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.r f18753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final de f18754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18755d = false;

    public dj(com.google.android.libraries.navigation.internal.aer.aw awVar, com.google.android.libraries.navigation.internal.aer.r rVar, de deVar) {
        this.f18752a = awVar;
        this.f18753b = rVar;
        this.f18754c = deVar;
    }

    public final com.google.android.libraries.navigation.internal.aer.r a() {
        return this.f18754c.f18740a.f18461a;
    }

    public final void b(com.google.android.libraries.navigation.internal.aer.r rVar) {
        boolean z6;
        this.f18753b = rVar;
        if (rVar == com.google.android.libraries.navigation.internal.aer.r.READY || rVar == com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE) {
            z6 = true;
        } else if (rVar != com.google.android.libraries.navigation.internal.aer.r.IDLE) {
            return;
        } else {
            z6 = false;
        }
        this.f18755d = z6;
    }
}
