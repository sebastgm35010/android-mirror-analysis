package com.google.android.libraries.navigation.internal.kz;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class g implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f28174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28175b;

    public g(k kVar, int i7) {
        this.f28174a = kVar;
        this.f28175b = i7;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i7;
        int i8;
        if (iBinder != null) {
            synchronized (this.f28174a.f28185e) {
                try {
                    k kVar = this.f28174a;
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                    kVar.f28186f = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof as)) ? new ar(iBinder) : (as) iInterfaceQueryLocalInterface;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f28174a.F(0, this.f28175b);
            return;
        }
        k kVar2 = this.f28174a;
        synchronized (kVar2.f28184d) {
            i7 = kVar2.f28189i;
        }
        if (i7 == 3) {
            kVar2.f28194n = true;
            i8 = 5;
        } else {
            i8 = 4;
        }
        Handler handler = kVar2.f28183c;
        handler.sendMessage(handler.obtainMessage(i8, kVar2.f28196p.get(), 16));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        k kVar;
        synchronized (this.f28174a.f28185e) {
            kVar = this.f28174a;
            kVar.f28186f = null;
        }
        int i7 = this.f28175b;
        Handler handler = kVar.f28183c;
        handler.sendMessage(handler.obtainMessage(6, i7, 1));
    }
}
