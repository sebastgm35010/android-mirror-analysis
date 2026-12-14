package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MapMatch implements Serializable {

    @NonNull
    private final GraphPosition position;
    private final float proba;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public MapMatch(@NonNull GraphPosition graphPosition, float f7) {
        this.position = graphPosition;
        this.proba = f7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MapMatch mapMatch = (MapMatch) obj;
        return Objects.equals(this.position, mapMatch.position) && Double.compare((double) this.proba, (double) mapMatch.proba) == 0;
    }

    @NonNull
    public GraphPosition getPosition() {
        return this.position;
    }

    public float getProba() {
        return this.proba;
    }

    public int hashCode() {
        return Objects.hash(this.position, Float.valueOf(this.proba));
    }

    public String toString() {
        return "[position: " + RecordUtils.fieldToString(this.position) + ", proba: " + RecordUtils.fieldToString(Float.valueOf(this.proba)) + "]";
    }
}
