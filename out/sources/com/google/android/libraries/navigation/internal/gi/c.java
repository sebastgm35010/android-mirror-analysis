package com.google.android.libraries.navigation.internal.gi;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
final class c implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f24969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f24970b;

    public c(e eVar, f fVar) {
        this.f24970b = fVar;
        this.f24969a = eVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.libraries.navigation.internal.lp.b aVar;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.auth.IApiTokenService");
            aVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lp.b ? (com.google.android.libraries.navigation.internal.lp.b) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lp.a(iBinder);
        }
        this.f24969a.f24975c.execute(new b(this, aVar, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
