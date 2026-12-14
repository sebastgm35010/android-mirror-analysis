package com.google.android.libraries.navigation.internal.wf;

import android.content.Context;
import android.content.IntentFilter;
import androidx.core.content.ContextCompat;
import com.google.android.libraries.navigation.RoadSnappedLocationProvider;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class fv implements RoadSnappedLocationProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f38537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uy.d f38538b;

    public fv(com.google.android.libraries.navigation.internal.uy.d dVar, Context context, com.google.android.libraries.navigation.internal.ir.b bVar, ScheduledExecutorService scheduledExecutorService) {
        this.f38538b = dVar;
        this.f38537a = new g(context, bVar, new h(context), scheduledExecutorService);
    }

    @Override // com.google.android.libraries.navigation.RoadSnappedLocationProvider
    public final synchronized void addLocationListener(RoadSnappedLocationProvider.LocationListener locationListener) {
        try {
            try {
                c cVar = this.f38537a;
                if (((g) cVar).f38550d.compareAndSet(false, true)) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.libraries.navigation.EVENT_TRACK_HANDSHAKE_DRIVER");
                    intentFilter.addAction("com.google.android.libraries.navigation.EVENT_TRACK_START_RECORDING");
                    intentFilter.addAction("com.google.android.libraries.navigation.EVENT_TRACK_STOP_RECORDING");
                    intentFilter.addAction("com.google.android.libraries.navigation.EVENT_TRACK_COLLECT_DUMP");
                    try {
                        ContextCompat.registerReceiver(((g) cVar).f38548b, ((g) cVar).f38552f, intentFilter, 4);
                        ((g) cVar).c();
                    } catch (RuntimeException unused) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1930)).p("Failed to start receiver.");
                    }
                }
                this.f38538b.b(new fu(locationListener));
            } catch (Error e7) {
                e = e7;
                com.google.android.libraries.navigation.environment.b.c(e);
                throw e;
            }
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.navigation.RoadSnappedLocationProvider
    public final synchronized void removeLocationListener(RoadSnappedLocationProvider.LocationListener locationListener) {
        try {
            this.f38537a.a();
            this.f38538b.c(new fu(locationListener));
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.RoadSnappedLocationProvider
    public final void resetFreeNav() {
        try {
            this.f38538b.a();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
