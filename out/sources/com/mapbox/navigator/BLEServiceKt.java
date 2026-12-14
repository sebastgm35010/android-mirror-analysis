package com.mapbox.navigator;

import android.bluetooth.le.ScanRecord;
import android.os.Build;
import android.os.ParcelUuid;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u0005*\u00060\u0006j\u0002`\u0007*\n\u0010\b\"\u00020\u00062\u00020\u0006*\n\u0010\t\"\u00020\n2\u00020\n¨\u0006\u000b"}, d2 = {"compatGetServiceSolicitationUuids", "", "Landroid/os/ParcelUuid;", "Landroid/bluetooth/le/ScanRecord;", "compatIsConnectable", "", "Landroid/bluetooth/le/ScanResult;", "Lcom/mapbox/navigator/BLEScanResult;", "BLEScanResult", "NNScanResult", "Lcom/mapbox/navigator/ScanResult;", "mapbox-navigation-native_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BLEServiceKt {
    @NotNull
    public static final List<ParcelUuid> compatGetServiceSolicitationUuids(@NotNull ScanRecord scanRecord) {
        Intrinsics.j(scanRecord, "<this>");
        if (Build.VERSION.SDK_INT >= 29) {
            List<ParcelUuid> serviceSolicitationUuids = scanRecord.getServiceSolicitationUuids();
            return serviceSolicitationUuids == null ? new ArrayList() : serviceSolicitationUuids;
        }
        Log.w(BLEServiceImpl.TAG, "SDK_INT < 29, using empty list as solicitationUuids value");
        return new ArrayList();
    }

    public static final boolean compatIsConnectable(@NotNull android.bluetooth.le.ScanResult scanResult) {
        Intrinsics.j(scanResult, "<this>");
        if (Build.VERSION.SDK_INT >= 26) {
            return scanResult.isConnectable();
        }
        Log.w(BLEServiceImpl.TAG, "SDK_INT < 26, using false as isConnectable value");
        return false;
    }
}
