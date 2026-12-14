package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f58936c = new HashMap();

    static class a extends b.a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final l f58937n;

        a(boolean z6, boolean z7, List list, ScanSettings scanSettings, l lVar) {
            super(z6, z7, list, scanSettings, lVar, new Handler());
            this.f58937n = lVar;
        }
    }

    h() {
    }

    @Override // no.nordicsemi.android.support.v18.scanner.c
    ScanResult f(android.bluetooth.le.ScanResult scanResult) {
        return new ScanResult(scanResult.getDevice(), (((scanResult.getDataStatus() << 5) | (scanResult.isLegacy() ? 16 : 0)) | (scanResult.isConnectable() ? 1 : 0)) == true ? 1 : 0, scanResult.getPrimaryPhy(), scanResult.getSecondaryPhy(), scanResult.getAdvertisingSid(), scanResult.getTxPower(), scanResult.getRssi(), scanResult.getPeriodicAdvertisingInterval(), n.g(scanResult.getScanRecord() != null ? scanResult.getScanRecord().getBytes() : null), scanResult.getTimestampNanos());
    }

    @Override // no.nordicsemi.android.support.v18.scanner.g, no.nordicsemi.android.support.v18.scanner.c
    android.bluetooth.le.ScanSettings j(BluetoothAdapter bluetoothAdapter, ScanSettings scanSettings, boolean z6) {
        android.bluetooth.le.ScanSettings.Builder builder = new android.bluetooth.le.ScanSettings.Builder();
        if (z6 || (bluetoothAdapter.isOffloadedScanBatchingSupported() && scanSettings.k())) {
            builder.setReportDelay(scanSettings.i());
        }
        if (z6 || scanSettings.l()) {
            builder.setCallbackType(scanSettings.b()).setMatchMode(scanSettings.f()).setNumOfMatches(scanSettings.g());
        }
        builder.setScanMode(scanSettings.j()).setLegacy(scanSettings.c()).setPhy(scanSettings.h());
        return builder.build();
    }

    void k(PendingIntent pendingIntent, a aVar) {
        synchronized (this.f58936c) {
            this.f58936c.put(pendingIntent, aVar);
        }
    }

    ScanFilter l(android.bluetooth.le.ScanFilter scanFilter) {
        ScanFilter.b bVar = new ScanFilter.b();
        bVar.b(scanFilter.getDeviceAddress()).c(scanFilter.getDeviceName()).i(scanFilter.getServiceUuid(), scanFilter.getServiceUuidMask()).e(scanFilter.getManufacturerId(), scanFilter.getManufacturerData(), scanFilter.getManufacturerDataMask());
        if (scanFilter.getServiceDataUuid() != null) {
            bVar.g(scanFilter.getServiceDataUuid(), scanFilter.getServiceData(), scanFilter.getServiceDataMask());
        }
        return bVar.a();
    }

    ArrayList m(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(l((android.bluetooth.le.ScanFilter) it.next()));
        }
        return arrayList;
    }

    ScanSettings n(android.bluetooth.le.ScanSettings scanSettings, boolean z6, boolean z7, boolean z8, long j7, long j8, int i7, int i8) {
        return new ScanSettings.b().d(scanSettings.getLegacy()).h(scanSettings.getPhy()).c(scanSettings.getCallbackType()).j(scanSettings.getScanMode()).i(scanSettings.getReportDelayMillis()).k(z6).m(z7).l(z8).f(j7, j8).e(i7).g(i8).a();
    }

    a o(PendingIntent pendingIntent) {
        synchronized (this.f58936c) {
            try {
                if (!this.f58936c.containsKey(pendingIntent)) {
                    return null;
                }
                a aVar = (a) this.f58936c.get(pendingIntent);
                if (aVar != null) {
                    return aVar;
                }
                throw new IllegalStateException("Scanning has been stopped");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
