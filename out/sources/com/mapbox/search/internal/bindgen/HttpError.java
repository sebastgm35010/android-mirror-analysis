package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class HttpError implements Serializable {
    private final int httpCode;

    @NonNull
    private final String message;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public HttpError(int i7, @NonNull String str) {
        this.httpCode = i7;
        this.message = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HttpError httpError = (HttpError) obj;
        return this.httpCode == httpError.httpCode && Objects.equals(this.message, httpError.message);
    }

    public int getHttpCode() {
        return this.httpCode;
    }

    @NonNull
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.httpCode), this.message);
    }

    public String toString() {
        return "[httpCode: " + RecordUtils.fieldToString(Integer.valueOf(this.httpCode)) + ", message: " + RecordUtils.fieldToString(this.message) + "]";
    }
}
