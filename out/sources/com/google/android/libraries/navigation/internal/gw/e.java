package com.google.android.libraries.navigation.internal.gw;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class e implements aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f25317a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f25320d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f25322f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConnectivityManager.NetworkCallback f25318b = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f25321e = Executors.newSingleThreadScheduledExecutor();

    public e(ConnectivityManager connectivityManager, t tVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f25317a = connectivityManager;
        this.f25322f = tVar;
        this.f25320d = bVar;
    }

    public final void a() {
        long jC = this.f25319c - this.f25320d.c();
        this.f25321e.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.d
            @Override // java.lang.Runnable
            public final void run() {
                e eVar = this.f25316a;
                if (eVar.f25319c - eVar.f25320d.c() > 0) {
                    eVar.a();
                    return;
                }
                eVar.f25320d.c();
                try {
                    ConnectivityManager.NetworkCallback networkCallback = eVar.f25318b;
                    if (networkCallback != null) {
                        eVar.f25317a.unregisterNetworkCallback(networkCallback);
                    }
                    eVar.f25318b = null;
                } catch (RuntimeException e7) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 559)).s("Failed to unregister network. The exception is ignored: %s", e7.getMessage());
                }
            }
        }, jC, TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.libraries.navigation.internal.gw.aj
    public final boolean b() {
        return this.f25322f.a();
    }

    @Override // com.google.android.libraries.navigation.internal.gw.aj
    public final void c() {
        this.f25321e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.c
            @Override // java.lang.Runnable
            public final void run() {
                NetworkCapabilities networkCapabilities;
                e eVar = this.f25315a;
                eVar.f25319c = eVar.f25320d.c() + 30000;
                if (eVar.f25318b != null) {
                    return;
                }
                eVar.f25320d.c();
                ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback();
                eVar.f25318b = networkCallback;
                Network activeNetwork = eVar.f25317a.getActiveNetwork();
                if (activeNetwork != null && ((networkCapabilities = eVar.f25317a.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasTransport(0))) {
                    eVar.f25317a.reportNetworkConnectivity(activeNetwork, false);
                }
                try {
                    eVar.f25317a.requestNetwork(new NetworkRequest.Builder().addCapability(12).addTransportType(0).build(), networkCallback);
                } catch (RuntimeException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 557)).p("Cannot request mobile network, keeping on wifi");
                }
                eVar.a();
            }
        });
    }
}
