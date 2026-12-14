package com.mapbox.navigation.utils.internal;

import android.location.Location;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toPoint", "Lcom/mapbox/geojson/Point;", "Landroid/location/Location;", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ConversionUtilsKt {
    @NotNull
    public static final Point toPoint(@NotNull Location location) {
        Intrinsics.j(location, "<this>");
        Point pointFromLngLat = Point.fromLngLat(location.getLongitude(), location.getLatitude());
        Intrinsics.i(pointFromLngLat, "fromLngLat(this.longitude, this.latitude)");
        return pointFromLngLat;
    }
}
