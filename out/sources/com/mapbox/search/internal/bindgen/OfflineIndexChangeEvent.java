package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class OfflineIndexChangeEvent implements Serializable {

    @NonNull
    private final String dataset;

    @NonNull
    private final String region;

    @NonNull
    private final OfflineIndexChangeEventType type;

    @NonNull
    private final String version;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public OfflineIndexChangeEvent(@NonNull OfflineIndexChangeEventType offlineIndexChangeEventType, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        this.type = offlineIndexChangeEventType;
        this.region = str;
        this.dataset = str2;
        this.version = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OfflineIndexChangeEvent offlineIndexChangeEvent = (OfflineIndexChangeEvent) obj;
        return Objects.equals(this.type, offlineIndexChangeEvent.type) && Objects.equals(this.region, offlineIndexChangeEvent.region) && Objects.equals(this.dataset, offlineIndexChangeEvent.dataset) && Objects.equals(this.version, offlineIndexChangeEvent.version);
    }

    @NonNull
    public String getDataset() {
        return this.dataset;
    }

    @NonNull
    public String getRegion() {
        return this.region;
    }

    @NonNull
    public OfflineIndexChangeEventType getType() {
        return this.type;
    }

    @NonNull
    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(this.type, this.region, this.dataset, this.version);
    }

    public String toString() {
        return "[type: " + RecordUtils.fieldToString(this.type) + ", region: " + RecordUtils.fieldToString(this.region) + ", dataset: " + RecordUtils.fieldToString(this.dataset) + ", version: " + RecordUtils.fieldToString(this.version) + "]";
    }
}
