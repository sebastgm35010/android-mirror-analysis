package com.mapbox.maps.plugin.delegates;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.QueryFeaturesCallback;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.ScreenBox;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.SourceQueryOptions;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'J(\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'J \u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/plugin/delegates/MapFeatureQueryDelegate;", "", "executeOnRenderThread", "", "runnable", "Ljava/lang/Runnable;", "queryRenderedFeatures", "Lcom/mapbox/common/Cancelable;", "geometry", "Lcom/mapbox/maps/RenderedQueryGeometry;", "options", "Lcom/mapbox/maps/RenderedQueryOptions;", "callback", "Lcom/mapbox/maps/QueryFeaturesCallback;", "box", "Lcom/mapbox/maps/ScreenBox;", "pixel", "Lcom/mapbox/maps/ScreenCoordinate;", "shape", "", "querySourceFeatures", "sourceId", "", "Lcom/mapbox/maps/SourceQueryOptions;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapFeatureQueryDelegate {
    void executeOnRenderThread(@NotNull Runnable runnable);

    @NotNull
    Cancelable queryRenderedFeatures(@NotNull RenderedQueryGeometry geometry, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback);

    @Deprecated(message = "Should be replaced overloaded function taking RenderedQueryGeometry and returning cancelable", replaceWith = @ReplaceWith(expression = "queryRenderedFeatures(RenderedQueryGeometry(box), options, callback)", imports = {"com.mapbox.maps.RenderedQueryGeometry"}))
    void queryRenderedFeatures(@NotNull ScreenBox box, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback);

    @Deprecated(message = "Should be replaced overloaded function taking RenderedQueryGeometry and returning cancelable", replaceWith = @ReplaceWith(expression = "queryRenderedFeatures(RenderedQueryGeometry(pixel), options, callback)", imports = {"com.mapbox.maps.RenderedQueryGeometry"}))
    void queryRenderedFeatures(@NotNull ScreenCoordinate pixel, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback);

    @Deprecated(message = "Should be replaced overloaded function taking RenderedQueryGeometry and returning cancelable", replaceWith = @ReplaceWith(expression = "queryRenderedFeatures(RenderedQueryGeometry(shape), options, callback)", imports = {"com.mapbox.maps.RenderedQueryGeometry"}))
    void queryRenderedFeatures(@NotNull List<ScreenCoordinate> shape, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback);

    void querySourceFeatures(@NotNull String sourceId, @NotNull SourceQueryOptions options, @NotNull QueryFeaturesCallback callback);
}
