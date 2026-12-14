package com.google.android.apps.gmm.base.service.workmanager;

import android.content.Context;
import androidx.tracing.Trace;
import androidx.work.WorkManager;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.j;
import com.google.android.libraries.navigation.internal.nk.d;
import com.google.android.libraries.navigation.internal.nk.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2304a;

    public a(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f2304a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final WorkManager a() {
        Context context = (Context) this.f2304a.a();
        d dVarB = e.b("WorkManagerModule.providesWorkManager");
        try {
            WorkManager workManager = WorkManager.getInstance(context);
            if (dVarB != null) {
                Trace.endSection();
            }
            j.d(workManager);
            return workManager;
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
