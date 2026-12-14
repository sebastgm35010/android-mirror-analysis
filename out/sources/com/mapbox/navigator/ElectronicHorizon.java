package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ElectronicHorizon implements Serializable {

    @NonNull
    private final ElectronicHorizonEdge start;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ElectronicHorizon(@NonNull ElectronicHorizonEdge electronicHorizonEdge) {
        this.start = electronicHorizonEdge;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.start, ((ElectronicHorizon) obj).start);
    }

    @NonNull
    public ElectronicHorizonEdge getStart() {
        return this.start;
    }

    public int hashCode() {
        return Objects.hash(this.start);
    }

    public String toString() {
        return "[start: " + RecordUtils.fieldToString(this.start) + "]";
    }
}
