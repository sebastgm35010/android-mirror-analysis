package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import java.util.Arrays;
import no.nordicsemi.android.ble.data.Data;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 extends y0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final v5.a f58753v = new v5.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private v5.a f58754o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte[] f58755p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f58756q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f58757r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f58758s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f58759t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f58760u;

    g1(u0.a aVar) {
        this(aVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(BluetoothDevice bluetoothDevice, byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(BluetoothDevice bluetoothDevice) {
        Object obj = this.f58840n;
        if (obj != null) {
            ((u5.c) obj).a(bluetoothDevice, new Data(this.f58755p));
        }
    }

    byte[] C(int i7) {
        byte[] bArr;
        v5.a aVar = this.f58754o;
        if (aVar == null || (bArr = this.f58755p) == null) {
            this.f58760u = true;
            byte[] bArr2 = this.f58755p;
            this.f58757r = bArr2;
            return bArr2;
        }
        int i8 = this.f58756q != 4 ? i7 - 3 : i7 - 12;
        byte[] bArrA = this.f58758s;
        if (bArrA == null) {
            bArrA = aVar.a(bArr, this.f58759t, i8);
        }
        if (bArrA != null) {
            this.f58758s = this.f58754o.a(this.f58755p, this.f58759t + 1, i8);
        }
        if (this.f58758s == null) {
            this.f58760u = true;
        }
        this.f58757r = bArrA;
        return bArrA;
    }

    int D() {
        return this.f58756q;
    }

    boolean E() {
        return !this.f58760u;
    }

    boolean H(final BluetoothDevice bluetoothDevice, final byte[] bArr) {
        this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58741b.F(bluetoothDevice, bArr);
            }
        });
        this.f58759t++;
        if (this.f58760u) {
            this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.f1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58748b.G(bluetoothDevice);
                }
            });
        }
        return Arrays.equals(bArr, this.f58757r);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // no.nordicsemi.android.ble.u0
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public g1 y(v0 v0Var) {
        super.y(v0Var);
        return this;
    }

    public g1 J() {
        this.f58754o = f58753v;
        return this;
    }

    public g1 K(u5.c cVar) {
        super.z(cVar);
        return this;
    }

    g1(u0.a aVar, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(aVar, bluetoothGattCharacteristic);
        this.f58759t = 0;
        this.f58755p = null;
        this.f58756q = 0;
        this.f58760u = true;
    }

    g1(u0.a aVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i7, int i8, int i9) {
        super(aVar, bluetoothGattCharacteristic);
        this.f58759t = 0;
        this.f58760u = false;
        this.f58755p = i0.a(bArr, i7, i8);
        this.f58756q = i9;
    }
}
