package com.mapbox.navigation.ui.maps.camera.data;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJ8\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003H&J2\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0003H&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/FollowingCameraFramingStrategy;", "", "getPointsToFrameAfterCurrentManeuver", "", "Lcom/mapbox/geojson/Point;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "followingFrameOptions", "Lcom/mapbox/navigation/ui/maps/camera/data/FollowingFrameOptions;", "postManeuverFramingPoints", "getPointsToFrameOnCurrentStep", "averageIntersectionDistancesOnRoute", "", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface FollowingCameraFramingStrategy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/FollowingCameraFramingStrategy$Companion;", "", "()V", "Default", "Lcom/mapbox/navigation/ui/maps/camera/data/FollowingCameraFramingStrategy;", "getDefault", "()Lcom/mapbox/navigation/ui/maps/camera/data/FollowingCameraFramingStrategy;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final FollowingCameraFramingStrategy Default = MapboxFollowingCameraFramingStrategy.INSTANCE;

        private Companion() {
        }

        @NotNull
        public final FollowingCameraFramingStrategy getDefault() {
            return Default;
        }
    }

    @NotNull
    List<Point> getPointsToFrameAfterCurrentManeuver(@NotNull RouteProgress routeProgress, @NotNull FollowingFrameOptions followingFrameOptions, @NotNull List<? extends List<? extends List<Point>>> postManeuverFramingPoints);

    @NotNull
    List<Point> getPointsToFrameOnCurrentStep(@NotNull RouteProgress routeProgress, @NotNull FollowingFrameOptions followingFrameOptions, @NotNull List<? extends List<Double>> averageIntersectionDistancesOnRoute);
}
