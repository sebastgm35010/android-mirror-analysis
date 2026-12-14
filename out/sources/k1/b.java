package k1;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.ble.model.PacketCommand;
import net.easyconn.carman.bluetooth.BleService;
import net.easyconn.carman.bluetooth.action.IBleAction;
import net.easyconn.carman.bluetooth.action.IHudAction;
import net.easyconn.carman.bluetooth.action.IWrcAction;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.bluetooth.bean.IWrcDevice;
import net.easyconn.carman.bluetooth.callback.IHudCallback;
import net.easyconn.carman.bluetooth.callback.ILogCallback;
import net.easyconn.carman.bluetooth.callback.IWrcCallback;
import net.easyconn.carman.bridge.BleBridge;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static b f48604y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f48605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f48606b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f48610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IBleAction f48611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IWrcAction f48612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IHudAction f48613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f48614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f48615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f48616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h f48617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n1.a f48618n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f48607c = 60000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f48608d = 5000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48609e = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final u f48619o = new u();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AtomicBoolean f48620p = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f48621q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f48622r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f48623s = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f48624t = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ServiceConnection f48625u = new ServiceConnectionC0229b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ILogCallback.Stub f48626v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final IWrcCallback.Stub f48627w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final IHudCallback.Stub f48628x = new e();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f48622r >= 5) {
                b.this.C0();
                b.this.f48622r = 0;
            } else {
                b.this.s0();
                b.C(b.this);
                b.this.f48623s.postDelayed(this, 500L);
            }
        }
    }

    /* JADX INFO: renamed from: k1.b$b, reason: collision with other inner class name */
    class ServiceConnectionC0229b implements ServiceConnection {
        ServiceConnectionC0229b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (b.this.f48606b == null || b.this.f48606b.size() <= 0) {
                    return;
                }
                b.this.f48611g = IBleAction.Stub.asInterface(iBinder);
                b.this.f48611g.setLogCallback(b.this.f48626v);
                Iterator it = b.this.f48606b.iterator();
                while (it.hasNext()) {
                    int i7 = f.f48635a[((net.easyconn.carman.bluetooth.b.a) it.next()).ordinal()];
                    if (i7 == 1) {
                        b bVar = b.this;
                        bVar.f48612h = bVar.f48611g.getWrcAction();
                        b.this.f48612h.registerWrc(b.this.f48627w);
                        if (b.this.f48615k == null) {
                            b.this.f48615k = new i(b.this);
                        }
                    } else if (i7 == 2) {
                        b bVar2 = b.this;
                        bVar2.f48613i = bVar2.f48611g.getHudAction();
                        b.this.f48613i.registerHud(b.this.f48628x);
                    }
                }
                b.this.f48616l = true;
                b.this.p0();
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.this.f48616l = false;
            b.this.M();
        }
    }

    class c extends ILogCallback.Stub {
        c() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ILogCallback.Stub, net.easyconn.carman.bluetooth.callback.ILogCallback
        public void print(long j7, long j8, long j9, int i7, String str, String str2) {
            L.log(i7, str, str2);
        }
    }

    class d extends IWrcCallback.Stub {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(IDevice iDevice) {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(IDevice iDevice, int i7) {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(IErrorEvent iErrorEvent) {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(IDevice iDevice) {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(IDevice iDevice) {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(IDevice iDevice, boolean z6) {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(String str) {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q() {
            b.m(b.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r() {
            b.m(b.this);
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onDeviceConnected(final IDevice iDevice) {
            if (iDevice != null) {
                IDevice.b bVar = iDevice.f53950b;
                if (bVar == IDevice.b.WRC1S || bVar == IDevice.b.MINI) {
                    net.easyconn.carman.j.p(new Runnable() { // from class: k1.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f48653b.j(iDevice);
                        }
                    });
                }
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onDeviceDisconnected(final IDevice iDevice, final int i7) {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48648b.k(iDevice, i7);
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onError(final IErrorEvent iErrorEvent) {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48639b.l(iErrorEvent);
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onReadDeviceInfo(final IDevice iDevice) {
            if (iDevice != null) {
                IDevice.b bVar = iDevice.f53950b;
                if (bVar == IDevice.b.WRC1S || bVar == IDevice.b.MINI) {
                    net.easyconn.carman.j.p(new Runnable() { // from class: k1.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f48651b.m(iDevice);
                        }
                    });
                }
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onRegisterNotification(final IDevice iDevice) {
            if (iDevice != null) {
                IDevice.b bVar = iDevice.f53950b;
                if (bVar == IDevice.b.WRC1S || bVar == IDevice.b.MINI) {
                    net.easyconn.carman.j.p(new Runnable() { // from class: k1.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f48644b.n(iDevice);
                        }
                    });
                }
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onScanDevice(final IDevice iDevice, final boolean z6) {
            if (iDevice != null) {
                IDevice.b bVar = iDevice.f53950b;
                if (bVar == IDevice.b.WRC1S || bVar == IDevice.b.MINI) {
                    net.easyconn.carman.j.p(new Runnable() { // from class: k1.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f48641b.o(iDevice, z6);
                        }
                    });
                }
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onScanError(final String str) {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48655b.p(str);
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onStartScan() {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48647b.q();
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onStopScan() {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48646b.r();
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public boolean onWrcKeyEvent(int i7, int i8) {
            if (b.this.f48615k != null) {
                b.this.f48615k.removeMessages(0);
                b.this.f48615k.sendMessage(b.this.f48615k.obtainMessage(0, i7, i8));
            }
            return false;
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f48635a;

        static {
            int[] iArr = new int[net.easyconn.carman.bluetooth.b.a.values().length];
            f48635a = iArr;
            try {
                iArr[net.easyconn.carman.bluetooth.b.a.WRC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48635a[net.easyconn.carman.bluetooth.b.a.HUD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48635a[net.easyconn.carman.bluetooth.b.a.DMA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48635a[net.easyconn.carman.bluetooth.b.a.TPMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class g extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f48636a;

        g(b bVar) {
            super(Looper.getMainLooper());
            this.f48636a = new WeakReference(bVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            b bVar = (b) this.f48636a.get();
            if (bVar != null) {
                int i7 = message.what;
                if (i7 == 1) {
                    bVar.q0();
                    return;
                }
                if (i7 != 2) {
                    if (i7 == 3) {
                        bVar.m0();
                        return;
                    } else if (i7 == 4) {
                        bVar.n0();
                        return;
                    } else if (i7 != 5) {
                        return;
                    }
                }
                bVar.r0();
            }
        }
    }

    private class h extends BroadcastReceiver {
        private h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            IDevice iDeviceE0;
            String action = intent.getAction();
            if (!"android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
                if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action) || !NetUtils.isOpenNetWork(context) || k1.a.h().i() || (iDeviceE0 = b.this.e0()) == null) {
                    return;
                }
                b.this.H0(iDeviceE0);
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
            if (intExtra == 10) {
                if (b.this.f48618n == null) {
                    b.this.D0();
                    return;
                } else {
                    b.this.f48618n.a(false);
                    return;
                }
            }
            if (intExtra != 12) {
                return;
            }
            if (b.this.f48618n == null) {
                b.this.o0();
            } else {
                b.this.f48618n.a(true);
            }
        }

        /* synthetic */ h(b bVar, a aVar) {
            this();
        }
    }

    private static class i extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f48638a;

        i(b bVar) {
            this.f48638a = new WeakReference(bVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.arg2 == -95) {
                b.E((b) this.f48638a.get());
            }
        }
    }

    private b() {
    }

    static /* synthetic */ int C(b bVar) {
        int i7 = bVar.f48622r;
        bVar.f48622r = i7 + 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        L.d("BleDispatcher", "stopReadCharacteristic");
        this.f48623s.removeCallbacks(this.f48624t);
    }

    static /* synthetic */ n1.d E(b bVar) {
        bVar.getClass();
        return null;
    }

    private void F0() {
        Context context = this.f48610f;
        if (context != null) {
            context.unbindService(this.f48625u);
            L.d("BleDispatcher", "unbindService()");
        }
    }

    private void G0() {
        h hVar;
        Context context = this.f48610f;
        if (context == null || (hVar = this.f48617m) == null) {
            return;
        }
        context.unregisterReceiver(hVar);
        this.f48617m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        if (this.f48610f != null) {
            Intent intent = new Intent(this.f48610f, (Class<?>) BleService.class);
            List list = this.f48606b;
            if (list != null && list.size() > 0) {
                ArrayList<String> arrayList = new ArrayList<>(this.f48606b.size());
                Iterator it = this.f48606b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((net.easyconn.carman.bluetooth.b.a) it.next()).f());
                }
                intent.putStringArrayListExtra("KEY_SUPPORT", arrayList);
            }
            L.d("BleDispatcher", "bindBleService() result:" + this.f48610f.bindService(intent, this.f48625u, 1) + "mSupportTypes = " + this.f48606b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(IDevice iDevice) {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onDeviceConnected(iDevice);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(IDevice iDevice, int i7) {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onDeviceDisconnected(iDevice, i7);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(IErrorEvent iErrorEvent) {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onError(iErrorEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(IDevice iDevice) {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onReadDeviceInfo(iDevice);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(IDevice iDevice, boolean z6) {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onScanDevice(iDevice, z6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(String str) {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onScanError(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onFoundBluetoothGatt(bluetoothGatt, bluetoothGattCharacteristic, z6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onStartScan();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        List list = this.f48614j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((n1.b) it.next()).onStopScan();
            }
        }
    }

    private boolean W(String str) {
        if (!w1.a.c()) {
            try {
                this.f48628x.onScanError(String.format("canStart(%s) failure because bluetooth disable", str));
                this.f48627w.onScanError(String.format("canStart(%s) failure because bluetooth disable", str));
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
            return false;
        }
        Context context = this.f48610f;
        if (context != null) {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 31) {
                if (context.checkSelfPermission("android.permission.BLUETOOTH_SCAN") != 0 || this.f48610f.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
                    try {
                        this.f48628x.onScanError(String.format("canStart(%s) failure because api(%s) no has permission", str, Integer.valueOf(i7)));
                        this.f48627w.onScanError(String.format("canStart(%s) failure because api(%s) no has permission", str, Integer.valueOf(i7)));
                    } catch (RemoteException e8) {
                        e8.printStackTrace();
                    }
                    return false;
                }
            } else if (context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                L.d("BleDispatcher", "location permission not granted");
                try {
                    this.f48628x.onScanError(String.format("canStart(%s) failure because api(%s) no has permission", str, Integer.valueOf(i7)));
                    this.f48627w.onScanError(String.format("canStart(%s) failure because api(%s) no has permission", str, Integer.valueOf(i7)));
                } catch (RemoteException e9) {
                    e9.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    private boolean Y() {
        return (k0(net.easyconn.carman.bluetooth.b.a.WRC) && !l0()) || (k0(net.easyconn.carman.bluetooth.b.a.HUD) && !j0());
    }

    public static b c0() {
        if (f48604y == null) {
            synchronized (b.class) {
                try {
                    if (f48604y == null) {
                        f48604y = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f48604y;
    }

    private boolean k0(net.easyconn.carman.bluetooth.b.a aVar) {
        List list = this.f48606b;
        if (list == null || list.size() <= 0) {
            return false;
        }
        return this.f48606b.contains(aVar);
    }

    static /* synthetic */ n1.c m(b bVar) {
        bVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        if (W("onBackgroundScanStart")) {
            try {
                if (this.f48613i == null && this.f48612h == null) {
                    return;
                }
                L.d("BleDispatcher", "onBackgroundScanStart() -> ");
                IHudAction iHudAction = this.f48613i;
                if (iHudAction != null) {
                    iHudAction.stopScan();
                    this.f48613i.startBackgroundScan();
                } else {
                    IWrcAction iWrcAction = this.f48612h;
                    if (iWrcAction != null) {
                        iWrcAction.stopScan();
                        this.f48612h.startBackgroundScan();
                    }
                }
                g gVar = this.f48605a;
                if (gVar != null) {
                    gVar.sendEmptyMessageDelayed(4, this.f48607c);
                }
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        try {
            if (!w1.a.c()) {
                L.d("BleDispatcher", "onBackgroundScanStop() failure because bluetooth disable");
                return;
            }
            if (this.f48613i == null && this.f48612h == null) {
                return;
            }
            L.d("BleDispatcher", "onBackgroundScanStop() -> ");
            IHudAction iHudAction = this.f48613i;
            if (iHudAction != null) {
                iHudAction.stopScan();
            } else {
                IWrcAction iWrcAction = this.f48612h;
                if (iWrcAction != null) {
                    iWrcAction.stopScan();
                }
            }
            int i7 = this.f48609e - 1;
            this.f48609e = i7;
            if (i7 <= 0) {
                L.d("BleDispatcher", "onBackgroundScanFinish() --->>>> ");
                return;
            }
            g gVar = this.f48605a;
            if (gVar != null) {
                gVar.sendEmptyMessageDelayed(3, this.f48608d);
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        boolean zY = Y();
        L.d("BleDispatcher", "onBluetoothEnabled() checkedNeedScan() ret: " + zY + "  isBleServiceBind: " + this.f48616l);
        if (zY && this.f48616l) {
            x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0() {
        if (net.easyconn.carman.ble_net.a.n().t() && !TextUtils.isEmpty(net.easyconn.carman.ble_net.a.n().p())) {
            L.d("BleDispatcher", "onServiceBind return isNeedBuildApOnAppStart");
            return;
        }
        boolean zY = Y();
        L.d("BleDispatcher", "onServiceBind() checkedNeedScan() ret: " + zY);
        if (zY) {
            x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        if (W("onUiScanStart")) {
            try {
                if (this.f48613i == null && this.f48612h == null) {
                    return;
                }
                L.d("BleDispatcher", "onUiScanStart() -> ");
                IHudAction iHudAction = this.f48613i;
                if (iHudAction != null) {
                    iHudAction.stopScan();
                    this.f48613i.startUiScan();
                } else {
                    IWrcAction iWrcAction = this.f48612h;
                    if (iWrcAction != null) {
                        iWrcAction.stopScan();
                        this.f48612h.startUiScan();
                    }
                }
                g gVar = this.f48605a;
                if (gVar != null) {
                    gVar.sendEmptyMessageDelayed(2, this.f48607c);
                }
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0() {
        try {
            if (!w1.a.c()) {
                L.d("BleDispatcher", "onUiScanStop() failure because bluetooth disable");
            } else if (this.f48613i != null || this.f48612h != null) {
                L.d("BleDispatcher", "onUiScanStop() -> ");
                IHudAction iHudAction = this.f48613i;
                if (iHudAction != null) {
                    iHudAction.stopScan();
                } else {
                    IWrcAction iWrcAction = this.f48612h;
                    if (iWrcAction != null) {
                        iWrcAction.stopScan();
                    }
                }
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        L.d("BleDispatcher", "readCharacteristic readCharacteristicTimes = " + this.f48622r);
        try {
            IHudAction iHudAction = this.f48613i;
            if (iHudAction != null) {
                iHudAction.readCharacteristic();
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    private void t0() {
        if (this.f48610f == null || this.f48617m != null) {
            return;
        }
        this.f48617m = new h(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 26) {
            this.f48610f.registerReceiver(this.f48617m, intentFilter, 2);
        } else {
            this.f48610f.registerReceiver(this.f48617m, intentFilter);
        }
    }

    private void x0() {
        y0(60000L, 5000L, 5);
    }

    private void y0(long j7, long j8, int i7) {
        if (j7 <= 0 || j7 > 60000) {
            this.f48607c = 60000L;
        } else {
            this.f48607c = j7;
        }
        if (j8 <= 0 || j8 > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
            this.f48608d = 5000L;
        } else {
            this.f48608d = j8;
        }
        if (i7 <= 0 || i7 > 5) {
            this.f48609e = 5;
        } else {
            this.f48609e = i7;
        }
        L.d("BleDispatcher", String.format("startBackgroundScan() ->> mScanTime:%s, mBackgroundScanIntervalTime:%s, mBackgroundScanCount:%s", Long.valueOf(this.f48607c), Long.valueOf(this.f48608d), Integer.valueOf(this.f48609e)));
        g gVar = this.f48605a;
        if (gVar != null) {
            gVar.removeCallbacksAndMessages(null);
            this.f48605a.sendEmptyMessage(3);
        }
    }

    public void A0(long j7) {
        if (h0()) {
            this.f48607c = 300000L;
        } else if (j7 <= 0 || j7 > 60000) {
            this.f48607c = 60000L;
        } else {
            this.f48607c = j7;
        }
        L.d("BleDispatcher", "startUIScan() ->> mScanTime: " + this.f48607c);
        g gVar = this.f48605a;
        if (gVar != null) {
            gVar.removeCallbacksAndMessages(null);
            this.f48605a.sendEmptyMessage(1);
        }
    }

    public void B0() {
        net.easyconn.carman.ble_net.a.n().K();
    }

    public void D0() {
        g gVar = this.f48605a;
        if (gVar != null) {
            gVar.removeCallbacksAndMessages(null);
            this.f48605a.sendEmptyMessage(5);
        }
    }

    public void E0(boolean z6) {
        try {
            IHudAction iHudAction = this.f48613i;
            if (iHudAction != null) {
                iHudAction.setNotificationEnabled(z6);
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    public void X(int i7) {
        IHudAction iHudAction = this.f48613i;
        if (iHudAction != null) {
            try {
                iHudAction.changeMtu(i7);
            } catch (Exception e7) {
                L.e("BleDispatcher", "changeMtu:" + e7);
            }
        }
    }

    public void Z(IDevice iDevice) {
        try {
            if (this.f48613i != null) {
                L.cd("BleDispatcher", "connectHudDevice() device:" + iDevice);
                this.f48613i.connectDevice(iDevice);
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    public void a0() {
        D0();
        try {
            IBleAction iBleAction = this.f48611g;
            if (iBleAction != null) {
                iBleAction.unRegister("");
            }
        } catch (RemoteException e7) {
            L.e("BleDispatcher", e7);
        }
        b0(false);
        F0();
        G0();
        net.easyconn.carman.ble_net.a.n().B();
        f48604y = null;
    }

    public void b0(boolean z6) {
        try {
            if (this.f48613i != null) {
                L.d("BleDispatcher", "disconnectHudDevice() unbind:" + z6);
                this.f48613i.disconnectYetDevice(z6);
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    public List d0() {
        return this.f48614j;
    }

    public IDevice e0() {
        try {
            IHudAction iHudAction = this.f48613i;
            if (iHudAction != null) {
                return iHudAction.getConnectedDevice();
            }
            return null;
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public IWrcDevice f0() {
        IDevice connectedDevice;
        try {
            IWrcAction iWrcAction = this.f48612h;
            if (iWrcAction == null || (connectedDevice = iWrcAction.getConnectedDevice()) == null) {
                return null;
            }
            return new IWrcDevice(connectedDevice);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public void g0(Context context, net.easyconn.carman.bluetooth.b.a... aVarArr) {
        if (aVarArr == null || aVarArr.length <= 0 || context == null || this.f48620p.get()) {
            return;
        }
        this.f48620p.set(true);
        this.f48606b = Arrays.asList(aVarArr);
        this.f48610f = context.getApplicationContext();
        this.f48605a = new g(this);
        M();
        t0();
        net.easyconn.carman.ble_net.a.n().E();
    }

    public boolean h0() {
        return net.easyconn.carman.ble_net.a.n().q();
    }

    public boolean i0() {
        return net.easyconn.carman.ble_net.a.n().r();
    }

    public boolean j0() {
        return e0() != null;
    }

    public boolean l0() {
        return f0() != null;
    }

    public void u0(byte[] bArr) {
        try {
            IHudAction iHudAction = this.f48613i;
            if (iHudAction != null) {
                iHudAction.sendHudInfo(bArr, 2);
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    public void v0(n1.b bVar) {
        if (this.f48614j == null) {
            this.f48614j = new CopyOnWriteArrayList();
        }
        if (this.f48614j.contains(bVar)) {
            return;
        }
        this.f48614j.add(bVar);
    }

    public void w0(n1.a aVar) {
        this.f48618n = aVar;
    }

    public void z0() {
        A0(60000L);
    }

    class e extends IHudCallback.Stub {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[] f48633b = {102, 116, 66, 105, 110, 100, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 117, 99, 99, 101, 115, 115};

        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(IDevice iDevice) {
            b.this.N(iDevice);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(IDevice iDevice, int i7) {
            b.this.O(iDevice, i7);
            b.this.B0();
            BleBridge.getImpl().stopWaitApConnectTimer();
            k1.a.h().g();
            BleBridge.getImpl().onDeviceDisconnected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(IErrorEvent iErrorEvent) {
            b.this.P(iErrorEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(IDevice iDevice) {
            b.this.Q(iDevice);
            L.d("BleDispatcher", "device uuid =    " + iDevice.f53953h0);
            k1.a aVarH = k1.a.h();
            UUID uuid = iDevice.f53953h0;
            aVarH.j(uuid != null ? uuid.toString() : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(IDevice iDevice, boolean z6) {
            b.this.R(iDevice, z6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(String str) {
            b.this.S(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
            b.this.T(BleService.f53929m0, bluetoothGattCharacteristic, z6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q() {
            b.this.U();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r() {
            b.this.V();
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onCharacteristicChanged(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i7, boolean z6) {
            if (bArr != null && bArr.length == this.f48633b.length) {
                int i8 = 0;
                while (true) {
                    byte[] bArr2 = this.f48633b;
                    if (i8 >= bArr2.length) {
                        L.e("BleDispatcher", "onCharacteristicChanged: " + bluetoothGattCharacteristic.getUuid() + ", receive " + new String(bArr));
                        return;
                    }
                    if (bArr2[i8] == bArr[i8]) {
                        i8++;
                    }
                }
            }
            L.d("BleDispatcher", "onCharacteristicChanged: " + bluetoothGattCharacteristic.getUuid() + ", needDecode = " + z6);
            bluetoothGattCharacteristic.setValue(bArr);
            BleBridge.getImpl().onBleSdkReceive(bluetoothGattCharacteristic, z6);
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            BleBridge.getImpl().onCharacteristicWrite(bluetoothGattCharacteristic);
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onDeviceConnected(final IDevice iDevice, BluetoothDevice bluetoothDevice) {
            L.d("BleDispatcher", "onDeviceConnected() device = " + iDevice.toString());
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48666b.j(iDevice);
                }
            });
            BleBridge.getImpl().onDeviceConnected(bluetoothDevice, iDevice.f53953h0);
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onDeviceDisconnected(final IDevice iDevice, final int i7) {
            L.d("BleDispatcher", "onDeviceDisconnected() code:" + i7 + ", device:" + iDevice);
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48660b.k(iDevice, i7);
                }
            });
            b.this.f48622r = 0;
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onError(final IErrorEvent iErrorEvent) {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48674b.l(iErrorEvent);
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onReadDeviceInfo(final IDevice iDevice) {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48664b.m(iDevice);
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onScanDevice(final IDevice iDevice, final boolean z6) {
            if (iDevice != null) {
                L.d("BleDispatcher", "onScanDevice() device = " + iDevice + " autoConnect = " + z6);
                net.easyconn.carman.j.p(new Runnable() { // from class: k1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48657b.n(iDevice, z6);
                    }
                });
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onScanError(final String str) {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48668b.o(str);
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onServicesDiscovered(IDevice iDevice, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final boolean z6) {
            L.d("BleDispatcher", "onServicesDiscovered iDevice = " + iDevice + " uuid = " + bluetoothGattCharacteristic.getUuid() + " supportEncode = " + z6 + ", bonded:" + (iDevice.f53951f0.getBondState() == 12));
            BleBridge.getImpl().onFoundBluetoothGatt(BleService.f53929m0, bluetoothGattCharacteristic, z6);
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48671b.p(bluetoothGattCharacteristic, z6);
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onStartScan() {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48670b.q();
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onStopScan() {
            net.easyconn.carman.j.p(new Runnable() { // from class: k1.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48663b.r();
                }
            });
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onCharacteristicRead(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onBondingFailed(BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onBondingRequired(BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onBonded(BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        }
    }

    public void H0(IDevice iDevice) {
    }
}
