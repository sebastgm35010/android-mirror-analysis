package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ServiceAreaInfo implements Serializable {

    @NonNull
    private final List<Amenity> amenities;

    @Nullable
    private final String guideMapUri;

    @NonNull
    private final String id;

    @Nullable
    private final String name;

    @NonNull
    private final ServiceAreaType type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ServiceAreaInfo(@NonNull String str, @NonNull ServiceAreaType serviceAreaType, @Nullable String str2, @NonNull List<Amenity> list, @Nullable String str3) {
        this.id = str;
        this.type = serviceAreaType;
        this.name = str2;
        this.amenities = list;
        this.guideMapUri = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ServiceAreaInfo serviceAreaInfo = (ServiceAreaInfo) obj;
        return Objects.equals(this.id, serviceAreaInfo.id) && Objects.equals(this.type, serviceAreaInfo.type) && Objects.equals(this.name, serviceAreaInfo.name) && Objects.equals(this.amenities, serviceAreaInfo.amenities) && Objects.equals(this.guideMapUri, serviceAreaInfo.guideMapUri);
    }

    @NonNull
    public List<Amenity> getAmenities() {
        return this.amenities;
    }

    @Nullable
    public String getGuideMapUri() {
        return this.guideMapUri;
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
    public ServiceAreaType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.type, this.name, this.amenities, this.guideMapUri);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", type: " + RecordUtils.fieldToString(this.type) + ", name: " + RecordUtils.fieldToString(this.name) + ", amenities: " + RecordUtils.fieldToString(this.amenities) + ", guideMapUri: " + RecordUtils.fieldToString(this.guideMapUri) + "]";
    }
}
