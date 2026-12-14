package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.ConditionVariable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected v0 f58823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected j0 f58824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ConditionVariable f58825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a f58826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final BluetoothGattCharacteristic f58827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final BluetoothGattDescriptor f58828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    u5.a f58829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    u5.e f58830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    u5.a f58831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    u5.e f58832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f58833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f58834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f58835m;

    enum a {
        SET,
        CONNECT,
        DISCONNECT,
        CREATE_BOND,
        ENSURE_BOND,
        REMOVE_BOND,
        WRITE,
        NOTIFY,
        INDICATE,
        READ,
        WRITE_DESCRIPTOR,
        READ_DESCRIPTOR,
        BEGIN_RELIABLE_WRITE,
        EXECUTE_RELIABLE_WRITE,
        ABORT_RELIABLE_WRITE,
        ENABLE_NOTIFICATIONS,
        ENABLE_INDICATIONS,
        DISABLE_NOTIFICATIONS,
        DISABLE_INDICATIONS,
        WAIT_FOR_NOTIFICATION,
        WAIT_FOR_INDICATION,
        WAIT_FOR_READ,
        WAIT_FOR_WRITE,
        WAIT_FOR_CONDITION,
        SET_VALUE,
        SET_DESCRIPTOR_VALUE,
        READ_BATTERY_LEVEL,
        ENABLE_BATTERY_LEVEL_NOTIFICATIONS,
        DISABLE_BATTERY_LEVEL_NOTIFICATIONS,
        ENABLE_SERVICE_CHANGED_INDICATIONS,
        REQUEST_MTU,
        REQUEST_CONNECTION_PRIORITY,
        SET_PREFERRED_PHY,
        READ_PHY,
        READ_RSSI,
        REFRESH_CACHE,
        SLEEP
    }

    u0(a aVar) {
        this.f58826d = aVar;
        this.f58827e = null;
        this.f58828f = null;
        this.f58825c = new ConditionVariable(true);
    }

    static k0 e(BluetoothDevice bluetoothDevice) {
        return new k0(a.CONNECT, bluetoothDevice);
    }

    public static x0 f() {
        return new x0(a.CREATE_BOND);
    }

    static l0 g() {
        return new l0(a.DISCONNECT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(BluetoothDevice bluetoothDevice, int i7) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(BluetoothDevice bluetoothDevice) {
        u5.a aVar = this.f58829g;
        if (aVar != null) {
            aVar.a(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(BluetoothDevice bluetoothDevice) {
        u5.e eVar = this.f58830h;
        if (eVar != null) {
            eVar.a(bluetoothDevice);
        }
    }

    public static g1 m(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return new g1(a.DISABLE_NOTIFICATIONS, bluetoothGattCharacteristic);
    }

    public static g1 n(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return new g1(a.ENABLE_NOTIFICATIONS, bluetoothGattCharacteristic);
    }

    static g1 o() {
        return new g1(a.ENABLE_SERVICE_CHANGED_INDICATIONS);
    }

    public static n0 p(int i7) {
        return new n0(a.REQUEST_MTU, i7);
    }

    public static p0 q() {
        return new p0(a.READ_BATTERY_LEVEL);
    }

    public static p0 r(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return new p0(a.READ, bluetoothGattCharacteristic);
    }

    public static g1 s(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i7) {
        return new g1(a.WRITE, bluetoothGattCharacteristic, bArr, 0, bArr != null ? bArr.length : 0, i7);
    }

    public static x0 x() {
        return new x0(a.REMOVE_BOND);
    }

    public void h() {
        this.f58823a.b(this);
    }

    void t(final BluetoothDevice bluetoothDevice, final int i7) {
        if (this.f58835m) {
            return;
        }
        this.f58835m = true;
        this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58793b.i(bluetoothDevice, i7);
            }
        });
    }

    void u() {
        if (this.f58835m) {
            return;
        }
        this.f58835m = true;
        this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58821b.j();
            }
        });
    }

    void v(final BluetoothDevice bluetoothDevice) {
        if (this.f58834l) {
            return;
        }
        this.f58834l = true;
        u5.a aVar = this.f58831i;
        if (aVar != null) {
            aVar.a(bluetoothDevice);
        }
        this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58816b.k(bluetoothDevice);
            }
        });
    }

    boolean w(final BluetoothDevice bluetoothDevice) {
        if (this.f58835m) {
            return false;
        }
        this.f58835m = true;
        u5.e eVar = this.f58832j;
        if (eVar != null) {
            eVar.a(bluetoothDevice);
        }
        this.f58824b.post(new Runnable() { // from class: no.nordicsemi.android.ble.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58796b.l(bluetoothDevice);
            }
        });
        return true;
    }

    u0 y(v0 v0Var) {
        this.f58823a = v0Var;
        if (this.f58824b == null) {
            this.f58824b = v0Var;
        }
        return this;
    }

    u0(a aVar, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.f58826d = aVar;
        this.f58827e = bluetoothGattCharacteristic;
        this.f58828f = null;
        this.f58825c = new ConditionVariable(true);
    }
}
