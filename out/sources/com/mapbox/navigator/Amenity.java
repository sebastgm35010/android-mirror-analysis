package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Amenity implements Serializable {

    @Nullable
    private final String brand;

    @Nullable
    private final String name;

    @NonNull
    private final AmenityType type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public Amenity(@NonNull AmenityType amenityType, @Nullable String str, @Nullable String str2) {
        this.type = amenityType;
        this.name = str;
        this.brand = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Amenity amenity = (Amenity) obj;
        return Objects.equals(this.type, amenity.type) && Objects.equals(this.name, amenity.name) && Objects.equals(this.brand, amenity.brand);
    }

    @Nullable
    public String getBrand() {
        return this.brand;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @NonNull
    public AmenityType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.type, this.name, this.brand);
    }

    public String toString() {
        return "[type: " + RecordUtils.fieldToString(this.type) + ", name: " + RecordUtils.fieldToString(this.name) + ", brand: " + RecordUtils.fieldToString(this.brand) + "]";
    }
}
