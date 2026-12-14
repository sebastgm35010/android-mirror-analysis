package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final UUID f58714t = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final UUID f58715u = UUID.fromString("0000180F-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final UUID f58716v = UUID.fromString("00002A19-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final UUID f58717w = UUID.fromString("00001801-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final UUID f58718x = UUID.fromString("00002A05-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Context f58719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final AbstractC0310b f58720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    x5.a f58721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    x5.b f58722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final BroadcastReceiver f58723s;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            BluetoothDevice bluetoothDeviceW0 = b.this.f58720p.w0();
            if (bluetoothDeviceW0 == null || bluetoothDevice == null || !bluetoothDevice.getAddress().equals(bluetoothDeviceW0.getAddress())) {
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", 0);
            b.this.p(3, "[Broadcast] Action received: android.bluetooth.device.action.PAIRING_REQUEST, pairing variant: " + y5.a.b(intExtra) + " (" + intExtra + ")");
            b.this.q(bluetoothDevice, intExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: no.nordicsemi.android.ble.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0310b extends BleManagerHandler {
        protected AbstractC0310b() {
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected /* bridge */ /* synthetic */ void A1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.A1(bluetoothGatt, bluetoothGattCharacteristic);
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected /* bridge */ /* synthetic */ void B1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.B1(bluetoothGatt, bluetoothGattCharacteristic);
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected /* bridge */ /* synthetic */ void C0() {
            super.C0();
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected /* bridge */ /* synthetic */ void C1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.C1(bluetoothGatt, bluetoothGattCharacteristic);
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected /* bridge */ /* synthetic */ void J1(BluetoothGatt bluetoothGatt, int i7) {
            super.J1(bluetoothGatt, i7);
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected /* bridge */ /* synthetic */ void z1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.z1(bluetoothGatt, bluetoothGattCharacteristic);
        }
    }

    public b(Context context) {
        this(context, new Handler(Looper.getMainLooper()));
    }

    protected g1 A(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i7) {
        return u0.s(bluetoothGattCharacteristic, bArr, i7).y(this.f58720p);
    }

    public final k0 g(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            return u0.e(bluetoothDevice).J(y()).y(this.f58720p);
        }
        throw new NullPointerException("Bluetooth device not specified");
    }

    protected g1 h(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return u0.m(bluetoothGattCharacteristic).y(this.f58720p);
    }

    public final l0 i() {
        return u0.g().y(this.f58720p);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g1 j(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return u0.n(bluetoothGattCharacteristic).y(this.f58720p);
    }

    public final int k() {
        return this.f58720p.y0();
    }

    protected final Context l() {
        return this.f58719o;
    }

    protected abstract AbstractC0310b m();

    protected int n(boolean z6) {
        return z6 ? 1600 : 300;
    }

    public final boolean o() {
        return this.f58720p.c1();
    }

    public void p(int i7, String str) {
    }

    protected void q(BluetoothDevice bluetoothDevice, int i7) {
    }

    protected void r(int i7) {
        this.f58720p.L1(i7);
    }

    protected void s() {
        u0.q().y(this.f58720p).G(this.f58720p.v0()).h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public p0 t(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return u0.r(bluetoothGattCharacteristic).y(this.f58720p);
    }

    protected n0 u(int i7) {
        return u0.p(i7).y(this.f58720p);
    }

    public final void v(x5.a aVar) {
        this.f58721q = aVar;
    }

    public final void w(x5.b bVar) {
        this.f58722r = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d1 x(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return this.f58720p.z0(bluetoothGattCharacteristic);
    }

    protected boolean y() {
        return false;
    }

    protected abstract boolean z();

    public b(Context context, Handler handler) {
        a aVar = new a();
        this.f58723s = aVar;
        this.f58719o = context;
        AbstractC0310b abstractC0310bM = m();
        this.f58720p = abstractC0310bM;
        abstractC0310bM.A0(this, handler);
        context.registerReceiver(aVar, new IntentFilter("android.bluetooth.device.action.PAIRING_REQUEST"));
    }
}
