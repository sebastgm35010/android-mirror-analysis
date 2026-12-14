package s1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import net.easyconn.carman.bluetooth.BleService;
import net.easyconn.carman.bluetooth.bean.IDevice;
import no.nordicsemi.android.ble.data.Data;

/* JADX INFO: loaded from: classes7.dex */
public class d extends no.nordicsemi.android.ble.b implements s1.a {
    private static BluetoothGattCharacteristic G;
    private IDevice A;
    private BluetoothGattCharacteristic B;
    private BluetoothGattCharacteristic C;
    private final u5.b D;
    private final u5.d E;
    private final u5.b F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Context f60150y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final net.easyconn.carman.bluetooth.callback.b f60151z;

    class a implements u5.b {
        a() {
        }

        @Override // u5.b
        public void a(BluetoothDevice bluetoothDevice, Data data) {
            String str = new String(data.c());
            w1.b.a("HudNSManager", String.format("onCharacteristicRead()->>software_revision:%s", str));
            if (d.this.A != null) {
                d.this.A.f53959n0 = str;
                d.this.f60151z.d().onReadDeviceInfo(d.this.A);
            }
        }
    }

    class c implements x5.a {
        c() {
        }

        @Override // x5.a
        public void a(BluetoothDevice bluetoothDevice) {
            w1.b.a("HudNSManager", "onBondingFailed device:" + bluetoothDevice + ", mHudWriteCharacteristic:" + d.this.C);
            w1.a.d(d.this.f60150y, bluetoothDevice.getAddress(), false);
            if (d.this.C != null) {
                d.this.f60151z.d().onBondingFailed(bluetoothDevice, d.this.C);
            }
        }

        @Override // x5.a
        public void b(BluetoothDevice bluetoothDevice) {
            w1.b.a("HudNSManager", "onBondingRequired device:" + bluetoothDevice + ", mHudWriteCharacteristic:" + d.this.C);
            if (d.this.C != null) {
                d.this.f60151z.d().onBondingRequired(bluetoothDevice, d.this.C);
            }
        }

        @Override // x5.a
        public void c(BluetoothDevice bluetoothDevice) {
            w1.b.a("HudNSManager", "onBonded device:" + bluetoothDevice + ", mHudWriteCharacteristic:" + d.this.C);
            if (d.this.C != null) {
                d.this.f60151z.d().onBonded(bluetoothDevice, d.this.C, s1.a.f60147e.contains(d.this.C.getUuid()));
            }
        }
    }

    /* JADX INFO: renamed from: s1.d$d, reason: collision with other inner class name */
    class C0357d extends no.nordicsemi.android.ble.b.AbstractC0310b {
        C0357d() {
        }

        private void P1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            boolean zContains = d.this.C != null ? s1.a.f60147e.contains(d.this.C.getUuid()) : false;
            byte[] value = bluetoothGattCharacteristic.getValue();
            d.this.f60151z.d().onCharacteristicChanged(bluetoothGattCharacteristic, value, value.length, zContains);
        }

