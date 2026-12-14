package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AdminInfo implements Serializable {

    @NonNull
    private final String iso_3166_1;

    @NonNull
    private final String iso_3166_1_alpha3;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public AdminInfo(@NonNull String str, @NonNull String str2) {
        this.iso_3166_1_alpha3 = str;
        this.iso_3166_1 = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AdminInfo adminInfo = (AdminInfo) obj;
        return Objects.equals(this.iso_3166_1_alpha3, adminInfo.iso_3166_1_alpha3) && Objects.equals(this.iso_3166_1, adminInfo.iso_3166_1);
    }

    @NonNull
    public String getIso_3166_1() {
        return this.iso_3166_1;
    }

    @NonNull
    public String getIso_3166_1_alpha3() {
        return this.iso_3166_1_alpha3;
    }

    public int hashCode() {
        return Objects.hash(this.iso_3166_1_alpha3, this.iso_3166_1);
    }

    public String toString() {
        return "[iso_3166_1_alpha3: " + RecordUtils.fieldToString(this.iso_3166_1_alpha3) + ", iso_3166_1: " + RecordUtils.fieldToString(this.iso_3166_1) + "]";
    }
}
