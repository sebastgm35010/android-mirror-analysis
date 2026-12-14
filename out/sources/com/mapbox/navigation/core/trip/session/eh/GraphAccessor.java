package com.mapbox.navigation.core.trip.session.eh;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.internal.factory.EHorizonFactory;
import com.mapbox.navigation.base.trip.model.eh.EHorizonEdgeMetadata;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPath;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPosition;
import com.mapbox.navigation.core.adas.EdgeAdasAttributes;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigator.EdgeMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/eh/GraphAccessor;", "", "navigator", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "(Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;)V", "getAdasisEdgeAttributes", "Lcom/mapbox/navigation/core/adas/AdasEdgeAttributes;", "edgeId", "", "getEdgeMetadata", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdgeMetadata;", "getEdgeShape", "", "Lcom/mapbox/geojson/Point;", "getGraphPositionCoordinate", "graphPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "getPathShape", "graphPath", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GraphAccessor {

    @NotNull
    private final MapboxNativeNavigator navigator;

    public GraphAccessor(@NotNull MapboxNativeNavigator navigator) {
        Intrinsics.j(navigator, "navigator");
        this.navigator = navigator;
    }

    @ExperimentalPreviewMapboxNavigationAPI
    @Nullable
    public final EdgeAdasAttributes getAdasisEdgeAttributes(long edgeId) {
        com.mapbox.navigator.EdgeAdasAttributes adasAttributes = this.navigator.getGraphAccessor().getAdasAttributes(edgeId);
        if (adasAttributes == null) {
            return null;
        }
        return EdgeAdasAttributes.INSTANCE.createFromNativeObject(adasAttributes);
    }

    @Nullable
    public final EHorizonEdgeMetadata getEdgeMetadata(long edgeId) {
        EdgeMetadata edgeMetadata = this.navigator.getGraphAccessor().getEdgeMetadata(edgeId);
        if (edgeMetadata == null) {
            return null;
        }
        return EHorizonFactory.INSTANCE.buildEHorizonEdgeMetadata(edgeMetadata);
    }

    @Nullable
    public final List<Point> getEdgeShape(long edgeId) {
        return this.navigator.getGraphAccessor().getEdgeShape(edgeId);
    }

    @Nullable
    public final Point getGraphPositionCoordinate(@NotNull EHorizonGraphPosition graphPosition) {
        Intrinsics.j(graphPosition, "graphPosition");
        return this.navigator.getGraphAccessor().getPositionCoordinate(EHorizonFactory.INSTANCE.buildNativeGraphPosition(graphPosition));
    }

    @Nullable
    public final List<Point> getPathShape(@NotNull EHorizonGraphPath graphPath) {
        Intrinsics.j(graphPath, "graphPath");
        return this.navigator.getGraphAccessor().getPathShape(EHorizonFactory.INSTANCE.buildNativeGraphPath(graphPath));
    }
}
