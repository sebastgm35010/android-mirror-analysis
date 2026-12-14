package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouterResult implements Serializable {

    @NonNull
    private final String json;
    private final boolean success;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouterResult(@NonNull String str, boolean z6) {
        this.json = str;
        this.success = z6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouterResult routerResult = (RouterResult) obj;
        return Objects.equals(this.json, routerResult.json) && this.success == routerResult.success;
    }

    @NonNull
    public String getJson() {
        return this.json;
    }

    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return Objects.hash(this.json, Boolean.valueOf(this.success));
    }

    public String toString() {
        return "[json: " + RecordUtils.fieldToString(this.json) + ", success: " + RecordUtils.fieldToString(Boolean.valueOf(this.success)) + "]";
    }
}
