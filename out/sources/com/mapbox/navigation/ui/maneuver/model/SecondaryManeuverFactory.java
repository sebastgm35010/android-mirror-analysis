package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import com.mapbox.turf.TurfConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuverFactory;", "", "()V", "buildSecondaryManeuver", "Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "id", "", "text", "type", TurfConstants.UNIT_DEGREES, "", "modifier", "drivingSide", "componentList", "", "Lcom/mapbox/navigation/ui/maneuver/model/Component;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SecondaryManeuverFactory {

    @NotNull
    public static final SecondaryManeuverFactory INSTANCE = new SecondaryManeuverFactory();

    private SecondaryManeuverFactory() {
    }

    @JvmStatic
    @NotNull
    public static final SecondaryManeuver buildSecondaryManeuver(@NotNull String id, @NotNull String text, @NotNull String type, double degrees, @NotNull String modifier, @NotNull String drivingSide, @NotNull List<Component> componentList) {
        Intrinsics.j(id, "id");
        Intrinsics.j(text, "text");
        Intrinsics.j(type, "type");
        Intrinsics.j(modifier, "modifier");
        Intrinsics.j(drivingSide, "drivingSide");
        Intrinsics.j(componentList, "componentList");
        return new SecondaryManeuver(id, text, type, Double.valueOf(degrees), modifier, drivingSide, componentList);
    }
}
