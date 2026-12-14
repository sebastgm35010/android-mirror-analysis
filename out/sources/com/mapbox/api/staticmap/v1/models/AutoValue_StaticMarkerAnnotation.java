package com.mapbox.api.staticmap.v1.models;

import androidx.annotation.Nullable;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StaticMarkerAnnotation extends StaticMarkerAnnotation {
    private final String color;
    private final String iconUrl;
    private final String label;
    private final Point lnglat;
    private final String name;

    static final class Builder extends StaticMarkerAnnotation.Builder {
        private String color;
        private String iconUrl;
        private String label;
        private Point lnglat;
        private String name;

        @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation.Builder
        StaticMarkerAnnotation autoBuild() {
            return new AutoValue_StaticMarkerAnnotation(this.name, this.label, this.color, this.lnglat, this.iconUrl);
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation.Builder
        public StaticMarkerAnnotation.Builder color(@Nullable String str) {
            this.color = str;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation.Builder
        public StaticMarkerAnnotation.Builder iconUrl(@Nullable String str) {
            this.iconUrl = str;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation.Builder
        public StaticMarkerAnnotation.Builder label(String str) {
            this.label = str;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation.Builder
        public StaticMarkerAnnotation.Builder lnglat(Point point) {
            this.lnglat = point;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation.Builder
        public StaticMarkerAnnotation.Builder name(String str) {
            this.name = str;
            return this;
        }

        Builder() {
        }

        private Builder(StaticMarkerAnnotation staticMarkerAnnotation) {
            this.name = staticMarkerAnnotation.name();
            this.label = staticMarkerAnnotation.label();
            this.color = staticMarkerAnnotation.color();
            this.lnglat = staticMarkerAnnotation.lnglat();
            this.iconUrl = staticMarkerAnnotation.iconUrl();
        }
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation
    @Nullable
    String color() {
        return this.color;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticMarkerAnnotation)) {
            return false;
        }
        StaticMarkerAnnotation staticMarkerAnnotation = (StaticMarkerAnnotation) obj;
        String str = this.name;
        if (str != null ? str.equals(staticMarkerAnnotation.name()) : staticMarkerAnnotation.name() == null) {
            String str2 = this.label;
            if (str2 != null ? str2.equals(staticMarkerAnnotation.label()) : staticMarkerAnnotation.label() == null) {
                String str3 = this.color;
                if (str3 != null ? str3.equals(staticMarkerAnnotation.color()) : staticMarkerAnnotation.color() == null) {
                    Point point = this.lnglat;
                    if (point != null ? point.equals(staticMarkerAnnotation.lnglat()) : staticMarkerAnnotation.lnglat() == null) {
                        String str4 = this.iconUrl;
                        if (str4 == null) {
                            if (staticMarkerAnnotation.iconUrl() == null) {
                                return true;
                            }
                        } else if (str4.equals(staticMarkerAnnotation.iconUrl())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.label;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.color;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        Point point = this.lnglat;
        int iHashCode4 = (iHashCode3 ^ (point == null ? 0 : point.hashCode())) * 1000003;
        String str4 = this.iconUrl;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation
    @Nullable
    String iconUrl() {
        return this.iconUrl;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation
    @Nullable
    String label() {
        return this.label;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation
    @Nullable
    Point lnglat() {
        return this.lnglat;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation
    @Nullable
    String name() {
        return this.name;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation
    public StaticMarkerAnnotation.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "StaticMarkerAnnotation{name=" + this.name + ", label=" + this.label + ", color=" + this.color + ", lnglat=" + this.lnglat + ", iconUrl=" + this.iconUrl + "}";
    }

    private AutoValue_StaticMarkerAnnotation(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Point point, @Nullable String str4) {
        this.name = str;
        this.label = str2;
        this.color = str3;
        this.lnglat = point;
        this.iconUrl = str4;
    }
}
