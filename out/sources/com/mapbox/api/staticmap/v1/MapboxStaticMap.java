package com.mapbox.api.staticmap.v1;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.staticmap.v1.models.StaticMarkerAnnotation;
import com.mapbox.api.staticmap.v1.models.StaticPolylineAnnotation;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.gestures.GesturesConstantsKt;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxStaticMap {
    private static final String BEFORE_LAYER = "before_layer";
    private static final String CAMERA_AUTO = "auto";

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder accessToken(@NonNull String str);

        public abstract Builder attribution(boolean z6);

        abstract MapboxStaticMap autoBuild();

        public abstract Builder baseUrl(@NonNull String str);

        public abstract Builder beforeLayer(@Nullable String str);

        public MapboxStaticMap build() {
            MapboxStaticMap mapboxStaticMapAutoBuild = autoBuild();
            if (!MapboxUtils.isAccessTokenValid(mapboxStaticMapAutoBuild.accessToken())) {
                throw new ServicesException("Using Mapbox Services requires setting a valid access token.");
            }
            if (mapboxStaticMapAutoBuild.styleId().isEmpty()) {
                throw new ServicesException("You need to set a map style.");
            }
            return mapboxStaticMapAutoBuild;
        }

        public abstract Builder cameraAuto(boolean z6);

        public abstract Builder cameraBearing(@FloatRange(from = 0.0d, to = 360.0d) double d7);

        public abstract Builder cameraPitch(@FloatRange(from = 0.0d, to = GesturesConstantsKt.NORMAL_MAX_PITCH) double d7);

        public abstract Builder cameraPoint(@Nullable Point point);

        public abstract Builder cameraZoom(@FloatRange(from = 0.0d, to = 22.0d) double d7);

        public abstract Builder geoJson(@Nullable GeoJson geoJson);

        public abstract Builder height(@IntRange(from = 1, to = 1280) int i7);

        public abstract Builder logo(boolean z6);

        public abstract Builder precision(@IntRange(from = 0) int i7);

        public abstract Builder retina(boolean z6);

        public abstract Builder staticMarkerAnnotations(@Nullable List<StaticMarkerAnnotation> list);

        public abstract Builder staticPolylineAnnotations(@Nullable List<StaticPolylineAnnotation> list);

        public abstract Builder styleId(@NonNull String str);

        public abstract Builder user(@NonNull String str);

        public abstract Builder width(@IntRange(from = 1, to = 1280) int i7);
    }

    public static Builder builder() {
        return new AutoValue_MapboxStaticMap.Builder().styleId(StaticMapCriteria.STREET_STYLE).baseUrl("https://api.mapbox.com").user("mapbox").cameraPoint(Point.fromLngLat(0.0d, 0.0d)).cameraAuto(false).attribution(true).width(250).logo(true).attribution(true).retina(true).height(250).cameraZoom(0.0d).cameraPitch(0.0d).cameraBearing(0.0d).precision(0).retina(false);
    }

    private String generateLocationPathSegment() {
        if (precision() <= 0) {
            return String.format(Locale.US, "%f,%f,%f,%f,%f", Double.valueOf(cameraPoint().longitude()), Double.valueOf(cameraPoint().latitude()), Double.valueOf(cameraZoom()), Double.valueOf(cameraBearing()), Double.valueOf(cameraPitch()));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(TextUtils.formatCoordinate(cameraPoint().longitude(), precision()));
        arrayList.add(TextUtils.formatCoordinate(cameraPoint().latitude(), precision()));
        arrayList.add(TextUtils.formatCoordinate(cameraZoom(), precision()));
        arrayList.add(TextUtils.formatCoordinate(cameraBearing(), precision()));
        arrayList.add(TextUtils.formatCoordinate(cameraPitch(), precision()));
        return TextUtils.join(",", arrayList.toArray());
    }

    private String generateSizePathSegment() {
        Locale locale = Locale.US;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(width());
        objArr[1] = Integer.valueOf(height());
        objArr[2] = retina() ? "@2x" : "";
        return String.format(locale, "%dx%d%s", objArr);
    }

    @NonNull
    abstract String accessToken();

    abstract boolean attribution();

    @NonNull
    abstract String baseUrl();

    @Nullable
    abstract String beforeLayer();

    abstract boolean cameraAuto();

    abstract double cameraBearing();

    abstract double cameraPitch();

    @NonNull
    abstract Point cameraPoint();

    abstract double cameraZoom();

    @Nullable
    abstract GeoJson geoJson();

    abstract int height();

    abstract boolean logo();

    abstract int precision();

    abstract boolean retina();

    @Nullable
    abstract List<StaticMarkerAnnotation> staticMarkerAnnotations();

    @Nullable
    abstract List<StaticPolylineAnnotation> staticPolylineAnnotations();

    @NonNull
    abstract String styleId();

    public HttpUrl url() {
        HttpUrl.Builder builderAddQueryParameter = HttpUrl.parse(baseUrl()).newBuilder().addPathSegment("styles").addPathSegment("v1").addPathSegment(user()).addPathSegment(styleId()).addPathSegment("static").addQueryParameter(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, accessToken());
        ArrayList arrayList = new ArrayList();
        if (staticMarkerAnnotations() != null) {
            ArrayList arrayList2 = new ArrayList(staticMarkerAnnotations().size());
            Iterator<StaticMarkerAnnotation> it = staticMarkerAnnotations().iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().url());
            }
            arrayList.addAll(arrayList2);
        }
        if (staticPolylineAnnotations() != null) {
            String[] strArr = new String[staticPolylineAnnotations().size()];
            for (StaticPolylineAnnotation staticPolylineAnnotation : staticPolylineAnnotations()) {
                strArr[staticPolylineAnnotations().indexOf(staticPolylineAnnotation)] = staticPolylineAnnotation.url();
            }
            arrayList.addAll(Arrays.asList(strArr));
        }
        if (geoJson() != null) {
            arrayList.add(String.format(Locale.US, "geojson(%s)", geoJson().toJson()));
        }
        if (!arrayList.isEmpty()) {
            builderAddQueryParameter.addPathSegment(TextUtils.join(",", arrayList.toArray()));
        }
        builderAddQueryParameter.addPathSegment(cameraAuto() ? "auto" : generateLocationPathSegment());
        if (beforeLayer() != null) {
            builderAddQueryParameter.addQueryParameter(BEFORE_LAYER, beforeLayer());
        }
        if (!attribution()) {
            builderAddQueryParameter.addQueryParameter("attribution", DirectionsCriteria.OVERVIEW_FALSE);
        }
        if (!logo()) {
            builderAddQueryParameter.addQueryParameter("logo", DirectionsCriteria.OVERVIEW_FALSE);
        }
        builderAddQueryParameter.addPathSegment(generateSizePathSegment());
        return builderAddQueryParameter.build();
    }

    @NonNull
    abstract String user();

    abstract int width();
}
