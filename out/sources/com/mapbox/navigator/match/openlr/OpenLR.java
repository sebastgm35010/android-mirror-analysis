package com.mapbox.navigator.match.openlr;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.navigator.MapboxNavigationNativeInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class OpenLR implements Serializable {

    @NonNull
    private final String base64Encoded;

    @NonNull
    private final Standard standard;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public OpenLR(@NonNull String str, @NonNull Standard standard) {
        this.base64Encoded = str;
        this.standard = standard;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OpenLR openLR = (OpenLR) obj;
        return Objects.equals(this.base64Encoded, openLR.base64Encoded) && Objects.equals(this.standard, openLR.standard);
    }

    @NonNull
    public String getBase64Encoded() {
        return this.base64Encoded;
    }

    @NonNull
    public Standard getStandard() {
        return this.standard;
    }

    public int hashCode() {
        return Objects.hash(this.base64Encoded, this.standard);
    }

    public String toString() {
        return "[base64Encoded: " + RecordUtils.fieldToString(this.base64Encoded) + ", standard: " + RecordUtils.fieldToString(this.standard) + "]";
    }
}
