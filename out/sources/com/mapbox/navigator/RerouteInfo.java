package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RerouteInfo implements Serializable {

    @NonNull
    private final RouterOrigin origin;

    @NonNull
    private final String routeRequest;

    @NonNull
    private final String routeResponse;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RerouteInfo(@NonNull String str, @NonNull String str2, @NonNull RouterOrigin routerOrigin) {
        this.routeResponse = str;
        this.routeRequest = str2;
        this.origin = routerOrigin;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RerouteInfo rerouteInfo = (RerouteInfo) obj;
        return Objects.equals(this.routeResponse, rerouteInfo.routeResponse) && Objects.equals(this.routeRequest, rerouteInfo.routeRequest) && Objects.equals(this.origin, rerouteInfo.origin);
    }

    @NonNull
    public RouterOrigin getOrigin() {
        return this.origin;
    }

    @NonNull
    public String getRouteRequest() {
        return this.routeRequest;
    }

    @NonNull
    public String getRouteResponse() {
        return this.routeResponse;
    }

    public int hashCode() {
        return Objects.hash(this.routeResponse, this.routeRequest, this.origin);
    }

    public String toString() {
        return "[routeResponse: " + RecordUtils.fieldToString(this.routeResponse) + ", routeRequest: " + RecordUtils.fieldToString(this.routeRequest) + ", origin: " + RecordUtils.fieldToString(this.origin) + "]";
    }
}
