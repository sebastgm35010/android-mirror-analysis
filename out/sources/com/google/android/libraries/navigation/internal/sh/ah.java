package com.google.android.libraries.navigation.internal.sh;

import android.app.Application;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.google.android.libraries.navigation.internal.acv.al;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ah implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35431c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35432d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sh.ah");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f35433e = {2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BluetoothA2dp f35434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35435b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Application f35436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f35437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final BluetoothAdapter f35438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f35439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final BroadcastReceiver f35440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final BluetoothProfile.ServiceListener f35441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ag f35442l;

    public ah(Application application, com.google.android.libraries.navigation.internal.ir.e eVar) {
        ag agVar = new ag(application);
        BluetoothAdapter defaultAdapter = agVar.a() ? BluetoothAdapter.getDefaultAdapter() : null;
        this.f35440j = new ae(this);
        this.f35441k = new af(this);
        this.f35436f = application;
        this.f35437g = eVar;
        this.f35442l = agVar;
        this.f35438h = defaultAdapter;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final synchronized void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        this.f35439i = false;
        if (this.f35442l.a()) {
            if (cVar.f34813b != al.DRIVE) {
                return;
            }
            BluetoothAdapter bluetoothAdapter = this.f35438h;
            if (bluetoothAdapter != null) {
                try {
                    bluetoothAdapter.getProfileProxy(this.f35436f, this.f35441k, 2);
                    this.f35435b = 0;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
                    intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                    this.f35436f.registerReceiver(this.f35440j, intentFilter);
                    this.f35439i = true;
                } catch (SecurityException e7) {
                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f35432d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1678)).o();
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final synchronized void b(boolean z6) {
        BluetoothA2dp bluetoothA2dp;
        try {
            if (this.f35439i) {
                this.f35439i = false;
                this.f35436f.unregisterReceiver(this.f35440j);
                BluetoothAdapter bluetoothAdapter = this.f35438h;
                if (bluetoothAdapter != null && (bluetoothA2dp = this.f35434a) != null) {
                    bluetoothAdapter.closeProfileProxy(2, bluetoothA2dp);
                }
                this.f35434a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        List<BluetoothDevice> arrayList = new ArrayList<>();
        BluetoothA2dp bluetoothA2dp = this.f35434a;
        if (bluetoothA2dp != null) {
            try {
                arrayList = bluetoothA2dp.getDevicesMatchingConnectionStates(f35433e);
            } catch (NullPointerException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1677)).p("bluetoothA2dp.getDevicesMatchingConnectionStates threw an NPE. See b/34821865.");
                return;
            }
        }
        int i7 = this.f35435b;
        int size = arrayList.size();
        this.f35435b = size;
        if (size > i7) {
            this.f35437g.a(com.google.android.libraries.navigation.internal.sk.a.f35657a);
        }
    }
}
