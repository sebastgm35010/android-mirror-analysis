package com.google.android.libraries.navigation.internal.hl;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.ir.l {
    public x(Class cls, v vVar, ap apVar) {
        super(cls, vVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        v vVar = (v) this.f26733b;
        if (com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler received OnFragmentTransitionComplete") != null) {
            Trace.endSection();
        }
        vVar.g();
        vVar.e();
        if (com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.onFragmentTransitionComplete - unleashStartupCompleteTasks") != null) {
            Trace.endSection();
        }
        vVar.f25943b.a(new a());
    }
}
