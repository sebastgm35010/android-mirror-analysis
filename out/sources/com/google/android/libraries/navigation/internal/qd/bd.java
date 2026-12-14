package com.google.android.libraries.navigation.internal.qd;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f33358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f33359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.qe.c f33360c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33361d = false;

    public bd(bi biVar, com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f33358a = biVar;
        this.f33359b = aVar;
    }

    final synchronized com.google.android.libraries.navigation.internal.qe.c a() {
        if (this.f33361d) {
            return this.f33360c;
        }
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GST - getOrInitializeCache");
            try {
                com.google.android.libraries.navigation.internal.qe.a aVar = (com.google.android.libraries.navigation.internal.qe.a) this.f33359b.a();
                bi biVar = this.f33358a;
                this.f33360c = aVar.b(biVar.f33377d, biVar.f33383j);
                if (dVarB != null) {
                    Trace.endSection();
                }
                this.f33361d = true;
                return this.f33360c;
            } catch (Throwable th) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f33361d = true;
            throw th3;
        }
    }
}
