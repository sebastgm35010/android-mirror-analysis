package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouterError implements Serializable {
    private final int code;

    @NonNull
    private final String message;

    @Nullable
    private final Integer refreshTtl;
    private final long requestId;

    @NonNull
    private final RouterErrorType type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouterError(@NonNull String str, int i7, @NonNull RouterErrorType routerErrorType, long j7, @Nullable Integer num) {
        this.message = str;
        this.code = i7;
        this.type = routerErrorType;
        this.requestId = j7;
        this.refreshTtl = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouterError routerError = (RouterError) obj;
        return Objects.equals(this.message, routerError.message) && this.code == routerError.code && Objects.equals(this.type, routerError.type) && this.requestId == routerError.requestId && Objects.equals(this.refreshTtl, routerError.refreshTtl);
    }

    public int getCode() {
        return this.code;
    }

    @NonNull
    public String getMessage() {
        return this.message;
    }

    @Nullable
    public Integer getRefreshTtl() {
        return this.refreshTtl;
    }

    public long getRequestId() {
        return this.requestId;
    }

    @NonNull
    public RouterErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.message, Integer.valueOf(this.code), this.type, Long.valueOf(this.requestId), this.refreshTtl);
    }

    public String toString() {
        return "[message: " + RecordUtils.fieldToString(this.message) + ", code: " + RecordUtils.fieldToString(Integer.valueOf(this.code)) + ", type: " + RecordUtils.fieldToString(this.type) + ", requestId: " + RecordUtils.fieldToString(Long.valueOf(this.requestId)) + ", refreshTtl: " + RecordUtils.fieldToString(this.refreshTtl) + "]";
    }
}
