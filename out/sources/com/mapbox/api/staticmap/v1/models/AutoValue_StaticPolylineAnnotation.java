package com.mapbox.api.staticmap.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StaticPolylineAnnotation extends StaticPolylineAnnotation {
    private final String fillColor;
    private final Float fillOpacity;
    private final String polyline;
    private final String strokeColor;
    private final Float strokeOpacity;
    private final Double strokeWidth;

    static final class Builder extends StaticPolylineAnnotation.Builder {
        private String fillColor;
        private Float fillOpacity;
        private String polyline;
        private String strokeColor;
        private Float strokeOpacity;
        private Double strokeWidth;

        @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation.Builder
        public StaticPolylineAnnotation build() {
            String str = "";
            if (this.polyline == null) {
                str = " polyline";
            }
            if (str.isEmpty()) {
                return new AutoValue_StaticPolylineAnnotation(this.strokeWidth, this.strokeColor, this.strokeOpacity, this.fillColor, this.fillOpacity, this.polyline);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation.Builder
        public StaticPolylineAnnotation.Builder fillColor(@Nullable String str) {
            this.fillColor = str;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation.Builder
        public StaticPolylineAnnotation.Builder fillOpacity(@Nullable Float f7) {
            this.fillOpacity = f7;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation.Builder
        public StaticPolylineAnnotation.Builder polyline(String str) {
            if (str == null) {
                throw new NullPointerException("Null polyline");
            }
            this.polyline = str;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation.Builder
        public StaticPolylineAnnotation.Builder strokeColor(@Nullable String str) {
            this.strokeColor = str;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation.Builder
        public StaticPolylineAnnotation.Builder strokeOpacity(@Nullable Float f7) {
            this.strokeOpacity = f7;
            return this;
        }

        @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation.Builder
        public StaticPolylineAnnotation.Builder strokeWidth(@Nullable Double d7) {
            this.strokeWidth = d7;
            return this;
        }

        Builder() {
        }

        private Builder(StaticPolylineAnnotation staticPolylineAnnotation) {
            this.strokeWidth = staticPolylineAnnotation.strokeWidth();
            this.strokeColor = staticPolylineAnnotation.strokeColor();
            this.strokeOpacity = staticPolylineAnnotation.strokeOpacity();
            this.fillColor = staticPolylineAnnotation.fillColor();
            this.fillOpacity = staticPolylineAnnotation.fillOpacity();
            this.polyline = staticPolylineAnnotation.polyline();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticPolylineAnnotation)) {
            return false;
        }
        StaticPolylineAnnotation staticPolylineAnnotation = (StaticPolylineAnnotation) obj;
        Double d7 = this.strokeWidth;
        if (d7 != null ? d7.equals(staticPolylineAnnotation.strokeWidth()) : staticPolylineAnnotation.strokeWidth() == null) {
            String str = this.strokeColor;
            if (str != null ? str.equals(staticPolylineAnnotation.strokeColor()) : staticPolylineAnnotation.strokeColor() == null) {
                Float f7 = this.strokeOpacity;
                if (f7 != null ? f7.equals(staticPolylineAnnotation.strokeOpacity()) : staticPolylineAnnotation.strokeOpacity() == null) {
                    String str2 = this.fillColor;
                    if (str2 != null ? str2.equals(staticPolylineAnnotation.fillColor()) : staticPolylineAnnotation.fillColor() == null) {
                        Float f8 = this.fillOpacity;
                        if (f8 != null ? f8.equals(staticPolylineAnnotation.fillOpacity()) : staticPolylineAnnotation.fillOpacity() == null) {
                            if (this.polyline.equals(staticPolylineAnnotation.polyline())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation
    @Nullable
    String fillColor() {
        return this.fillColor;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation
    @Nullable
    Float fillOpacity() {
        return this.fillOpacity;
    }

    public int hashCode() {
        Double d7 = this.strokeWidth;
        int iHashCode = ((d7 == null ? 0 : d7.hashCode()) ^ 1000003) * 1000003;
        String str = this.strokeColor;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        Float f7 = this.strokeOpacity;
        int iHashCode3 = (iHashCode2 ^ (f7 == null ? 0 : f7.hashCode())) * 1000003;
        String str2 = this.fillColor;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        Float f8 = this.fillOpacity;
        return ((iHashCode4 ^ (f8 != null ? f8.hashCode() : 0)) * 1000003) ^ this.polyline.hashCode();
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation
    @NonNull
    String polyline() {
        return this.polyline;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation
    @Nullable
    String strokeColor() {
        return this.strokeColor;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation
    @Nullable
    Float strokeOpacity() {
        return this.strokeOpacity;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation
    @Nullable
    Double strokeWidth() {
        return this.strokeWidth;
    }

    @Override // com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation
    public StaticPolylineAnnotation.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "StaticPolylineAnnotation{strokeWidth=" + this.strokeWidth + ", strokeColor=" + this.strokeColor + ", strokeOpacity=" + this.strokeOpacity + ", fillColor=" + this.fillColor + ", fillOpacity=" + this.fillOpacity + ", polyline=" + this.polyline + "}";
    }

    private AutoValue_StaticPolylineAnnotation(@Nullable Double d7, @Nullable String str, @Nullable Float f7, @Nullable String str2, @Nullable Float f8, String str3) {
        this.strokeWidth = d7;
        this.strokeColor = str;
        this.strokeOpacity = f7;
        this.fillColor = str2;
        this.fillOpacity = f8;
        this.polyline = str3;
    }
}
