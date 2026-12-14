package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RoadGraphVersionInfo implements Serializable {

    @NonNull
    private final String dataset;

    @NonNull
    private final String version;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RoadGraphVersionInfo(@NonNull String str, @NonNull String str2) {
        this.dataset = str;
        this.version = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoadGraphVersionInfo roadGraphVersionInfo = (RoadGraphVersionInfo) obj;
        return Objects.equals(this.dataset, roadGraphVersionInfo.dataset) && Objects.equals(this.version, roadGraphVersionInfo.version);
    }

    @NonNull
    public String getDataset() {
        return this.dataset;
    }

    @NonNull
    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(this.dataset, this.version);
    }

    public String toString() {
        return "[dataset: " + RecordUtils.fieldToString(this.dataset) + ", version: " + RecordUtils.fieldToString(this.version) + "]";
    }
}
