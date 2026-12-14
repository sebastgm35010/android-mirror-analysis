package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import no.nordicsemi.android.ble.data.Data;

/* JADX INFO: loaded from: classes8.dex */
public class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u5.b f58733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j0 f58734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58735c = 0;

    d1(j0 j0Var) {
        this.f58734b = j0Var;
    }

    d1 b() {
        this.f58733a = null;
        return this;
    }

    boolean d(byte[] bArr) {
        return true;
    }

    void e(final BluetoothDevice bluetoothDevice, byte[] bArr) {
        final u5.b bVar = this.f58733a;
        if (bVar == null) {
            return;
        }
        final Data data = new Data(bArr);
        this.f58734b.post(new Runnable() { // from class: no.nordicsemi.android.ble.c1
            @Override // java.lang.Runnable
            public final void run() {
                bVar.a(bluetoothDevice, data);
            }
        });
    }

    public d1 f(u5.b bVar) {
        this.f58733a = bVar;
        return this;
    }
}
