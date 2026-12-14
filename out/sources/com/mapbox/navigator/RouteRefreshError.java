package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouteRefreshError implements Serializable {

    @NonNull
    private final String message;

    @Nullable
    private final Integer refreshTtl;

    @NonNull
    private final RouteRefreshErrorType type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouteRefreshError(@NonNull String str, @NonNull RouteRefreshErrorType routeRefreshErrorType, @Nullable Integer num) {
        this.message = str;
        this.type = routeRefreshErrorType;
        this.refreshTtl = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteRefreshError routeRefreshError = (RouteRefreshError) obj;
        return Objects.equals(this.message, routeRefreshError.message) && Objects.equals(this.type, routeRefreshError.type) && Objects.equals(this.refreshTtl, routeRefreshError.refreshTtl);
    }

    @NonNull
    public String getMessage() {
        return this.message;
    }

    @Nullable
    public Integer getRefreshTtl() {
        return this.refreshTtl;
    }

    @NonNull
    public RouteRefreshErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.message, this.type, this.refreshTtl);
    }

    public String toString() {
        return "[message: " + RecordUtils.fieldToString(this.message) + ", type: " + RecordUtils.fieldToString(this.type) + ", refreshTtl: " + RecordUtils.fieldToString(this.refreshTtl) + "]";
    }
}
