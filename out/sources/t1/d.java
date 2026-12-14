package t1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import no.nordicsemi.android.support.v18.scanner.ScanResult;
import no.nordicsemi.android.support.v18.scanner.ScanSettings;
import no.nordicsemi.android.support.v18.scanner.n;
import z5.l;

/* JADX INFO: loaded from: classes7.dex */
class d extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BluetoothAdapter f60175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f60176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ScheduledExecutorService f60177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f60178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ReadWriteLock f60179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lock f60180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Lock f60181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l f60182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Runnable f60183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f60184m;

    class a extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f60185a;

        a() {
        }

        @Override // z5.l
        public void a(List list) {
            super.a(list);
            w1.b.a(d.this.f60203a, "onBatchScanResults results:" + list.size());
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f60185a < jElapsedRealtime - 450) {
                d.this.r(list);
            }
            this.f60185a = jElapsedRealtime;
        }

        @Override // z5.l
        public void b(int i7) {
            super.b(i7);
            w1.b.b(d.this.f60203a, "onScanFailed errorCode:" + i7);
            d.this.f60204b.onScanError(d.m(i7));
        }

        @Override // z5.l
        public void c(int i7, ScanResult scanResult) {
            super.c(i7, scanResult);
            d.this.q(scanResult);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.f60178g != null) {
                d.this.f60178g.post(d.this.f60183l);
            }
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        BluetoothDevice f60188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte[] f60189b;

        c(BluetoothDevice bluetoothDevice, byte[] bArr) {
            this.f60188a = bluetoothDevice;
            this.f60189b = bArr;
        }
    }

    d(net.easyconn.carman.bluetooth.callback.a aVar) {
        super(aVar);
        this.f60176e = new HashMap();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f60179h = reentrantReadWriteLock;
        this.f60180i = reentrantReadWriteLock.readLock();
        this.f60181j = reentrantReadWriteLock.writeLock();
        this.f60182k = new a();
        this.f60183l = new Runnable() { // from class: t1.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f60170b.n();
            }
        };
        this.f60184m = new b();
        this.f60178g = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(int i7) {
        switch (i7) {
            case 1:
                return "SCAN_FAILED_ALREADY_STARTED";
            case 2:
                return "SCAN_FAILED_APPLICATION_REGISTRATION_FAILED";
            case 3:
                return "SCAN_FAILED_INTERNAL_ERROR";
            case 4:
                return "SCAN_FAILED_FEATURE_UNSUPPORTED";
            case 5:
                return "SCAN_FAILED_OUT_OF_HARDWARE_RESOURCES";
            case 6:
                return "SCAN_FAILED_SCANNING_TOO_FREQUENTLY";
            default:
                return "code:" + i7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.f60180i.lock();
        HashMap map = new HashMap(this.f60176e);
        this.f60180i.unlock();
        w1.b.a(this.f60203a, "mDevices: " + map.size());
        for (c cVar : map.values()) {
            c(cVar.f60188a, cVar.f60189b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(ScanResult scanResult) {
        if (b()) {
            try {
                this.f60181j.lock();
                BluetoothDevice bluetoothDeviceA = scanResult.a();
                n nVarB = scanResult.b();
                if (nVarB == null || nVarB.b() == null) {
                    w1.b.h(this.f60203a, "onScanResult device:" + bluetoothDeviceA + ",scanRecord+" + nVarB);
                } else {
                    String address = bluetoothDeviceA.getAddress();
                    if (!this.f60176e.containsKey(address)) {
                        this.f60176e.put(address, new c(bluetoothDeviceA, nVarB.b()));
                    }
                }
            } finally {
                this.f60181j.unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void p(List list) {
        if (b()) {
            try {
                this.f60181j.lock();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ScanResult scanResult = (ScanResult) it.next();
                    BluetoothDevice bluetoothDeviceA = scanResult.a();
                    n nVarB = scanResult.b();
                    if (nVarB == null || nVarB.b() == null) {
                        w1.b.h(this.f60203a, "onScanResult device:" + bluetoothDeviceA + ",scanRecord+" + nVarB);
                    } else {
                        String address = bluetoothDeviceA.getAddress();
                        if (!this.f60176e.containsKey(address)) {
                            this.f60176e.put(address, new c(bluetoothDeviceA, nVarB.b()));
                        }
                    }
                }
            } finally {
                this.f60181j.unlock();
            }
        }
    }

    @Override // t1.g
    void a() {
        super.a();
        Handler handler = this.f60178g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f60178g = null;
        }
    }

    @Override // t1.g
    protected void d() {
        u(0);
    }

    @Override // t1.g
    protected void e() {
        u(2);
    }

    @Override // t1.g
    protected synchronized void f() {
        try {
            if (this.f60205c.get()) {
                this.f60205c.set(false);
                try {
                    if (this.f60175d != null) {
                        w();
                        no.nordicsemi.android.support.v18.scanner.b.a().d(this.f60182k);
                        w1.b.a(this.f60203a, "stopLeScan");
                        this.f60181j.lock();
                        this.f60176e.clear();
                        this.f60181j.unlock();
                        this.f60204b.onStopScan();
                    } else {
                        this.f60204b.onScanError("stop error mAdapter:null");
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                    this.f60204b.onScanError(String.format("stop error exception:%s", e7.getMessage()));
                }
            } else {
                this.f60204b.onScanError("stop error because isScanning:false");
            }
            this.f60175d = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void q(final ScanResult scanResult) {
        Handler handler = this.f60178g;
        if (handler != null) {
            handler.post(new Runnable() { // from class: t1.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60173b.o(scanResult);
                }
            });
        }
    }

    protected void r(final List list) {
        Handler handler = this.f60178g;
        if (handler != null) {
            handler.post(new Runnable() { // from class: t1.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60171b.p(list);
                }
            });
        }
    }

    protected synchronized void u(int i7) {
        try {
            try {
                if (this.f60175d == null) {
                    this.f60175d = BluetoothAdapter.getDefaultAdapter();
                }
                BluetoothAdapter bluetoothAdapter = this.f60175d;
                if (bluetoothAdapter == null) {
                    this.f60204b.onScanError("start error mAdapter:null");
                } else if (!bluetoothAdapter.isEnabled()) {
                    this.f60204b.onScanError("start error because bluetooth disable");
                } else if (this.f60205c.get()) {
                    this.f60204b.onScanError("start error because isScanning:true");
                } else {
                    this.f60205c.set(true);
                    v(2000L);
                    no.nordicsemi.android.support.v18.scanner.b bVarA = no.nordicsemi.android.support.v18.scanner.b.a();
                    ScanSettings.b bVar = new ScanSettings.b();
                    bVar.j(i7);
                    if (Build.VERSION.SDK_INT >= 26) {
                        bVar.d(false);
                        bVar.h(255);
                    }
                    bVarA.b(null, bVar.a(), this.f60182k);
                    w1.b.a(this.f60203a, "startScan");
                    this.f60204b.b(i7);
                }
            } catch (Exception e7) {
                e7.printStackTrace();
                this.f60204b.onScanError(String.format("start error exception:%s", e7.getMessage()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void v(long j7) {
        if (this.f60177f == null) {
            this.f60177f = Executors.newSingleThreadScheduledExecutor();
        }
        this.f60177f.scheduleAtFixedRate(this.f60184m, 400L, j7, TimeUnit.MILLISECONDS);
    }

    protected void w() {
        ScheduledExecutorService scheduledExecutorService = this.f60177f;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
            this.f60177f = null;
        }
    }
}
