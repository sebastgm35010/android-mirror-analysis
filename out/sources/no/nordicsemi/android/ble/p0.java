package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import no.nordicsemi.android.ble.data.Data;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 extends y0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f58791o;

    p0(u0.a aVar) {
        super(aVar);
        this.f58791o = 0;
    }

    boolean B() {
        return this.f58791o > 0;
    }

    boolean D(byte[] bArr) {
        return true;
    }

    void E(final BluetoothDevice bluetoothDevice, byte[] bArr) {
        final u5.b bVar = (u5.b) this.f58840n;
        if (bVar == null) {
            return;
        }
        final Data data = new Data(bArr);
        this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.o0
            @Override // java.lang.Runnable
            public final void run() {
                bVar.a(bluetoothDevice, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // no.nordicsemi.android.ble.u0
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public p0 y(v0 v0Var) {
        super.y(v0Var);
        return this;
    }

    public p0 G(u5.b bVar) {
        super.z(bVar);
        return this;
    }

    p0(u0.a aVar, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(aVar, bluetoothGattCharacteristic);
        this.f58791o = 0;
    }
}
