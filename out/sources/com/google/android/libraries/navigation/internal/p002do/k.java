package com.google.android.libraries.navigation.internal.p002do;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.google.android.apps.gmm.location.navigation.ao;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ir.e;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.qj.c;
import com.google.android.libraries.navigation.internal.yc.fv;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f23076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f23077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f23078c;

    public k(e eVar, Context context, com.google.android.libraries.navigation.internal.fl.a aVar, BluetoothAdapter bluetoothAdapter) {
        this.f23076a = eVar;
        this.f23078c = new n(new j(this), context, aVar, bluetoothAdapter);
    }

    public final void a(az azVar) {
        n nVar = this.f23078c;
        nVar.f23085d = azVar.f23027a;
        nVar.a();
    }

    public final void b(a aVar) {
        c.f33756g.f();
        this.f23077b = aVar;
        ao.a(aVar, 15, true);
        fv fvVar = new fv();
        fvVar.b(az.class, new l(az.class, this, ap.LOCATION_SENSORS));
        this.f23076a.c(this, fvVar.a());
        n nVar = this.f23078c;
        nVar.f23083b = true;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            return;
        }
        nVar.f23082a.registerReceiver(nVar.f23086e, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"), null, new Handler(looperMyLooper));
        nVar.a();
    }

    public final void c() {
        c.f33756g.f();
        this.f23076a.e(this);
        n nVar = this.f23078c;
        nVar.f23083b = false;
        nVar.f23082a.unregisterReceiver(nVar.f23086e);
        nVar.a();
        if (nVar.f23084c) {
            nVar.f23087f.a(21);
        }
        this.f23077b = null;
    }
}
