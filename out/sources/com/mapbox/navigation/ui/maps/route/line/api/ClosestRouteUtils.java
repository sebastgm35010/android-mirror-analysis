package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.QueriedFeature;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/ClosestRouteUtils;", "", "()V", "getIndexOfFirstFeature", "Lcom/mapbox/bindgen/Expected;", "", "", "features", "", "Lcom/mapbox/maps/QueriedFeature;", "routeFeatures", "Lcom/mapbox/geojson/FeatureCollection;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ClosestRouteUtils {

    @NotNull
    public static final ClosestRouteUtils INSTANCE = new ClosestRouteUtils();

    private ClosestRouteUtils() {
    }

    @NotNull
    public final Expected<Unit, Integer> getIndexOfFirstFeature(@NotNull List<QueriedFeature> features, @NotNull List<FeatureCollection> routeFeatures) {
        Feature feature;
        Feature feature2;
        Intrinsics.j(features, "features");
        Intrinsics.j(routeFeatures, "routeFeatures");
        QueriedFeature queriedFeature = (QueriedFeature) CollectionsKt___CollectionsKt.i0(features);
        String strId = (queriedFeature == null || (feature = queriedFeature.getFeature()) == null) ? null : feature.id();
        if (strId == null) {
            Expected<Unit, Integer> expectedCreateError = ExpectedFactory.createError(Unit.f48771a);
            Intrinsics.i(expectedCreateError, "createError(Unit)");
            return expectedCreateError;
        }
        Iterator<FeatureCollection> it = routeFeatures.iterator();
        int i7 = 0;
        while (true) {
            if (!it.hasNext()) {
                i7 = -1;
                break;
            }
            List<Feature> listFeatures = it.next().features();
            if (Intrinsics.e((listFeatures == null || (feature2 = (Feature) CollectionsKt___CollectionsKt.i0(listFeatures)) == null) ? null : feature2.id(), strId)) {
                break;
            }
            i7++;
        }
        if (i7 >= 0) {
            Expected<Unit, Integer> expectedCreateValue = ExpectedFactory.createValue(Integer.valueOf(i7));
            Intrinsics.i(expectedCreateValue, "{\n            ExpectedFa…ateValue(index)\n        }");
            return expectedCreateValue;
        }
        Expected<Unit, Integer> expectedCreateError2 = ExpectedFactory.createError(Unit.f48771a);
        Intrinsics.i(expectedCreateError2, "{\n            ExpectedFa…eateError(Unit)\n        }");
        return expectedCreateError2;
    }
}
