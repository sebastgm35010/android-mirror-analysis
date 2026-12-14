package com.google.android.libraries.navigation.internal.kb;

import android.app.Application;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.hl.u;
import com.google.android.libraries.navigation.internal.hl.v;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27308d;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f27305a = aVar;
        this.f27306b = aVar2;
        this.f27307c = aVar3;
        this.f27308d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        final b bVar = new b();
        final Application application = (Application) ((com.google.android.libraries.navigation.internal.ael.g) this.f27305a).f18183a;
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f27307c).a();
        v vVar = (v) this.f27308d.a();
        final com.google.android.libraries.navigation.internal.aff.a aVar = this.f27306b;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DeviceBootCountImpl.init");
        try {
            vVar.d(new Runnable() { // from class: com.google.android.libraries.navigation.internal.kb.a
                @Override // java.lang.Runnable
                public final void run() {
                    b bVar2 = bVar;
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("DeviceBootCountImpl.bootCountTask");
                    try {
                        bVar2.f27304a.d(com.google.android.libraries.navigation.internal.ya.a.f39427a);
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
            }, blVarA, u.ON_STARTUP_FULLY_COMPLETE);
            if (dVarB != null) {
                Trace.endSection();
            }
            return bVar;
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
