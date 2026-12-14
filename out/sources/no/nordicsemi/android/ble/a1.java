package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a1 extends u0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Runnable f58712n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected long f58713o;

    a1(u0.a aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(BluetoothDevice bluetoothDevice) {
        this.f58712n = null;
        if (this.f58835m) {
            return;
        }
        t(bluetoothDevice, -5);
        this.f58823a.c(this);
    }

    a1 A(v0 v0Var) {
        super.y(v0Var);
        return this;
    }

    @Override // no.nordicsemi.android.ble.u0
    public final void h() {
        super.h();
    }

    @Override // no.nordicsemi.android.ble.u0
    void t(BluetoothDevice bluetoothDevice, int i7) {
        if (!this.f58835m) {
            this.f58824b.a(this.f58712n);
            this.f58712n = null;
        }
        super.t(bluetoothDevice, i7);
    }

    @Override // no.nordicsemi.android.ble.u0
    void u() {
        if (!this.f58835m) {
            this.f58824b.a(this.f58712n);
            this.f58712n = null;
        }
        super.u();
    }

    @Override // no.nordicsemi.android.ble.u0
    void v(final BluetoothDevice bluetoothDevice) {
        if (this.f58713o > 0) {
            Runnable runnable = new Runnable() { // from class: no.nordicsemi.android.ble.z0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58842b.k(bluetoothDevice);
                }
            };
            this.f58712n = runnable;
            this.f58824b.postDelayed(runnable, this.f58713o);
        }
        super.v(bluetoothDevice);
    }

    @Override // no.nordicsemi.android.ble.u0
    boolean w(BluetoothDevice bluetoothDevice) {
        if (!this.f58835m) {
            this.f58824b.a(this.f58712n);
            this.f58712n = null;
        }
        return super.w(bluetoothDevice);
    }
}
