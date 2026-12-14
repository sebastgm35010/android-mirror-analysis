package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MergingAreaInfo implements Serializable {

    @NonNull
    private final String id;

    @NonNull
    private final MergingAreaType mergeType;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public MergingAreaInfo(@NonNull String str, @NonNull MergingAreaType mergingAreaType) {
        this.id = str;
        this.mergeType = mergingAreaType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MergingAreaInfo mergingAreaInfo = (MergingAreaInfo) obj;
        return Objects.equals(this.id, mergingAreaInfo.id) && Objects.equals(this.mergeType, mergingAreaInfo.mergeType);
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public MergingAreaType getMergeType() {
        return this.mergeType;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.mergeType);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", mergeType: " + RecordUtils.fieldToString(this.mergeType) + "]";
    }
}
