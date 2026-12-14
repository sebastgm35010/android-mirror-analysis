package com.google.android.libraries.navigation.internal.il;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26521a;

    public k(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26521a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("fetch getPseudonymousIdToken");
            try {
                com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                if (dVarB == null) {
                    return aVar;
                }
                Trace.endSection();
                return aVar;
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
        } catch (Exception unused) {
            return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
    }
}
