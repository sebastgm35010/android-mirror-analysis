package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y0 extends x0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Object f58840n;

    y0(u0.a aVar) {
        super(aVar);
    }

    public y0 z(Object obj) {
        this.f58840n = obj;
        return this;
    }

    y0(u0.a aVar, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(aVar, bluetoothGattCharacteristic);
    }
}
