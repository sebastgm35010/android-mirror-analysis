package com.google.android.libraries.navigation.internal.jw;

import android.content.Context;
import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
public final class ah implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27123a;

    public ah(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f27123a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f27123a.a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("UserEventReporterModule.getAccessibilityState");
        try {
            com.google.android.libraries.navigation.internal.ys.d dVarA = com.google.android.libraries.navigation.internal.ma.a.a(context);
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.navigation.internal.ael.j.d(dVarA);
            return dVarA;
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
    }
}
