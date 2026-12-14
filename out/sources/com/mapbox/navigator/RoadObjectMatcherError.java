package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RoadObjectMatcherError implements Serializable {

    @NonNull
    private final String description;

    @NonNull
    private final String roadObjectId;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RoadObjectMatcherError(@NonNull String str, @NonNull String str2) {
        this.description = str;
        this.roadObjectId = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoadObjectMatcherError roadObjectMatcherError = (RoadObjectMatcherError) obj;
        return Objects.equals(this.description, roadObjectMatcherError.description) && Objects.equals(this.roadObjectId, roadObjectMatcherError.roadObjectId);
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    @NonNull
    public String getRoadObjectId() {
        return this.roadObjectId;
    }

    public int hashCode() {
        return Objects.hash(this.description, this.roadObjectId);
    }

    public String toString() {
        return "[description: " + RecordUtils.fieldToString(this.description) + ", roadObjectId: " + RecordUtils.fieldToString(this.roadObjectId) + "]";
    }
}
