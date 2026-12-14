package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.navigation.ui.shield.model.RouteShield;
import com.mapbox.navigation.ui.shield.model.RouteShieldFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"SVG_EXTENSION", "", "toRouteShield", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", "libnavui-maneuver_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RoadShieldExKt {

    @NotNull
    private static final String SVG_EXTENSION = ".svg";

    @NotNull
    public static final RouteShield toRouteShield(@NotNull RoadShield roadShield) {
        Intrinsics.j(roadShield, "<this>");
        return RouteShieldFactory.buildRouteShield(roadShield.getShieldUrl(), roadShield.getShieldIcon(), o.b1(roadShield.getShieldUrl(), 4));
    }
}
