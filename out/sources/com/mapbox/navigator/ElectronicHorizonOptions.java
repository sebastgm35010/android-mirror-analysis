package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ElectronicHorizonOptions implements Serializable {

    @Nullable
    private final AlertsServiceOptions alertsService;
    private final double branchLength;
    private final boolean doNotRecalculateInUncertainState;
    private final byte expansion;
    private final double length;

    @Nullable
    private final Double minTimeDeltaBetweenUpdates;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ElectronicHorizonOptions(double d7, byte b7, double d8, boolean z6, @Nullable Double d9, @Nullable AlertsServiceOptions alertsServiceOptions) {
        this.length = d7;
        this.expansion = b7;
        this.branchLength = d8;
        this.doNotRecalculateInUncertainState = z6;
        this.minTimeDeltaBetweenUpdates = d9;
        this.alertsService = alertsServiceOptions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ElectronicHorizonOptions electronicHorizonOptions = (ElectronicHorizonOptions) obj;
        return Double.compare(this.length, electronicHorizonOptions.length) == 0 && this.expansion == electronicHorizonOptions.expansion && Double.compare(this.branchLength, electronicHorizonOptions.branchLength) == 0 && this.doNotRecalculateInUncertainState == electronicHorizonOptions.doNotRecalculateInUncertainState && Objects.equals(this.minTimeDeltaBetweenUpdates, electronicHorizonOptions.minTimeDeltaBetweenUpdates) && Objects.equals(this.alertsService, electronicHorizonOptions.alertsService);
    }

    @Nullable
    public AlertsServiceOptions getAlertsService() {
        return this.alertsService;
    }

    public double getBranchLength() {
        return this.branchLength;
    }

    public boolean getDoNotRecalculateInUncertainState() {
        return this.doNotRecalculateInUncertainState;
    }

    public byte getExpansion() {
        return this.expansion;
    }

    public double getLength() {
        return this.length;
    }

    @Nullable
    public Double getMinTimeDeltaBetweenUpdates() {
        return this.minTimeDeltaBetweenUpdates;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.length), Byte.valueOf(this.expansion), Double.valueOf(this.branchLength), Boolean.valueOf(this.doNotRecalculateInUncertainState), this.minTimeDeltaBetweenUpdates, this.alertsService);
    }

    public String toString() {
        return "[length: " + RecordUtils.fieldToString(Double.valueOf(this.length)) + ", expansion: " + RecordUtils.fieldToString(Byte.valueOf(this.expansion)) + ", branchLength: " + RecordUtils.fieldToString(Double.valueOf(this.branchLength)) + ", doNotRecalculateInUncertainState: " + RecordUtils.fieldToString(Boolean.valueOf(this.doNotRecalculateInUncertainState)) + ", minTimeDeltaBetweenUpdates: " + RecordUtils.fieldToString(this.minTimeDeltaBetweenUpdates) + ", alertsService: " + RecordUtils.fieldToString(this.alertsService) + "]";
    }

    public ElectronicHorizonOptions(double d7, boolean z6, @Nullable Double d8, @Nullable AlertsServiceOptions alertsServiceOptions) {
        this.length = d7;
        this.doNotRecalculateInUncertainState = z6;
        this.minTimeDeltaBetweenUpdates = d8;
        this.alertsService = alertsServiceOptions;
        this.expansion = (byte) 0;
        this.branchLength = 1.0d;
    }
}
