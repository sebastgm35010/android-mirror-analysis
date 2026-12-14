package com.google.android.libraries.navigation.internal.vg;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.SystemClock;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
final class a extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f37976a;

    public a(c cVar) {
        this.f37976a = cVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(@NonNull Network network) {
        this.f37976a.f37987c.add(network);
        this.f37976a.f37986b = SystemClock.elapsedRealtime();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(@NonNull Network network) {
        this.f37976a.f37987c.remove(network);
        if (this.f37976a.f37987c.isEmpty()) {
            this.f37976a.f37986b = 0L;
        }
    }
}
