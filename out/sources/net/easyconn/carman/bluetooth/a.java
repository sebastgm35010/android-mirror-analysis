package net.easyconn.carman.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import s1.d;
import t1.e;
import t1.f;

/* JADX INFO: loaded from: classes7.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.easyconn.carman.bluetooth.callback.b f53942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f53943b = new e(new C0276a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f53944c;

    /* JADX INFO: renamed from: net.easyconn.carman.bluetooth.a$a, reason: collision with other inner class name */
    class C0276a implements net.easyconn.carman.bluetooth.callback.a {
        C0276a() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
            IDevice iDeviceC = f.c(bluetoothDevice, bArr);
            if (iDeviceC == null || a.this.f53944c.o()) {
                return;
            }
            boolean zX = a.this.f53944c.X(iDeviceC);
            if (zX && a.this.f53944c.k() == 0) {
                a.this.f53944c.V(iDeviceC);
            }
            a.this.f53942a.d().onScanDevice(iDeviceC, zX);
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void b(int i7) {
            a.this.f53942a.d().onStartScan();
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void onScanError(String str) {
            a.this.f53942a.d().onScanError(str);
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void onStopScan() {
            a.this.f53942a.d().onStopScan();
        }
    }

    a(Context context, net.easyconn.carman.bluetooth.callback.b bVar) {
        this.f53942a = bVar;
        this.f53944c = new d(context, bVar);
    }

    void c(int i7) {
        this.f53944c.W(i7);
    }

    public void d(IDevice iDevice) {
        if (this.f53944c.k() == 0) {
            this.f53944c.Y(iDevice);
        } else {
            this.f53942a.d().onError(new IErrorEvent(v1.a.ERROR_CONNECTING));
        }
    }

    void e(boolean z6) {
        this.f53944c.a0(z6);
    }

    IDevice f() {
        return this.f53944c.d0();
    }

    IDevice g() {
        return this.f53944c.e0();
    }

    void h(boolean z6) {
        this.f53943b.d(z6);
    }

    public void i() {
        this.f53943b.e();
        this.f53944c.k0();
    }

    void j(int i7) {
        this.f53944c.D(i7);
    }

    public void k() {
        this.f53944c.l0();
    }

    void l(byte[] bArr, int i7) {
        this.f53944c.m0(bArr, i7);
    }

    void m(boolean z6) {
        if (z6) {
            this.f53944c.b0();
        } else {
            this.f53944c.Z();
        }
    }

    final void n() {
        this.f53943b.f();
    }

    final void o() {
        this.f53943b.g();
    }

    final void p() {
        this.f53943b.h();
    }
}
