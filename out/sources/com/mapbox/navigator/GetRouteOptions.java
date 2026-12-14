package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class GetRouteOptions implements Serializable {

    @Nullable
    private final Long timeoutSeconds;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public GetRouteOptions(@Nullable Long l6) {
        this.timeoutSeconds = l6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.timeoutSeconds, ((GetRouteOptions) obj).timeoutSeconds);
    }

    @Nullable
    public Long getTimeoutSeconds() {
        return this.timeoutSeconds;
    }

    public int hashCode() {
        return Objects.hash(this.timeoutSeconds);
    }

    public String toString() {
        return "[timeoutSeconds: " + RecordUtils.fieldToString(this.timeoutSeconds) + "]";
    }
}
