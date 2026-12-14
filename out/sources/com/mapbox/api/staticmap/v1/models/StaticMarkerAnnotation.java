package com.mapbox.api.staticmap.v1.models;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.auto.value.AutoValue;
import com.mapbox.api.staticmap.v1.StaticMapCriteria;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ColorUtils;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.Point;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class StaticMarkerAnnotation {

    @AutoValue.Builder
    public static abstract class Builder {
        abstract StaticMarkerAnnotation autoBuild();

        public StaticMarkerAnnotation build() {
            StaticMarkerAnnotation staticMarkerAnnotationAutoBuild = autoBuild();
            if (staticMarkerAnnotationAutoBuild.lnglat() != null) {
                return staticMarkerAnnotationAutoBuild;
            }
            throw new ServicesException("A Static map marker requires a defined longitude and latitude coordinate.");
        }

        public Builder color(int i7, int i8, int i9) {
            return color(ColorUtils.toHexString(i7, i8, i9));
        }

        public abstract Builder color(@Nullable String str);

        public abstract Builder iconUrl(@Nullable String str);

        public abstract Builder label(String str);

        public abstract Builder lnglat(Point point);

        public abstract Builder name(@StaticMapCriteria.MarkerCriteria String str);
    }

    public static Builder builder() {
        return new AutoValue_StaticMarkerAnnotation.Builder().name(StaticMapCriteria.MEDIUM_PIN);
    }

    @Nullable
    abstract String color();

    @Nullable
    abstract String iconUrl();

    @Nullable
    abstract String label();

    @Nullable
    abstract Point lnglat();

    @Nullable
    abstract String name();

    public abstract Builder toBuilder();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String url() {
        String strName;
        if (iconUrl() != null) {
            return String.format(Locale.US, "url-%s(%f,%f)", iconUrl(), Double.valueOf(lnglat().longitude()), Double.valueOf(lnglat().latitude()));
        }
        if (color() != null && !TextUtils.isEmpty(label())) {
            strName = String.format(Locale.US, "%s-%s+%s", name(), label(), color());
        } else if (TextUtils.isEmpty(label())) {
            strName = color() != null ? String.format(Locale.US, "%s+%s", name(), color()) : name();
        } else {
            strName = String.format(Locale.US, "%s-%s", name(), label());
        }
        return String.format(Locale.US, "%s(%f,%f)", strName, Double.valueOf(lnglat().longitude()), Double.valueOf(lnglat().latitude()));
    }
}
