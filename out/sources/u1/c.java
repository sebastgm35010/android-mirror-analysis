package u1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingDeque;
import net.easyconn.carman.bluetooth.bean.IDevice;
import no.nordicsemi.android.ble.data.Data;

/* JADX INFO: loaded from: classes7.dex */
public class c extends no.nordicsemi.android.ble.b implements u1.a, x5.b {
    private static final LinkedBlockingDeque G = new LinkedBlockingDeque();
    private static c H;
    private static Context I;
    private IDevice A;
    private BluetoothGattCharacteristic B;
    private BluetoothGattCharacteristic C;
    private u5.c D;
    private u5.b E;
    private u5.b F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Context f60331y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private net.easyconn.carman.bluetooth.callback.b f60332z;

    class a implements u5.c {
        a() {
        }

        @Override // u5.c
        public void a(BluetoothDevice bluetoothDevice, Data data) {
            if (c.this.A != null) {
                c.this.f60332z.i().onRegisterNotification(c.this.A);
            }
        }
    }

    class b implements u5.b {
        b() {
        }

        @Override // u5.b
        public void a(BluetoothDevice bluetoothDevice, Data data) {
            String str = new String(data.c());
            w1.b.a("WrcNSManager", String.format("onCharacteristicRead()->>software_revision:%s", str));
            if (c.this.A != null) {
                c.this.A.f53959n0 = str;
                c.this.f60332z.i().onReadDeviceInfo(c.this.A);
            }
        }
    }

    /* JADX INFO: renamed from: u1.c$c, reason: collision with other inner class name */
    class C0368c extends no.nordicsemi.android.ble.b.AbstractC0310b {
        C0368c() {
        }

