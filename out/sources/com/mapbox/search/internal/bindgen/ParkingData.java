package com.mapbox.search.internal.bindgen;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class ParkingData implements Serializable {
    private final int capacity;
    private final int forDisabilities;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public ParkingData(int i7, int i8) {
        this.capacity = i7;
        this.forDisabilities = i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ParkingData parkingData = (ParkingData) obj;
        return this.capacity == parkingData.capacity && this.forDisabilities == parkingData.forDisabilities;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public int getForDisabilities() {
        return this.forDisabilities;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.capacity), Integer.valueOf(this.forDisabilities));
    }

    public String toString() {
        return "[capacity: " + RecordUtils.fieldToString(Integer.valueOf(this.capacity)) + ", forDisabilities: " + RecordUtils.fieldToString(Integer.valueOf(this.forDisabilities)) + "]";
    }
}
