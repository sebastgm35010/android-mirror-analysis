package com.mapbox.navigator.match.openlr;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.navigator.MapboxNavigationNativeInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class GridLocationReference implements Serializable {

    @NonNull
    private final Point lowerLeft;
    private final int nCols;
    private final int nRows;

    @NonNull
    private final Point upperRight;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public GridLocationReference(@NonNull Point point, @NonNull Point point2, int i7, int i8) {
        this.lowerLeft = point;
        this.upperRight = point2;
        this.nCols = i7;
        this.nRows = i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GridLocationReference gridLocationReference = (GridLocationReference) obj;
        return Objects.equals(this.lowerLeft, gridLocationReference.lowerLeft) && Objects.equals(this.upperRight, gridLocationReference.upperRight) && this.nCols == gridLocationReference.nCols && this.nRows == gridLocationReference.nRows;
    }

    @NonNull
    public Point getLowerLeft() {
        return this.lowerLeft;
    }

    public int getNCols() {
        return this.nCols;
    }

    public int getNRows() {
        return this.nRows;
    }

    @NonNull
    public Point getUpperRight() {
        return this.upperRight;
    }

    public int hashCode() {
        return Objects.hash(this.lowerLeft, this.upperRight, Integer.valueOf(this.nCols), Integer.valueOf(this.nRows));
    }

    public String toString() {
        return "[lowerLeft: " + RecordUtils.fieldToString(this.lowerLeft) + ", upperRight: " + RecordUtils.fieldToString(this.upperRight) + ", nCols: " + RecordUtils.fieldToString(Integer.valueOf(this.nCols)) + ", nRows: " + RecordUtils.fieldToString(Integer.valueOf(this.nRows)) + "]";
    }
}
