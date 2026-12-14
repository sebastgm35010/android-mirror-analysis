package net.easyconn.carman.common.bluetoothpair;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class BluetoothReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static s f54793d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f54794e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54795a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f54796b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final net.easyconn.carman.b.AbstractC0272b f54797c = new a();

    class a extends net.easyconn.carman.b.AbstractC0272b {
        a() {
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityStop(Activity activity, int i7) {
            super.onActivityStop(activity, i7);
            if (net.easyconn.carman.b.n().q()) {
                return;
            }
            BluetoothReceiver.this.f54796b.clear();
            L.d("BluetoothReceiver", "background clear");
        }
    }

    public static void c(s sVar) {
        f54793d = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e() {
        p.N().C();
    }

    public List d() {
        return this.f54796b;
    }

    public synchronized void f(Context context) {
        try {
            if (!f54794e) {
                f54794e = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
                intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
                intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                intentFilter.addAction("android.bluetooth.device.action.FOUND");
                L.d("BluetoothReceiver", "registerBluetoothReceiver");
                if (Build.VERSION.SDK_INT >= 26) {
                    context.getApplicationContext().registerReceiver(this, intentFilter, 2);
                } else {
                    context.getApplicationContext().registerReceiver(this, intentFilter);
                }
                net.easyconn.carman.b.n().m(this.f54797c);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void g(Context context) {
        if (f54794e) {
            f54794e = false;
            try {
                context.getApplicationContext().unregisterReceiver(this);
            } catch (Exception e7) {
                L.e("BluetoothReceiver", e7.getMessage());
            }
            L.d("BluetoothReceiver", "unRegisterBluetoothReceiver");
            net.easyconn.carman.b.n().x(this.f54797c);
            this.f54796b.clear();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (p.f54834w) {
            String action = intent.getAction();
            Handler handlerM = p.N().M();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            L.d("BluetoothReceiver", "onReceive " + bluetoothDevice + ",name = " + bluetoothDevice);
            if (bluetoothDevice == null || f54793d == null || bluetoothDevice.getAddress() == null || !p.F(bluetoothDevice.getAddress(), f54793d.b())) {
                return;
            }
            if ("android.bluetooth.device.action.FOUND".equals(action)) {
                if (f54793d != null) {
                    p.d dVar = new p.d();
                    dVar.d(0);
                    dVar.c(bluetoothDevice);
                    EventBus.getDefault().post(new g2.a(1005, dVar));
                    return;
                }
                return;
            }
            if ("android.bluetooth.device.action.BOND_STATE_CHANGED".equals(action)) {
                if (f54793d != null) {
                    p.d dVar2 = new p.d();
                    dVar2.c(bluetoothDevice);
                    g2.a aVar = new g2.a(1005, dVar2);
                    int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
                    if (intExtra == 10) {
                        dVar2.d(1);
                    } else if (intExtra == 12 && bluetoothDevice.getBondState() == 12) {
                        dVar2.d(2);
                    }
                    EventBus.getDefault().post(aVar);
                    return;
                }
                return;
            }
            if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(action)) {
                this.f54796b.remove(bluetoothDevice);
                return;
            }
            if (!"android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
                if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action)) {
                    this.f54796b.add(bluetoothDevice);
                    handlerM.postDelayed(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            BluetoothReceiver.e();
                        }
                    }, 1000L);
                    return;
                }
                return;
            }
            int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", this.f54795a);
            if (intExtra2 == 10 || intExtra2 == 13) {
                this.f54796b.clear();
                L.d("BluetoothReceiver", "ACTION_STATE_CHANGED clear");
            }
        }
    }
}
