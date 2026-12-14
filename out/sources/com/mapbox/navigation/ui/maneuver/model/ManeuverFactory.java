package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverFactory;", "", "()V", "buildManeuver", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "primary", "Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "stepDistance", "Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;", "secondary", "Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "sub", "Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;", BannerComponents.LANE, "Lcom/mapbox/navigation/ui/maneuver/model/Lane;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverFactory {

    @NotNull
    public static final ManeuverFactory INSTANCE = new ManeuverFactory();

    private ManeuverFactory() {
    }

    @JvmStatic
    @NotNull
    public static final Maneuver buildManeuver(@NotNull PrimaryManeuver primary, @NotNull StepDistance stepDistance, @Nullable SecondaryManeuver secondary, @Nullable SubManeuver sub, @Nullable Lane lane, @NotNull Point point) {
        Intrinsics.j(primary, "primary");
        Intrinsics.j(stepDistance, "stepDistance");
        Intrinsics.j(point, "point");
        return new Maneuver(primary, stepDistance, secondary, sub, lane, point);
    }
}
