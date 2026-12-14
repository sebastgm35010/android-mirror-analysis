package com.mapbox.navigator.match.openlr;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.navigator.MapboxNavigationNativeInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class LineAttributes implements Serializable {
    private final int bearing;

    @NonNull
    private final FormOfWay formOfWay;

    @NonNull
    private final OpenLRFunctionalRoadClass functionalRoadClass;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public LineAttributes(@NonNull OpenLRFunctionalRoadClass openLRFunctionalRoadClass, @NonNull FormOfWay formOfWay, int i7) {
        this.functionalRoadClass = openLRFunctionalRoadClass;
        this.formOfWay = formOfWay;
        this.bearing = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LineAttributes lineAttributes = (LineAttributes) obj;
        return Objects.equals(this.functionalRoadClass, lineAttributes.functionalRoadClass) && Objects.equals(this.formOfWay, lineAttributes.formOfWay) && this.bearing == lineAttributes.bearing;
    }

    public int getBearing() {
        return this.bearing;
    }

    @NonNull
    public FormOfWay getFormOfWay() {
        return this.formOfWay;
    }

    @NonNull
    public OpenLRFunctionalRoadClass getFunctionalRoadClass() {
        return this.functionalRoadClass;
    }

    public int hashCode() {
        return Objects.hash(this.functionalRoadClass, this.formOfWay, Integer.valueOf(this.bearing));
    }

    public String toString() {
        return "[functionalRoadClass: " + RecordUtils.fieldToString(this.functionalRoadClass) + ", formOfWay: " + RecordUtils.fieldToString(this.formOfWay) + ", bearing: " + RecordUtils.fieldToString(Integer.valueOf(this.bearing)) + "]";
    }
}
