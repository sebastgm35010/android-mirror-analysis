package com.mapbox.navigator.match.openlr;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.navigator.MapboxNavigationNativeInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class DecodingError implements Serializable {

    @NonNull
    private final String description;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public DecodingError(@NonNull String str) {
        this.description = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.description, ((DecodingError) obj).description);
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    public int hashCode() {
        return Objects.hash(this.description);
    }

    public String toString() {
        return "[description: " + RecordUtils.fieldToString(this.description) + "]";
    }
}
