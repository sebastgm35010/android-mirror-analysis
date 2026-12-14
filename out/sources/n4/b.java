package n4;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final b f53589i0 = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f53590b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final List f53591f0 = new ArrayList();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f53592g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f53593h0;

    private b() {
    }

    public static b a() {
        return f53589i0;
    }

    public boolean b() {
        return this.f53590b.get();
    }

    public void c(List list) {
        synchronized (this.f53591f0) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) it.next();
                    if (!this.f53591f0.contains(bluetoothDevice)) {
                        this.f53591f0.add(bluetoothDevice);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z6) {
        this.f53593h0 = z6;
    }

    public boolean e() {
        if (!this.f53590b.get()) {
            net.easyconn.carman.j.i().n(this);
            net.easyconn.carman.j.i().f(this);
            return true;
        }
        L.e("BluetoothSdpConnectRunnable", "skip by running! device count:" + this.f53591f0.size());
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f53590b.set(true);
        try {
            try {
                L.d("BluetoothSdpConnectRunnable", "run ->>> mBuildNetFinishResult:" + this.f53593h0 + ", sDevices:" + this.f53591f0);
                ArrayList arrayList = new ArrayList(this.f53591f0);
                boolean z6 = this.f53593h0;
                Application applicationA = x.a();
                String strG = f2.a.g(applicationA);
                String strI = f2.a.i();
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) arrayList.get(i7);
                    if (!z6) {
                        JSONObject jSONObjectK = m.k(applicationA, bluetoothDevice, strG, this.f53592g0, strI);
                        if (jSONObjectK != null) {
                            int iOptInt = jSONObjectK.optInt("status", -100);
                            if (iOptInt != 0) {
                                if (iOptInt == 1) {
                                    m.s(applicationA, bluetoothDevice, jSONObjectK);
                                    break;
                                }
                            } else {
                                L.d("BluetoothSdpConnectRunnable", "network build success wait MDNS");
                                h0.k(applicationA).m().f57155m.r0(true);
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        m.z(applicationA, bluetoothDevice);
                    }
                }
                this.f53590b.set(false);
                synchronized (this.f53591f0) {
                    this.f53591f0.clear();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
                this.f53590b.set(false);
                synchronized (this.f53591f0) {
                    this.f53591f0.clear();
                }
            }
        } catch (Throwable th) {
            this.f53590b.set(false);
            synchronized (this.f53591f0) {
                this.f53591f0.clear();
                throw th;
            }
        }
    }
}
