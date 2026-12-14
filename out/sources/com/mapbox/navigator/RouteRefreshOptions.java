package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouteRefreshOptions implements Serializable {

    @NonNull
    private final HashMap<String, String> additionalParams;

    @NonNull
    private final String baseURL;

    @Nullable
    private final Integer currentRouteGeometryIndex;
    private final int legIndex;

    @NonNull
    private final String requestId;
    private final int routeIndex;

    @NonNull
    private final RoutingProfile routingProfile;

    @NonNull
    private final String token;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouteRefreshOptions(@NonNull String str, int i7, int i8, @NonNull RoutingProfile routingProfile, @NonNull String str2, @NonNull String str3, @Nullable Integer num, @NonNull HashMap<String, String> map) {
        this.requestId = str;
        this.routeIndex = i7;
        this.legIndex = i8;
        this.routingProfile = routingProfile;
        this.baseURL = str2;
        this.token = str3;
        this.currentRouteGeometryIndex = num;
        this.additionalParams = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteRefreshOptions routeRefreshOptions = (RouteRefreshOptions) obj;
        return Objects.equals(this.requestId, routeRefreshOptions.requestId) && this.routeIndex == routeRefreshOptions.routeIndex && this.legIndex == routeRefreshOptions.legIndex && Objects.equals(this.routingProfile, routeRefreshOptions.routingProfile) && Objects.equals(this.baseURL, routeRefreshOptions.baseURL) && Objects.equals(this.token, routeRefreshOptions.token) && Objects.equals(this.currentRouteGeometryIndex, routeRefreshOptions.currentRouteGeometryIndex) && Objects.equals(this.additionalParams, routeRefreshOptions.additionalParams);
    }

    @NonNull
    public HashMap<String, String> getAdditionalParams() {
        return this.additionalParams;
    }

    @NonNull
    public String getBaseURL() {
        return this.baseURL;
    }

    @Nullable
    public Integer getCurrentRouteGeometryIndex() {
        return this.currentRouteGeometryIndex;
    }

    public int getLegIndex() {
        return this.legIndex;
    }

    @NonNull
    public String getRequestId() {
        return this.requestId;
    }

    public int getRouteIndex() {
        return this.routeIndex;
    }

    @NonNull
    public RoutingProfile getRoutingProfile() {
        return this.routingProfile;
    }

    @NonNull
    public String getToken() {
        return this.token;
    }

    public int hashCode() {
        return Objects.hash(this.requestId, Integer.valueOf(this.routeIndex), Integer.valueOf(this.legIndex), this.routingProfile, this.baseURL, this.token, this.currentRouteGeometryIndex, this.additionalParams);
    }

    public String toString() {
        return "[requestId: " + RecordUtils.fieldToString(this.requestId) + ", routeIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.routeIndex)) + ", legIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.legIndex)) + ", routingProfile: " + RecordUtils.fieldToString(this.routingProfile) + ", baseURL: " + RecordUtils.fieldToString(this.baseURL) + ", token: " + RecordUtils.fieldToString(this.token) + ", currentRouteGeometryIndex: " + RecordUtils.fieldToString(this.currentRouteGeometryIndex) + ", additionalParams: " + RecordUtils.fieldToString(this.additionalParams) + "]";
    }
}
