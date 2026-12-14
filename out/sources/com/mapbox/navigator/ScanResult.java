package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ScanResult implements Serializable {

    @NonNull
    private final String id;
    private final boolean isConnectable;

    @NonNull
    private final String localName;

    @NonNull
    private final List<ManufacturerData> manufacturerData;
    private final long monotonicTimestampNanoseconds;

    @NonNull
    private final List<String> overflowServiceUUIDs;
    private final int rssi;

    @NonNull
    private final List<ServiceData> serviceData;

    @NonNull
    private final List<String> serviceUUIDs;

    @NonNull
    private final List<String> solicitedServiceUUIDs;
    private final int txPowerLevel;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ScanResult(@NonNull String str, @NonNull String str2, @NonNull List<ManufacturerData> list, @NonNull List<ServiceData> list2, int i7, @NonNull List<String> list3, @NonNull List<String> list4, @NonNull List<String> list5, boolean z6, int i8, long j7) {
        this.id = str;
        this.localName = str2;
        this.manufacturerData = list;
        this.serviceData = list2;
        this.txPowerLevel = i7;
        this.serviceUUIDs = list3;
        this.overflowServiceUUIDs = list4;
        this.solicitedServiceUUIDs = list5;
        this.isConnectable = z6;
        this.rssi = i8;
        this.monotonicTimestampNanoseconds = j7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScanResult scanResult = (ScanResult) obj;
        return Objects.equals(this.id, scanResult.id) && Objects.equals(this.localName, scanResult.localName) && Objects.equals(this.manufacturerData, scanResult.manufacturerData) && Objects.equals(this.serviceData, scanResult.serviceData) && this.txPowerLevel == scanResult.txPowerLevel && Objects.equals(this.serviceUUIDs, scanResult.serviceUUIDs) && Objects.equals(this.overflowServiceUUIDs, scanResult.overflowServiceUUIDs) && Objects.equals(this.solicitedServiceUUIDs, scanResult.solicitedServiceUUIDs) && this.isConnectable == scanResult.isConnectable && this.rssi == scanResult.rssi && this.monotonicTimestampNanoseconds == scanResult.monotonicTimestampNanoseconds;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    public boolean getIsConnectable() {
        return this.isConnectable;
    }

    @NonNull
    public String getLocalName() {
        return this.localName;
    }

    @NonNull
    public List<ManufacturerData> getManufacturerData() {
        return this.manufacturerData;
    }

    public long getMonotonicTimestampNanoseconds() {
        return this.monotonicTimestampNanoseconds;
    }

    @NonNull
    public List<String> getOverflowServiceUUIDs() {
        return this.overflowServiceUUIDs;
    }

    public int getRssi() {
        return this.rssi;
    }

    @NonNull
    public List<ServiceData> getServiceData() {
        return this.serviceData;
    }

    @NonNull
    public List<String> getServiceUUIDs() {
        return this.serviceUUIDs;
    }

    @NonNull
    public List<String> getSolicitedServiceUUIDs() {
        return this.solicitedServiceUUIDs;
    }

    public int getTxPowerLevel() {
        return this.txPowerLevel;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.localName, this.manufacturerData, this.serviceData, Integer.valueOf(this.txPowerLevel), this.serviceUUIDs, this.overflowServiceUUIDs, this.solicitedServiceUUIDs, Boolean.valueOf(this.isConnectable), Integer.valueOf(this.rssi), Long.valueOf(this.monotonicTimestampNanoseconds));
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", localName: " + RecordUtils.fieldToString(this.localName) + ", manufacturerData: " + RecordUtils.fieldToString(this.manufacturerData) + ", serviceData: " + RecordUtils.fieldToString(this.serviceData) + ", txPowerLevel: " + RecordUtils.fieldToString(Integer.valueOf(this.txPowerLevel)) + ", serviceUUIDs: " + RecordUtils.fieldToString(this.serviceUUIDs) + ", overflowServiceUUIDs: " + RecordUtils.fieldToString(this.overflowServiceUUIDs) + ", solicitedServiceUUIDs: " + RecordUtils.fieldToString(this.solicitedServiceUUIDs) + ", isConnectable: " + RecordUtils.fieldToString(Boolean.valueOf(this.isConnectable)) + ", rssi: " + RecordUtils.fieldToString(Integer.valueOf(this.rssi)) + ", monotonicTimestampNanoseconds: " + RecordUtils.fieldToString(Long.valueOf(this.monotonicTimestampNanoseconds)) + "]";
    }
}
