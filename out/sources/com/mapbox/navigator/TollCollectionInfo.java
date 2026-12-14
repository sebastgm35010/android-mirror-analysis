package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class TollCollectionInfo implements Serializable {

    @NonNull
    private final String id;

    @Nullable
    private final String name;

    @NonNull
    private final TollCollectionType type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public TollCollectionInfo(@NonNull String str, @NonNull TollCollectionType tollCollectionType, @Nullable String str2) {
        this.id = str;
        this.type = tollCollectionType;
        this.name = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TollCollectionInfo tollCollectionInfo = (TollCollectionInfo) obj;
        return Objects.equals(this.id, tollCollectionInfo.id) && Objects.equals(this.type, tollCollectionInfo.type) && Objects.equals(this.name, tollCollectionInfo.name);
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @NonNull
    public TollCollectionType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.type, this.name);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", type: " + RecordUtils.fieldToString(this.type) + ", name: " + RecordUtils.fieldToString(this.name) + "]";
    }
}
