package com.mapbox.navigation.base.route;

import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.StepIntersection;
import com.mapbox.api.directions.v5.utils.ParseUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u0005\u001a\u0010\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"COMMA_DELIMETER", "", "exclusionViolations", "", "Lcom/mapbox/navigation/base/route/ExclusionViolation;", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "RouteExclusions")
public final class RouteExclusions {

    @NotNull
    private static final String COMMA_DELIMETER = ",";

    @NotNull
    public static final List<ExclusionViolation> exclusionViolations(@NotNull DirectionsRoute directionsRoute) {
        Intrinsics.j(directionsRoute, "<this>");
        return exclusionViolations(NavigationRouteEx.toNavigationRoute(directionsRoute));
    }

    @NotNull
    public static final List<ExclusionViolation> exclusionViolations(@NotNull NavigationRoute navigationRoute) {
        List<RouteLeg> listLegs;
        StepIntersection stepIntersection;
        Intrinsics.j(navigationRoute, "<this>");
        ArrayList arrayList = new ArrayList();
        List<String> toStrings = ParseUtils.parseToStrings(navigationRoute.getRouteOptions().exclude(), COMMA_DELIMETER);
        if (toStrings != null && (listLegs = navigationRoute.getDirectionsRoute().legs()) != null) {
            int i7 = 0;
            for (Object obj : listLegs) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                RouteLeg leg = (RouteLeg) obj;
                List<LegStep> listSteps = leg.steps();
                if (listSteps != null) {
                    int i9 = 0;
                    for (Object obj2 : listSteps) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            f.u();
                        }
                        LegStep step = (LegStep) obj2;
                        List<StepIntersection> listIntersections = step.intersections();
                        if (listIntersections != null) {
                            int i11 = 0;
                            for (Object obj3 : listIntersections) {
                                int i12 = i11 + 1;
                                if (i11 < 0) {
                                    f.u();
                                }
                                StepIntersection intersection = (StepIntersection) obj3;
                                List<String> listClasses = intersection.classes();
                                if (listClasses != null) {
                                    for (String classes : listClasses) {
                                        if (toStrings.contains(classes)) {
                                            Intrinsics.i(classes, "classes");
                                            DirectionsRoute directionsRoute = navigationRoute.getDirectionsRoute();
                                            Intrinsics.i(leg, "leg");
                                            Intrinsics.i(step, "step");
                                            Intrinsics.i(intersection, "intersection");
                                            stepIntersection = intersection;
                                            arrayList.add(new ExclusionViolation(classes, directionsRoute, i7, leg, i9, step, i11, stepIntersection));
                                        } else {
                                            stepIntersection = intersection;
                                        }
                                        intersection = stepIntersection;
                                        step = step;
                                        leg = leg;
                                    }
                                }
                                i11 = i12;
                                step = step;
                                leg = leg;
                            }
                        }
                        i9 = i10;
                        leg = leg;
                    }
                }
                i7 = i8;
            }
        }
        return arrayList;
    }
}
