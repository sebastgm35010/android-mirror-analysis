package com.google.android.libraries.navigation.internal.gc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
public class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24727a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gc.b");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f24728b;

    public b(e eVar) {
        this.f24728b = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ConnectivityChangeReceiver.onReceive");
        try {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                this.f24728b.a().b();
                this.f24728b.g();
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) f24727a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(477)).p("ConnectivityChangeReceiver should be only registered to CONNECTIVITY_ACTION!");
            }
            if (dVarB != null) {
                Trace.endSection();
            }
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
