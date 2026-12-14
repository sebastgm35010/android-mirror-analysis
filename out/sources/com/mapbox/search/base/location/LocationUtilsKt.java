package com.mapbox.search.base.location;

import android.content.Context;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.android.core.location.LocationEngineProvider;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.search.base.BaseSearchSdkInitializerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"calculateMapZoom", "", "bbox", "Lcom/mapbox/geojson/BoundingBox;", "defaultLocationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "context", "Landroid/content/Context;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LocationUtilsKt {
    public static final float calculateMapZoom(@NotNull BoundingBox bbox) {
        Intrinsics.j(bbox, "bbox");
        return (float) c.a(Math.min(360.0d / Math.max(Math.abs(bbox.west() - bbox.east()), 1.0E-5d), 180.0d / Math.max(Math.abs(bbox.north() - bbox.south()), 1.0E-5d)));
    }

    @NotNull
    public static final LocationEngine defaultLocationEngine(@NotNull Context context) {
        Intrinsics.j(context, "context");
        LocationEngine bestLocationEngine = LocationEngineProvider.getBestLocationEngine(context);
        Intrinsics.i(bestLocationEngine, "getBestLocationEngine(context)");
        return bestLocationEngine;
    }

    public static /* synthetic */ LocationEngine defaultLocationEngine$default(Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = BaseSearchSdkInitializerImpl.INSTANCE.getApp();
        }
        return defaultLocationEngine(context);
    }
}
