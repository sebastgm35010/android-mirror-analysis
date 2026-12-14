package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class HistoryRecord implements Serializable {

    @Nullable
    private final GetStatusHistoryRecord getStatus;

    @Nullable
    private final PushHistoryRecord pushHistory;

    @Nullable
    private final SetRouteHistoryRecord setRoute;
    private final long timestampNanoseconds;

    @NonNull
    private final HistoryRecordType type;

    @Nullable
    private final UpdateLocationHistoryRecord updateLocation;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public HistoryRecord(long j7, @NonNull HistoryRecordType historyRecordType, @Nullable UpdateLocationHistoryRecord updateLocationHistoryRecord, @Nullable GetStatusHistoryRecord getStatusHistoryRecord, @Nullable SetRouteHistoryRecord setRouteHistoryRecord, @Nullable PushHistoryRecord pushHistoryRecord) {
        this.timestampNanoseconds = j7;
        this.type = historyRecordType;
        this.updateLocation = updateLocationHistoryRecord;
        this.getStatus = getStatusHistoryRecord;
        this.setRoute = setRouteHistoryRecord;
        this.pushHistory = pushHistoryRecord;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HistoryRecord historyRecord = (HistoryRecord) obj;
        return this.timestampNanoseconds == historyRecord.timestampNanoseconds && Objects.equals(this.type, historyRecord.type) && Objects.equals(this.updateLocation, historyRecord.updateLocation) && Objects.equals(this.getStatus, historyRecord.getStatus) && Objects.equals(this.setRoute, historyRecord.setRoute) && Objects.equals(this.pushHistory, historyRecord.pushHistory);
    }

    @Nullable
    public GetStatusHistoryRecord getGetStatus() {
        return this.getStatus;
    }

    @Nullable
    public PushHistoryRecord getPushHistory() {
        return this.pushHistory;
    }

    @Nullable
    public SetRouteHistoryRecord getSetRoute() {
        return this.setRoute;
    }

    public long getTimestampNanoseconds() {
        return this.timestampNanoseconds;
    }

    @NonNull
    public HistoryRecordType getType() {
        return this.type;
    }

    @Nullable
    public UpdateLocationHistoryRecord getUpdateLocation() {
        return this.updateLocation;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.timestampNanoseconds), this.type, this.updateLocation, this.getStatus, this.setRoute, this.pushHistory);
    }

    public String toString() {
        return "[timestampNanoseconds: " + RecordUtils.fieldToString(Long.valueOf(this.timestampNanoseconds)) + ", type: " + RecordUtils.fieldToString(this.type) + ", updateLocation: " + RecordUtils.fieldToString(this.updateLocation) + ", getStatus: " + RecordUtils.fieldToString(this.getStatus) + ", setRoute: " + RecordUtils.fieldToString(this.setRoute) + ", pushHistory: " + RecordUtils.fieldToString(this.pushHistory) + "]";
    }
}
