package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SetRouteHistoryRecord implements Serializable {
    private final int legIndex;

    @NonNull
    private final RouterOrigin origin;

    @NonNull
    private final SetRoutesReason reason;

    @Nullable
    private final String routeId;
    private final int routeIndex;

    @Nullable
    private final String routeRequest;

    @Nullable
    private final String routeResponse;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public SetRouteHistoryRecord(@Nullable String str, int i7, int i8, @Nullable String str2, @NonNull RouterOrigin routerOrigin, @NonNull SetRoutesReason setRoutesReason, @Nullable String str3) {
        this.routeResponse = str;
        this.routeIndex = i7;
        this.legIndex = i8;
        this.routeRequest = str2;
        this.origin = routerOrigin;
        this.reason = setRoutesReason;
        this.routeId = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SetRouteHistoryRecord setRouteHistoryRecord = (SetRouteHistoryRecord) obj;
        return Objects.equals(this.routeResponse, setRouteHistoryRecord.routeResponse) && this.routeIndex == setRouteHistoryRecord.routeIndex && this.legIndex == setRouteHistoryRecord.legIndex && Objects.equals(this.routeRequest, setRouteHistoryRecord.routeRequest) && Objects.equals(this.origin, setRouteHistoryRecord.origin) && Objects.equals(this.reason, setRouteHistoryRecord.reason) && Objects.equals(this.routeId, setRouteHistoryRecord.routeId);
    }

    public int getLegIndex() {
        return this.legIndex;
    }

    @NonNull
    public RouterOrigin getOrigin() {
        return this.origin;
    }

    @NonNull
    public SetRoutesReason getReason() {
        return this.reason;
    }

    @Nullable
    public String getRouteId() {
        return this.routeId;
    }

    public int getRouteIndex() {
        return this.routeIndex;
    }

    @Nullable
    public String getRouteRequest() {
        return this.routeRequest;
    }

    @Nullable
    public String getRouteResponse() {
        return this.routeResponse;
    }

    public int hashCode() {
        return Objects.hash(this.routeResponse, Integer.valueOf(this.routeIndex), Integer.valueOf(this.legIndex), this.routeRequest, this.origin, this.reason, this.routeId);
    }

    public String toString() {
        return "[routeResponse: " + RecordUtils.fieldToString(this.routeResponse) + ", routeIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.routeIndex)) + ", legIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.legIndex)) + ", routeRequest: " + RecordUtils.fieldToString(this.routeRequest) + ", origin: " + RecordUtils.fieldToString(this.origin) + ", reason: " + RecordUtils.fieldToString(this.reason) + ", routeId: " + RecordUtils.fieldToString(this.routeId) + "]";
    }
}
