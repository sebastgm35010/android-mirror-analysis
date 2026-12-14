package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RoadObjectPassInfo implements Serializable {

    @NonNull
    private final String roadObjectId;

    @NonNull
    private final RoadObjectType type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RoadObjectPassInfo(@NonNull String str, @NonNull RoadObjectType roadObjectType) {
        this.roadObjectId = str;
        this.type = roadObjectType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoadObjectPassInfo roadObjectPassInfo = (RoadObjectPassInfo) obj;
        return Objects.equals(this.roadObjectId, roadObjectPassInfo.roadObjectId) && Objects.equals(this.type, roadObjectPassInfo.type);
    }

    @NonNull
    public String getRoadObjectId() {
        return this.roadObjectId;
    }

    @NonNull
    public RoadObjectType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.roadObjectId, this.type);
    }

    public String toString() {
        return "[roadObjectId: " + RecordUtils.fieldToString(this.roadObjectId) + ", type: " + RecordUtils.fieldToString(this.type) + "]";
    }
}
