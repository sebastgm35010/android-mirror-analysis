package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Position implements Serializable {

    @NonNull
    private final Point coordinate;

    @NonNull
    private final GraphPosition position;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public Position(@NonNull GraphPosition graphPosition, @NonNull Point point) {
        this.position = graphPosition;
        this.coordinate = point;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Position position = (Position) obj;
        return Objects.equals(this.position, position.position) && Objects.equals(this.coordinate, position.coordinate);
    }

    @NonNull
    public Point getCoordinate() {
        return this.coordinate;
    }

    @NonNull
    public GraphPosition getPosition() {
        return this.position;
    }

    public int hashCode() {
        return Objects.hash(this.position, this.coordinate);
    }

    public String toString() {
        return "[position: " + RecordUtils.fieldToString(this.position) + ", coordinate: " + RecordUtils.fieldToString(this.coordinate) + "]";
    }
}
