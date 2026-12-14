package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ah f31319a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31321c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.l f31323e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31320b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.m f31322d = new com.google.android.libraries.navigation.internal.nu.m();

    public final void a() {
        synchronized (this.f31320b) {
            try {
                ah ahVar = this.f31319a;
                if (ahVar != null) {
                    ahVar.D(64);
                    this.f31319a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ah ahVar) {
        synchronized (this.f31320b) {
            if (ahVar != null) {
                try {
                    this.f31319a = ahVar;
                    ahVar.C(64);
                    this.f31319a.l(this.f31323e);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
