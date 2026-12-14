package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.os.Handler;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
abstract class c extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f58925b = new m();

    static class b extends no.nordicsemi.android.support.v18.scanner.b.a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final ScanCallback f58926n;

        class a extends ScanCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f58927a;

            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void d(List list) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (this.f58927a > (jElapsedRealtime - b.this.f58915g.i()) + 5) {
                    return;
                }
                this.f58927a = jElapsedRealtime;
                b.this.h(((c) no.nordicsemi.android.support.v18.scanner.b.a()).g(list));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void e(int i7) {
                if (!b.this.f58915g.l() || b.this.f58915g.b() == 1) {
                    b.this.f(i7);
                    return;
                }
                b.this.f58915g.a();
                no.nordicsemi.android.support.v18.scanner.b bVarA = no.nordicsemi.android.support.v18.scanner.b.a();
                try {
                    bVarA.d(b.this.f58916h);
                } catch (Exception unused) {
                }
                try {
                    b bVar = b.this;
                    bVarA.c(bVar.f58914f, bVar.f58915g, bVar.f58916h, bVar.f58917i);
                } catch (Exception unused2) {
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void f(android.bluetooth.le.ScanResult scanResult, int i7) {
                b.this.g(i7, ((c) no.nordicsemi.android.support.v18.scanner.b.a()).f(scanResult));
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(final List list) {
                b.this.f58917i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58931b.d(list);
                    }
                });
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(final int i7) {
                b.this.f58917i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58929b.e(i7);
                    }
                });
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(final int i7, final android.bluetooth.le.ScanResult scanResult) {
                b.this.f58917i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58933b.f(scanResult, i7);
                    }
                });
            }
        }

        private b(boolean z6, boolean z7, List list, ScanSettings scanSettings, z5.l lVar, Handler handler) {
            super(z6, z7, list, scanSettings, lVar, handler);
            this.f58926n = new a();
        }
    }

    c() {
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    void c(List list, ScanSettings scanSettings, z5.l lVar, Handler handler) {
        b bVar;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        BluetoothLeScanner bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner();
        if (bluetoothLeScanner == null) {
            throw new IllegalStateException("BT le scanner not available");
        }
        boolean zIsOffloadedScanBatchingSupported = defaultAdapter.isOffloadedScanBatchingSupported();
        boolean zIsOffloadedFilteringSupported = defaultAdapter.isOffloadedFilteringSupported();
        synchronized (this.f58925b) {
            if (this.f58925b.c(lVar)) {
                throw new IllegalArgumentException("scanner already started with given callback");
            }
            bVar = new b(zIsOffloadedScanBatchingSupported, zIsOffloadedFilteringSupported, list, scanSettings, new o(lVar), handler);
            this.f58925b.a(bVar);
        }
        bluetoothLeScanner.startScan((!list.isEmpty() && zIsOffloadedFilteringSupported && scanSettings.m()) ? i(list) : null, j(defaultAdapter, scanSettings, false), bVar.f58926n);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    void e(z5.l lVar) {
        b bVar;
        BluetoothLeScanner bluetoothLeScanner;
        synchronized (this.f58925b) {
            bVar = (b) this.f58925b.d(lVar);
        }
        if (bVar == null) {
            return;
        }
        bVar.d();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || (bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner()) == null) {
            return;
        }
        bluetoothLeScanner.stopScan(bVar.f58926n);
    }

    ScanResult f(android.bluetooth.le.ScanResult scanResult) {
        return new ScanResult(scanResult.getDevice(), n.g(scanResult.getScanRecord() != null ? scanResult.getScanRecord().getBytes() : null), scanResult.getRssi(), scanResult.getTimestampNanos());
    }

    ArrayList g(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(f((android.bluetooth.le.ScanResult) it.next()));
        }
        return arrayList;
    }

    android.bluetooth.le.ScanFilter h(ScanFilter scanFilter) {
        android.bluetooth.le.ScanFilter.Builder builder = new android.bluetooth.le.ScanFilter.Builder();
        builder.setServiceUuid(scanFilter.i(), scanFilter.j()).setManufacturerData(scanFilter.e(), scanFilter.c(), scanFilter.d());
        if (scanFilter.a() != null) {
            builder.setDeviceAddress(scanFilter.a());
        }
        if (scanFilter.b() != null) {
            builder.setDeviceName(scanFilter.b());
        }
        if (scanFilter.h() != null) {
            builder.setServiceData(scanFilter.h(), scanFilter.f(), scanFilter.g());
        }
        return builder.build();
    }

    ArrayList i(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(h((ScanFilter) it.next()));
        }
        return arrayList;
    }

    abstract android.bluetooth.le.ScanSettings j(BluetoothAdapter bluetoothAdapter, ScanSettings scanSettings, boolean z6);
}
