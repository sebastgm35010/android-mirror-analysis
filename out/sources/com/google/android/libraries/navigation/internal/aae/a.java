package com.google.android.libraries.navigation.internal.aae;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
final class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f6129a;

    public a(d dVar) {
        this.f6129a = dVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f6129a.f6137j) {
            try {
                com.google.android.libraries.navigation.internal.aad.p.f(d.f6131d, 3);
                d dVar = this.f6129a;
                IInterface iInterfaceA = dVar.a(iBinder);
                com.google.android.libraries.navigation.internal.aad.s.j(iInterfaceA);
                dVar.f6138k = iInterfaceA;
                this.f6129a.f6139l = 3;
                while (!this.f6129a.f6134g.isEmpty()) {
                    d dVar2 = this.f6129a;
                    dVar2.f6133f.execute((Runnable) dVar2.f6134g.poll());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f6129a.f6137j) {
            com.google.android.libraries.navigation.internal.aad.p.f(d.f6131d, 3);
            d dVar = this.f6129a;
            dVar.f6138k = null;
            dVar.f6139l = 2;
        }
    }
}
