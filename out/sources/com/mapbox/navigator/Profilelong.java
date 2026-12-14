package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Profilelong implements Serializable {

    @NonNull
    private final AdasisConfigMessageOptions options;

    @NonNull
    private final AdasisConfigProfilelongTypeOptions types;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public Profilelong(@NonNull AdasisConfigMessageOptions adasisConfigMessageOptions, @NonNull AdasisConfigProfilelongTypeOptions adasisConfigProfilelongTypeOptions) {
        this.options = adasisConfigMessageOptions;
        this.types = adasisConfigProfilelongTypeOptions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Profilelong profilelong = (Profilelong) obj;
        return Objects.equals(this.options, profilelong.options) && Objects.equals(this.types, profilelong.types);
    }

    @NonNull
    public AdasisConfigMessageOptions getOptions() {
        return this.options;
    }

    @NonNull
    public AdasisConfigProfilelongTypeOptions getTypes() {
        return this.types;
    }

    public int hashCode() {
        return Objects.hash(this.options, this.types);
    }

    public String toString() {
        return "[options: " + RecordUtils.fieldToString(this.options) + ", types: " + RecordUtils.fieldToString(this.types) + "]";
    }
}
