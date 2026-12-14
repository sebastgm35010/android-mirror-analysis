package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 extends y0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f58783o;

    n0(u0.a aVar, int i7) {
        super(aVar);
        i7 = i7 < 23 ? 23 : i7;
        this.f58783o = i7 > 517 ? 517 : i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(BluetoothDevice bluetoothDevice, int i7) {
        Object obj = this.f58840n;
        if (obj != null) {
            ((u5.d) obj).a(bluetoothDevice, i7);
        }
    }

    int B() {
        return this.f58783o;
    }

    void D(final BluetoothDevice bluetoothDevice, final int i7) {
        this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58778b.C(bluetoothDevice, i7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // no.nordicsemi.android.ble.u0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public n0 y(v0 v0Var) {
        super.y(v0Var);
        return this;
    }

    public n0 F(u5.d dVar) {
        super.z(dVar);
        return this;
    }
}