        @Override // no.nordicsemi.android.ble.b.AbstractC0310b, no.nordicsemi.android.ble.BleManagerHandler
        protected void C0() {
            super.C0();
            if (c.this.B != null) {
                c cVar = c.this;
                cVar.j(cVar.B).K(c.this.D).h();
                c cVar2 = c.this;
                cVar2.x(cVar2.B).f(c.this.F);
            }
            if (c.this.C != null) {
                c cVar3 = c.this;
                cVar3.t(cVar3.C).G(c.this.E).h();
            }
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected void K1() {
            c.this.B = null;
            c.this.C = null;
        }

        @Override // no.nordicsemi.android.ble.BleManagerHandler
        protected boolean e1(BluetoothGatt bluetoothGatt) {
            BluetoothGattService service = bluetoothGatt.getService(u1.a.f60328l);
            if (service != null) {
                c.this.C = service.getCharacteristic(u1.a.f60330n);
            }
            for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
                UUID uuid = bluetoothGattService.getUuid();
                List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
                if (u1.a.f60326j.contains(uuid)) {
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic : characteristics) {
                        if (u1.a.f60327k.contains(bluetoothGattCharacteristic.getUuid())) {
                            c.this.B = bluetoothGattCharacteristic;
                        }
                    }
                }
            }
            return c.this.B != null;
        }
    }

    class d extends Thread {
        d(String str) {
            super(str);
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x001a */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: u1.c.d.run():void");
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f60336b;

        e(int i7, int i8) {
            this.f60335a = i7;
            this.f60336b = i8;
        }
    }

    static {
        new d("keyEventProcessor").start();
    }

    public c(Context context, net.easyconn.carman.bluetooth.callback.b bVar) {
        super(context);
        this.D = new a();
        this.E = new b();
        this.F = new u5.b() { // from class: u1.b
            @Override // u5.b
            public final void a(BluetoothDevice bluetoothDevice, Data data) {
                c.X(bluetoothDevice, data);
            }
        };
        this.f60331y = context.getApplicationContext();
        this.f60332z = bVar;
        w(this);
        H = this;
        I = this.f60331y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X(BluetoothDevice bluetoothDevice, Data data) {
        e eVar;
        byte[] bArrC = data.c();
        if (bArrC == null || bArrC.length < 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("parameter error:");
            sb.append(bArrC == null);
            sb.append(" or ");
            sb.append(bArrC != null ? bArrC.length : 0);
            w1.b.g("WrcNSManager", sb.toString());
            return;
        }
        byte b7 = bArrC[0];
        byte b8 = bArrC[1];
        LinkedBlockingDeque linkedBlockingDeque = G;
        if (linkedBlockingDeque.size() < 3) {
            synchronized (linkedBlockingDeque) {
                linkedBlockingDeque.offer(new e(b8, b7));
                linkedBlockingDeque.notify();
            }
        } else {
            synchronized (linkedBlockingDeque) {
                eVar = (e) linkedBlockingDeque.pop();
                linkedBlockingDeque.offer(new e(b8, b7));
                linkedBlockingDeque.notify();
            }
            w1.b.a("WrcNSManager", String.format("onCharacteristicChanged()->> drop keyCode:%s actionCode:%s", Integer.valueOf(eVar.f60335a), Integer.valueOf(eVar.f60336b)));
        }
    }

    public void R(IDevice iDevice) {
        this.A = iDevice;
        g(BluetoothAdapter.getDefaultAdapter().getRemoteDevice(iDevice.f53955j0)).G(3, 200).J(false).h();
    }

    public boolean S(IDevice iDevice) {
        return w1.a.b(this.f60331y, iDevice.f53955j0);
    }

    public void T(IDevice iDevice) {
        this.A = iDevice;
        g(BluetoothAdapter.getDefaultAdapter().getRemoteDevice(iDevice.f53955j0)).G(3, 200).J(false).h();
    }

    public void U(boolean z6) {
        IDevice iDeviceV;
        if (z6 && (iDeviceV = V()) != null) {
            w1.a.e(this.f60331y, iDeviceV, false);
        }
        i().h();
    }

    public IDevice V() {
        IDevice iDevice;
        if (k() != 2 || (iDevice = this.A) == null) {
            return null;
        }
        return iDevice;
    }

    public IDevice W() {
        IDevice iDevice;
        if (k() != 1 || (iDevice = this.A) == null) {
            return null;
        }
        return iDevice;
    }

    @Override // x5.b
    public void b(BluetoothDevice bluetoothDevice, int i7) {
        if (i7 == 4 && this.A != null && Objects.equals(bluetoothDevice.getAddress(), this.A.f53955j0)) {
            w1.a.e(this.f60331y, this.A, false);
        }
        this.f60332z.i().onDeviceDisconnected(this.A, i7);
    }

    @Override // x5.b
    public void c(BluetoothDevice bluetoothDevice, int i7) {
        b(bluetoothDevice, i7);
    }

    @Override // x5.b
    public void d(BluetoothDevice bluetoothDevice) {
        if (this.A == null || !Objects.equals(bluetoothDevice.getAddress(), this.A.f53955j0)) {
            return;
        }
        w1.a.e(this.f60331y, this.A, true);
        this.f60332z.i().onDeviceConnected(this.A);
    }

    @Override // no.nordicsemi.android.ble.b
    protected no.nordicsemi.android.ble.b.AbstractC0310b m() {
        return new C0368c();
    }

    @Override // no.nordicsemi.android.ble.b
    public void p(int i7, String str) {
        super.p(i7, str);
        if (i7 == 2) {
            w1.b.g("WrcNSManager", str);
            return;
        }
        if (i7 == 3) {
            w1.b.a("WrcNSManager", str);
            return;
        }
        if (i7 == 4) {
            w1.b.d("WrcNSManager", str);
        } else if (i7 == 5) {
            w1.b.h("WrcNSManager", str);
        } else {
            if (i7 != 6) {
                return;
            }
            w1.b.b("WrcNSManager", str);
        }
    }

    @Override // no.nordicsemi.android.ble.b
    protected boolean z() {
        return true;
    }

    public void Y() {
    }

    @Override // x5.b
    public void a(BluetoothDevice bluetoothDevice) {
    }

    @Override // x5.b
    public void e(BluetoothDevice bluetoothDevice) {
    }

    @Override // x5.b
    public void f(BluetoothDevice bluetoothDevice) {
    }
}
