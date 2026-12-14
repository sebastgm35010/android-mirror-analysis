package net.easyconn.carman.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.bluetooth.bean.IWrcDevice;
import t1.e;
import t1.f;

/* JADX INFO: loaded from: classes7.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.easyconn.carman.bluetooth.callback.b f53990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f53991b = new e(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u1.c f53992c;

    class a implements net.easyconn.carman.bluetooth.callback.a {
        a() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
            IDevice iDeviceD = f.d(bluetoothDevice, bArr);
            if (iDeviceD == null || c.this.f53992c.o()) {
                return;
            }
            boolean zS = c.this.f53992c.S(iDeviceD);
            if (zS && c.this.f53992c.k() == 0) {
                c.this.f53992c.R(iDeviceD);
            }
            c.this.f53990a.i().onScanDevice(iDeviceD, zS);
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void b(int i7) {
            c.this.f53990a.i().onStartScan();
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void onScanError(String str) {
            c.this.f53990a.i().onScanError(str);
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void onStopScan() {
            c.this.f53990a.i().onStopScan();
        }
    }

    c(Context context, net.easyconn.carman.bluetooth.callback.b bVar) {
        this.f53990a = bVar;
        this.f53992c = new u1.c(context, bVar);
    }

    public void c(IDevice iDevice) {
        if (this.f53992c.k() == 0) {
            this.f53992c.T(iDevice);
        } else {
            this.f53990a.d().onError(new IErrorEvent(v1.a.ERROR_CONNECTING));
        }
    }

    void d(boolean z6) {
        this.f53992c.U(z6);
    }

    IWrcDevice e() {
        IDevice iDeviceV = this.f53992c.V();
        if (iDeviceV != null) {
            return new IWrcDevice(iDeviceV);
        }
        return null;
    }

    IWrcDevice f() {
        IDevice iDeviceW = this.f53992c.W();
        if (iDeviceW != null) {
            return new IWrcDevice(iDeviceW);
        }
        return null;
    }

    void g(boolean z6) {
        this.f53991b.d(z6);
    }

    public void h() {
        this.f53991b.e();
        this.f53992c.Y();
    }

    final void i() {
        this.f53991b.f();
    }

    final void j() {
        this.f53991b.g();
    }

    final void k() {
        this.f53991b.h();
    }
}
