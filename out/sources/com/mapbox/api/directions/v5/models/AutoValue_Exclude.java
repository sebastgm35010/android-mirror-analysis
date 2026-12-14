package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import com.mapbox.geojson.Point;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_Exclude extends Exclude {
    private final List<String> criteria;
    private final List<Point> points;
    private final Map<String, SerializableJsonElement> unrecognized;

    static final class Builder extends Exclude.Builder {
        private List<String> criteria;
        private List<Point> points;
        private Map<String, SerializableJsonElement> unrecognized;

        Builder() {
        }

        @Override // com.mapbox.api.directions.v5.models.Exclude.Builder
        public Exclude build() {
            return new AutoValue_Exclude(this.unrecognized, this.criteria, this.points);
        }

        @Override // com.mapbox.api.directions.v5.models.Exclude.Builder
        public Exclude.Builder criteria(@Nullable List<String> list) {
            this.criteria = list;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.models.Exclude.Builder
        public Exclude.Builder points(@Nullable List<Point> list) {
            this.points = list;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
        /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
            return unrecognized((Map<String, SerializableJsonElement>) map);
        }

        @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
        Exclude.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
            this.unrecognized = map;
            return this;
        }
    }

    @Override // com.mapbox.api.directions.v5.models.Exclude
    @Nullable
    public List<String> criteria() {
        return this.criteria;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Exclude)) {
            return false;
        }
        Exclude exclude = (Exclude) obj;
        Map<String, SerializableJsonElement> map = this.unrecognized;
        if (map != null ? map.equals(exclude.unrecognized()) : exclude.unrecognized() == null) {
            List<String> list = this.criteria;
            if (list != null ? list.equals(exclude.criteria()) : exclude.criteria() == null) {
                List<Point> list2 = this.points;
                if (list2 == null) {
                    if (exclude.points() == null) {
                        return true;
                    }
                } else if (list2.equals(exclude.points())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Map<String, SerializableJsonElement> map = this.unrecognized;
        int iHashCode = ((map == null ? 0 : map.hashCode()) ^ 1000003) * 1000003;
        List<String> list = this.criteria;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<Point> list2 = this.points;
        return iHashCode2 ^ (list2 != null ? list2.hashCode() : 0);
    }

    @Override // com.mapbox.api.directions.v5.models.Exclude
    @Nullable
    public List<Point> points() {
        return this.points;
    }

    public String toString() {
        return "Exclude{unrecognized=" + this.unrecognized + ", criteria=" + this.criteria + ", points=" + this.points + "}";
    }

    @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
    @Nullable
    Map<String, SerializableJsonElement> unrecognized() {
        return this.unrecognized;
    }

    private AutoValue_Exclude(@Nullable Map<String, SerializableJsonElement> map, @Nullable List<String> list, @Nullable List<Point> list2) {
        this.unrecognized = map;
        this.criteria = list;
        this.points = list2;
    }
}