        @Override // no.nordicsemi.android.ble.b.AbstractC0310b, no.nordicsemi.android.ble.BleManagerHandler
        protected void A1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.A1(bluetoothGatt, bluetoothGattCharacteristic);
            w1.b.a("HudNSManager", "onCharacteristicNotified " + bluetoothGattCharacteristic.getUuid());
            P1(bluetoothGatt, bluetoothGattCharacteristic);
        }

        @Override // no.nordicsemi.android.ble.b.AbstractC0310b, no.nordicsemi.android.ble.BleManagerHandler
        protected void B1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.B1(bluetoothGatt, bluetoothGattCharacteristic);
            w1.b.a("HudNSManager", "onCharacteristicRead " + bluetoothGattCharacteristic.getUuid());
            d.this.f60151z.d().onCharacteristicRead(bluetoothGattCharacteristic);
        }

        @Override // no.nordicsemi.android.ble.b.AbstractC0310b, no.nordicsemi.android.ble.BleManagerHandler
        protected void C0() {
            super.C0();
            if (d.G != null) {
                d.this.x(d.G).f(d.this.D);
                d.this.j(d.G).h();
            }
            if (d.this.B != null) {
                d dVar = d.this;
                dVar.t(dVar.B).G(d.this.F).h();
            }
            w1.b.a("HudNSManager", "initialize()");
            if (d.this.C != null) {
                d.this.f60151z.d().onServicesDiscovered(d.this.A, d.this.C, s1.a.f60147e.contains(d.this.C.getUuid()));
            }
        }

        @Override // no.nordicsemi.android.ble.b.AbstractC0310b, no.nordicsemi.android.ble.BleManagerHandler
        protected void C1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.C1(bluetoothGatt, bluetoothGattCharacteristic);
            w1.b.a("HudNSManager", "onCharacteristicWrite " + bluetoothGattCharacteristic.getUuid());
            d.this.f60151z.d().onCharacteristicWrite(bluetoothGattCharacteristic);
        }

        @Override // no.nordicsemi.android.ble.b.AbstractC0310b, no.nordicsemi.android.ble.BleManagerHandler
        protected void J1(BluetoothGatt bluetoothGatt, int i7) {
            super.J1(bluetoothGatt, i7);
            w1.b.a("HudNSManager", "onMtuChanged mtu =  " + i7);
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected void K1() {
            d.this.B = null;
            BluetoothGattCharacteristic unused = d.G = null;
            d.this.C = null;
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected boolean e1(BluetoothGatt bluetoothGatt) {
            BleService.f53929m0 = bluetoothGatt;
            List list = s1.a.f60148f;
            if (list.size() > 0) {
                Iterator it = list.iterator();
                BluetoothGattService service = null;
                while (it.hasNext() && (service = bluetoothGatt.getService((UUID) it.next())) == null) {
                }
                if (service != null) {
                    List list2 = s1.a.f60149g;
                    if (list2.size() > 0) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            d.this.B = service.getCharacteristic((UUID) it2.next());
                            w1.b.a("HudNSManager", "mSoftwareCharacteristic = " + d.this.B);
                            if (d.this.B != null) {
                                break;
                            }
                        }
                    }
                }
            }
            return d.this.h0(bluetoothGatt.getServices()) || d.this.g0(bluetoothGatt.getServices()) || d.this.f0(bluetoothGatt.getServices());
        }

        @Override // no.nordicsemi.android.ble.b.AbstractC0310b, no.nordicsemi.android.ble.BleManagerHandler
        protected void z1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.z1(bluetoothGatt, bluetoothGattCharacteristic);
            w1.b.a("HudNSManager", "onCharacteristicIndicated " + bluetoothGattCharacteristic.getUuid());
            P1(bluetoothGatt, bluetoothGattCharacteristic);
        }
    }

    public d(Context context, net.easyconn.carman.bluetooth.callback.b bVar) {
        super(context);
        this.D = new u5.b() { // from class: s1.b
            @Override // u5.b
            public final void a(BluetoothDevice bluetoothDevice, Data data) {
                d.i0(bluetoothDevice, data);
            }
        };
        this.E = new u5.d() { // from class: s1.c
            @Override // u5.d
            public final void a(BluetoothDevice bluetoothDevice, int i7) {
                d.j0(bluetoothDevice, i7);
            }
        };
        this.F = new a();
        this.f60150y = context.getApplicationContext();
        this.f60151z = bVar;
        w(new b());
        v(new c());
    }

    private static String c0(int i7) {
        StringBuilder sb = new StringBuilder();
        if ((i7 & 1) == 1) {
            sb.append("BROADCAST,");
        }
        if ((i7 & 2) == 2) {
            sb.append("READ,");
        }
        if ((i7 & 4) == 4) {
            sb.append("WRITE_NO_RESPONSE,");
        }
        if ((i7 & 8) == 8) {
            sb.append("WRITE,");
        }
        if ((i7 & 16) == 16) {
            sb.append("NOTIFY,");
        }
        if ((i7 & 32) == 32) {
            sb.append("INDICATE,");
        }
        if ((i7 & 64) == 64) {
            sb.append("SIGNED_WRITE,");
        }
        if ((i7 & 128) == 128) {
            sb.append("EXTENDED_PROPS,");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f0(List list) {
        w1.b.a("HudNSManager", "isRequiredServiceSupportedV1 size " + list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BluetoothGattService bluetoothGattService = (BluetoothGattService) it.next();
            if (s1.a.f60143a.contains(bluetoothGattService.getUuid())) {
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                    UUID uuid = bluetoothGattCharacteristic.getUuid();
                    if (s1.a.f60144b.contains(uuid)) {
                        w1.b.h("HudNSManager", "found V1 uuid:" + uuid + ", properties: " + c0(bluetoothGattCharacteristic.getProperties()));
                        if ((bluetoothGattCharacteristic.getProperties() & 16) == 16) {
                            G = bluetoothGattCharacteristic;
                            w1.b.h("HudNSManager", "found V1 mHudNotificationCharacteristic : " + G.getUuid());
                        }
                        if ((bluetoothGattCharacteristic.getProperties() & 8) == 8) {
                            this.C = bluetoothGattCharacteristic;
                            w1.b.h("HudNSManager", "found V1 mHudWriteCharacteristic : " + this.C.getUuid());
                        }
                    }
                }
            }
        }
        return (G == null || this.C == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g0(List list) {
        w1.b.a("HudNSManager", "isRequiredServiceSupportedV2 size " + list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BluetoothGattService bluetoothGattService = (BluetoothGattService) it.next();
            if (s1.a.f60143a.contains(bluetoothGattService.getUuid())) {
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                    UUID uuid = bluetoothGattCharacteristic.getUuid();
                    if (s1.a.f60145c.contains(uuid)) {
                        w1.b.h("HudNSManager", "found V2 uuid:" + uuid + ", properties: " + c0(bluetoothGattCharacteristic.getProperties()));
                        if ((bluetoothGattCharacteristic.getProperties() & 16) == 16) {
                            G = bluetoothGattCharacteristic;
                            w1.b.h("HudNSManager", "found V2 mHudNotificationCharacteristic : " + G.getUuid());
                        }
                    } else if (s1.a.f60146d.contains(uuid)) {
                        w1.b.h("HudNSManager", "found V2 uuid:" + uuid + ", properties: " + c0(bluetoothGattCharacteristic.getProperties()));
                        if ((bluetoothGattCharacteristic.getProperties() & 8) == 8) {
                            this.C = bluetoothGattCharacteristic;
                            w1.b.h("HudNSManager", "found V2 mHudWriteCharacteristic : " + this.C.getUuid());
                        }
                    }
                }
            }
        }
        return (G == null || this.C == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h0(List list) {
        w1.b.a("HudNSManager", "isRequiredServiceSupportedV3 size " + list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BluetoothGattService bluetoothGattService = (BluetoothGattService) it.next();
            if (s1.a.f60143a.contains(bluetoothGattService.getUuid())) {
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                    UUID uuid = bluetoothGattCharacteristic.getUuid();
                    if (s1.a.f60147e.contains(uuid)) {
                        w1.b.h("HudNSManager", "found V3 uuid:" + uuid + ", properties: " + c0(bluetoothGattCharacteristic.getProperties()));
                        boolean z6 = (bluetoothGattCharacteristic.getProperties() & 16) == 16;
                        boolean z7 = (bluetoothGattCharacteristic.getProperties() & 8) == 8;
                        if (z6 && z7) {
                            G = bluetoothGattCharacteristic;
                            w1.b.h("HudNSManager", "found V3 mHudNotificationCharacteristic : " + G.getUuid());
                            this.C = bluetoothGattCharacteristic;
                            w1.b.h("HudNSManager", "found V3 mHudWriteCharacteristic : " + this.C.getUuid());
                        }
                    }
                }
            }
        }
        return (G == null || this.C == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j0(BluetoothDevice bluetoothDevice, int i7) {
        w1.b.a("HudNSManager", String.format("onMtuChanged()->>mtu:%s", Integer.valueOf(i7)));
    }

    public void D(int i7) {
        super.r(i7);
    }

    public void V(IDevice iDevice) {
        this.A = iDevice;
        g(BluetoothAdapter.getDefaultAdapter().getRemoteDevice(iDevice.f53955j0)).G(3, 200).J(false).h();
    }

    public void W(int i7) {
        if (o()) {
            u(i7).F(this.E).h();
        }
    }

    public boolean X(IDevice iDevice) {
        return w1.a.b(this.f60150y, iDevice.f53955j0);
    }

    public void Y(IDevice iDevice) {
        this.A = iDevice;
        g(BluetoothAdapter.getDefaultAdapter().getRemoteDevice(iDevice.f53955j0)).G(3, 200).J(false).h();
    }

    public void Z() {
        if (G != null) {
            w1.b.a("HudNSManager", "disableNotification()");
            h(G).h();
        }
    }

    public void a0(boolean z6) {
        IDevice iDeviceD0;
        if (z6 && (iDeviceD0 = d0()) != null) {
            w1.a.e(this.f60150y, iDeviceD0, false);
        }
        i().h();
    }

    public void b0() {
        if (G != null) {
            w1.b.a("HudNSManager", "enableNotification()");
            j(G).h();
        }
    }

    public IDevice d0() {
        IDevice iDevice;
        if (k() != 2 || (iDevice = this.A) == null) {
            return null;
        }
        return iDevice;
    }

    public IDevice e0() {
        IDevice iDevice;
        if (k() != 1 || (iDevice = this.A) == null) {
            return null;
        }
        return iDevice;
    }

    public void l0() {
        w1.b.b("HudNSManager", "readCharacteristic  mHudWriteCharacteristic = " + this.C);
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.C;
        if (bluetoothGattCharacteristic == null) {
            throw new RuntimeException();
        }
        t(bluetoothGattCharacteristic).h();
    }

    @Override // no.nordicsemi.android.ble.b
    protected no.nordicsemi.android.ble.b.AbstractC0310b m() {
        return new C0357d();
    }

    public void m0(byte[] bArr, int i7) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.C;
        if (bluetoothGattCharacteristic != null) {
            A(bluetoothGattCharacteristic, bArr, i7).J().h();
        }
    }

    @Override // no.nordicsemi.android.ble.b
    public void p(int i7, String str) {
        super.p(i7, str);
        if (i7 == 2) {
            w1.b.g("HudNSManager", str);
            return;
        }
        if (i7 == 3) {
            w1.b.a("HudNSManager", str);
            return;
        }
        if (i7 == 4) {
            w1.b.d("HudNSManager", str);
        } else if (i7 == 5) {
            w1.b.h("HudNSManager", str);
        } else {
            if (i7 != 6) {
                return;
            }
            w1.b.b("HudNSManager", str);
        }
    }

    @Override // no.nordicsemi.android.ble.b
    protected boolean z() {
        return true;
    }

    public void k0() {
    }

    class b implements x5.b {
        b() {
        }

        @Override // x5.b
        public void a(BluetoothDevice bluetoothDevice) {
            w1.b.a("HudNSManager", "onDeviceReady() device: " + bluetoothDevice);
        }

        @Override // x5.b
        public void b(BluetoothDevice bluetoothDevice, int i7) {
            if (i7 == 4 && d.this.A != null && Objects.equals(bluetoothDevice.getAddress(), d.this.A.f53955j0)) {
                w1.a.e(d.this.f60150y, d.this.A, false);
            }
            d.this.f60151z.d().onDeviceDisconnected(d.this.A, i7);
            BleService.f53929m0 = null;
        }

        @Override // x5.b
        public void c(BluetoothDevice bluetoothDevice, int i7) {
            b(bluetoothDevice, i7);
        }

        @Override // x5.b
        public void d(BluetoothDevice bluetoothDevice) {
            w1.b.a("HudNSManager", "onDeviceConnected() device: " + bluetoothDevice);
            if (d.this.A == null || !Objects.equals(bluetoothDevice.getAddress(), d.this.A.f53955j0)) {
                return;
            }
            w1.a.e(d.this.f60150y, d.this.A, true);
            d.this.f60151z.d().onDeviceConnected(d.this.A, bluetoothDevice);
        }

        @Override // x5.b
        public void e(BluetoothDevice bluetoothDevice) {
            w1.b.a("HudNSManager", "onDeviceConnecting() device: " + bluetoothDevice);
        }

        @Override // x5.b
        public void f(BluetoothDevice bluetoothDevice) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i0(BluetoothDevice bluetoothDevice, Data data) {
    }
}
