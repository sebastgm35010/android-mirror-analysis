package com.google.android.libraries.navigation.internal.p002do;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.os.ParcelUuid;
import com.google.android.apps.gmm.location.navigation.ao;
import com.google.android.libraries.navigation.internal.fl.a;
import com.google.android.libraries.navigation.internal.qj.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends ScanCallback {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final UUID f23080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ParcelUuid f23081h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f23085d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f23087f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BluetoothAdapter f23088i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a f23093n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ScanSettings f23090k = new ScanSettings.Builder().setScanMode(2).build();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ScanFilter f23091l = new ScanFilter.Builder().setServiceUuid(f23081h).build();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private BluetoothLeScanner f23092m = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23089j = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BroadcastReceiver f23086e = new m(this);

    static {
        UUID uuidFromString = UUID.fromString("0000feaa-0000-1000-8000-00805f9b34fb");
        f23080g = uuidFromString;
        f23081h = new ParcelUuid(uuidFromString);
    }

    public n(j jVar, Context context, a aVar, BluetoothAdapter bluetoothAdapter) {
        this.f23087f = jVar;
        this.f23082a = context;
        this.f23093n = aVar;
        this.f23088i = bluetoothAdapter;
    }

    public final void a() {
        Set set;
        boolean z6 = (!this.f23083b || (set = this.f23085d) == null || set.isEmpty()) ? false : true;
        this.f23084c |= z6;
        a aVar = this.f23093n;
        if (Build.VERSION.SDK_INT >= 31 ? !aVar.a("android.permission.BLUETOOTH_SCAN") : !(aVar.a("android.permission.BLUETOOTH") && aVar.a("android.permission.BLUETOOTH_ADMIN"))) {
            this.f23087f.a(17);
            return;
        }
        if (this.f23092m == null) {
            try {
                if (!this.f23088i.isEnabled()) {
                    return;
                } else {
                    this.f23092m = this.f23088i.getBluetoothLeScanner();
                }
            } catch (SecurityException unused) {
                this.f23087f.a(18);
                return;
            }
        }
        BluetoothLeScanner bluetoothLeScanner = this.f23092m;
        if (bluetoothLeScanner == null) {
            this.f23087f.a(19);
            return;
        }
        try {
            if (!z6) {
                if (this.f23089j) {
                    bluetoothLeScanner.stopScan(this);
                    this.f23092m = null;
                    this.f23089j = false;
                    return;
                }
                return;
            }
            if (this.f23089j) {
                return;
            }
            bluetoothLeScanner.startScan(new ArrayList(Arrays.asList(this.f23091l)), this.f23090k, this);
            this.f23089j = true;
            j jVar = this.f23087f;
            c.f33756g.f();
            ao.a(jVar.f23075a.f23077b, 9, true);
            jVar.f23075a.f23077b = null;
        } catch (IllegalStateException unused2) {
            this.f23089j = false;
            this.f23092m = null;
            this.f23087f.a(20);
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i7) {
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i7, ScanResult scanResult) {
        ScanRecord scanRecord;
        byte[] serviceData;
        if (scanResult == null || (scanRecord = scanResult.getScanRecord()) == null || (serviceData = scanRecord.getServiceData(f23081h)) == null || serviceData.length < 18) {
            return;
        }
        if (serviceData[0] == 0) {
            long j7 = 0;
            long j8 = 0;
            for (int i8 = 0; i8 < 8; i8++) {
                int i9 = serviceData[i8 + 2] & 255;
                j7 = (j7 << 8) | ((long) (serviceData[i8 + 10] & 255));
                j8 = (j8 << 8) | ((long) i9);
            }
            Set set = this.f23085d;
            if (set == null || !set.contains(new UUID(j8, j7))) {
                return;
            }
            this.f23087f.f23075a.f23076a.a(new i(j8, j7, scanResult.getRssi(), serviceData[1], scanResult.getTimestampNanos()));
        }
    }
}
