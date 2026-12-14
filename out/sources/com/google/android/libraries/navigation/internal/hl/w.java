package com.google.android.libraries.navigation.internal.hl;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.ac;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25958c;

    public w(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3) {
        this.f25956a = aVar;
        this.f25957b = aVar2;
        this.f25958c = aVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        final v vVar = new v(((com.google.android.libraries.navigation.internal.mz.h) this.f25956a).a(), (com.google.android.libraries.navigation.internal.ir.e) this.f25957b.a(), ((com.google.android.libraries.navigation.internal.p003if.f) this.f25958c).a());
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MapEnvironmentImpl - startupScheduler.init");
        try {
            if (vVar.f25949h.getCount() == 0) {
                vVar.f25944c.a();
                vVar.f25949h = new CountDownLatch(1);
            }
            vVar.f25947f.a();
            com.google.android.libraries.navigation.internal.ir.e eVar = vVar.f25943b;
            fv fvVar = new fv();
            fvVar.b(b.class, new x(b.class, vVar, ap.UI_THREAD));
            eVar.c(vVar, fvVar.a());
            vVar.f25951j.b().l(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.o
                @Override // java.lang.Runnable
                public final void run() {
                    v vVar2 = vVar;
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.onClientParametersUpdated");
                    try {
                        if (com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler received ClientParameters update") != null) {
                            Trace.endSection();
                        }
                        vVar2.f();
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        if (dVarB2 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
            }), ac.INSTANCE);
            if (dVarB != null) {
                Trace.endSection();
            }
            return vVar;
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
