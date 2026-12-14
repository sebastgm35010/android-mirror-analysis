package com.mapbox.navigation.ui.maps.route.line.api;

import androidx.annotation.VisibleForTesting;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.QueryFeaturesCallback;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.ScreenCoordinate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J;\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/SinglePointClosestRouteHandler;", "Lcom/mapbox/navigation/ui/maps/route/line/api/ClosestRouteHandler;", "layerIds", "", "", "(Ljava/util/List;)V", "getLayerIds$libnavui_maps_release", "()Ljava/util/List;", "handle", "Lcom/mapbox/bindgen/Expected;", "", "", "map", "Lcom/mapbox/maps/MapboxMap;", "clickPoint", "Lcom/mapbox/maps/ScreenCoordinate;", "features", "Lcom/mapbox/geojson/FeatureCollection;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/ScreenCoordinate;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SinglePointClosestRouteHandler implements ClosestRouteHandler {

    @NotNull
    private final List<String> layerIds;

    public SinglePointClosestRouteHandler(@NotNull List<String> layerIds) {
        Intrinsics.j(layerIds, "layerIds");
        this.layerIds = layerIds;
    }

    @VisibleForTesting
    @NotNull
    public final List<String> getLayerIds$libnavui_maps_release() {
        return this.layerIds;
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.api.ClosestRouteHandler
    @Nullable
    public Object handle(@NotNull MapboxMap mapboxMap, @NotNull ScreenCoordinate screenCoordinate, @NotNull final List<FeatureCollection> list, @NotNull Continuation<? super Expected<Unit, Integer>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.b(continuation));
        mapboxMap.queryRenderedFeatures(screenCoordinate, new RenderedQueryOptions(getLayerIds$libnavui_maps_release(), null), new QueryFeaturesCallback() { // from class: com.mapbox.navigation.ui.maps.route.line.api.SinglePointClosestRouteHandler$handle$2$1
            @Override // com.mapbox.maps.QueryFeaturesCallback
            public final void run(@NotNull Expected<String, List<QueriedFeature>> it) {
                Intrinsics.j(it, "it");
                ClosestRouteUtils closestRouteUtils = ClosestRouteUtils.INSTANCE;
                List<QueriedFeature> value = it.getValue();
                if (value == null) {
                    value = kotlin.collections.f.k();
                }
                safeContinuation.resumeWith(Result.b(closestRouteUtils.getIndexOfFirstFeature(value, list)));
            }
        });
        Object objA = safeContinuation.a();
        if (objA == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objA;
    }
}
