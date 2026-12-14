package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class ResponseError implements Serializable {

    @NonNull
    private final String message;

    @NonNull
    private final ResponseErrorReason reason;

    @Nullable
    private final Date retryAfter;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ResponseError(@NonNull ResponseErrorReason responseErrorReason, @NonNull String str, @Nullable Date date) {
        this.reason = responseErrorReason;
        this.message = str;
        this.retryAfter = date;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ResponseError.class != obj.getClass()) {
            return false;
        }
        ResponseError responseError = (ResponseError) obj;
        return Objects.equals(this.reason, responseError.reason) && Objects.equals(this.message, responseError.message) && Objects.equals(this.retryAfter, responseError.retryAfter);
    }

    @NonNull
    public String getMessage() {
        return this.message;
    }

    @NonNull
    public ResponseErrorReason getReason() {
        return this.reason;
    }

    @Nullable
    public Date getRetryAfter() {
        return this.retryAfter;
    }

    public int hashCode() {
        return Objects.hash(this.reason, this.message, this.retryAfter);
    }

    public String toString() {
        return "[reason: " + RecordUtils.fieldToString(this.reason) + ", message: " + RecordUtils.fieldToString(this.message) + ", retryAfter: " + RecordUtils.fieldToString(this.retryAfter) + "]";
    }
}
