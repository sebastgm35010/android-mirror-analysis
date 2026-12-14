package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
public final class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35020a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f35021b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f35022c;

    public bk(com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f35022c = eVar;
    }

    public final void a(com.google.android.libraries.navigation.internal.re.d dVar) {
        com.google.android.libraries.navigation.internal.rf.b bVarB = dVar.b();
        com.google.android.libraries.navigation.internal.rf.a aVarA = dVar.a();
        if (bVarB != null) {
            long j7 = this.f35021b;
            long j8 = bVarB.f34039f;
            int i7 = bVarB.f34034a.f21078f;
            if (j8 != j7) {
                this.f35021b = j8;
                this.f35020a = i7;
            } else if (i7 != this.f35020a) {
                this.f35020a = i7;
            }
            this.f35022c.a(bVarB);
        }
        if (aVarA != null) {
            this.f35022c.a(aVarA);
        }
    }
}
