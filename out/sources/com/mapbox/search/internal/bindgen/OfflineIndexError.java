package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class OfflineIndexError implements Serializable {

    @NonNull
    private final String dataset;

    @NonNull
    private final String message;

    @NonNull
    private final String region;

    @NonNull
    private final String tile;

    @NonNull
    private final String version;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public OfflineIndexError(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5) {
        this.region = str;
        this.dataset = str2;
        this.version = str3;
        this.tile = str4;
        this.message = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OfflineIndexError offlineIndexError = (OfflineIndexError) obj;
        return Objects.equals(this.region, offlineIndexError.region) && Objects.equals(this.dataset, offlineIndexError.dataset) && Objects.equals(this.version, offlineIndexError.version) && Objects.equals(this.tile, offlineIndexError.tile) && Objects.equals(this.message, offlineIndexError.message);
    }

    @NonNull
    public String getDataset() {
        return this.dataset;
    }

    @NonNull
    public String getMessage() {
        return this.message;
    }

    @NonNull
    public String getRegion() {
        return this.region;
    }

    @NonNull
    public String getTile() {
        return this.tile;
    }

    @NonNull
    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(this.region, this.dataset, this.version, this.tile, this.message);
    }

    public String toString() {
        return "[region: " + RecordUtils.fieldToString(this.region) + ", dataset: " + RecordUtils.fieldToString(this.dataset) + ", version: " + RecordUtils.fieldToString(this.version) + ", tile: " + RecordUtils.fieldToString(this.tile) + ", message: " + RecordUtils.fieldToString(this.message) + "]";
    }
}
