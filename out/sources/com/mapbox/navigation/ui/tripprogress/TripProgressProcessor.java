package com.mapbox.navigation.ui.tripprogress;

import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressProcessor;", "", "()V", "calculateTripDetails", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview;", "action", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction$CalculateTripDetails;", "calculateTripProgress", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$RouteProgressCalculation;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction$CalculateTripProgress;", "getPercentDistanceTraveled", "", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", UMModuleRegister.PROCESS, "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressAction;", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TripProgressProcessor {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RouteProgressState.values().length];
            iArr[RouteProgressState.COMPLETE.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final TripProgressResult.TripOverview calculateTripDetails(TripProgressAction.CalculateTripDetails action) {
        Unit unit;
        Boolean boolValueOf;
        ArrayList arrayList = new ArrayList();
        List<RouteLeg> listLegs = action.getRoute().getDirectionsRoute().legs();
        if (listLegs != null) {
            int i7 = 0;
            for (Object obj : listLegs) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                RouteLeg routeLeg = (RouteLeg) obj;
                Double dDuration = routeLeg.duration();
                Double dDistance = routeLeg.distance();
                if (dDuration == null || dDistance == null) {
                    boolValueOf = null;
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(13, (int) dDuration.doubleValue());
                    boolValueOf = Boolean.valueOf(arrayList.add(new TripProgressResult.TripOverview.RouteLegTripOverview(i7, dDuration.doubleValue(), dDistance.doubleValue(), calendar.getTimeInMillis())));
                }
                if (boolValueOf == null) {
                    return new TripProgressResult.TripOverview.Failure("RouteLeg duration and RouteLeg distance cannot be null", null);
                }
                i7 = i8;
            }
            unit = Unit.f48771a;
        } else {
            unit = null;
        }
        if (unit == null) {
            return new TripProgressResult.TripOverview.Failure("Directions route should not have null RouteLegs", null);
        }
        Double dDuration2 = action.getRoute().getDirectionsRoute().duration();
        Intrinsics.i(dDuration2, "action.route.directionsRoute.duration()");
        double dDoubleValue = dDuration2.doubleValue();
        Double dDistance2 = action.getRoute().getDirectionsRoute().distance();
        Intrinsics.i(dDistance2, "action.route.directionsRoute.distance()");
        double dDoubleValue2 = dDistance2.doubleValue();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(13, (int) action.getRoute().getDirectionsRoute().duration().doubleValue());
        return new TripProgressResult.TripOverview.Success(arrayList, dDoubleValue, dDoubleValue2, calendar2.getTimeInMillis());
    }

    private final TripProgressResult.RouteProgressCalculation calculateTripProgress(TripProgressAction.CalculateTripProgress action) {
        Calendar calendar;
        if (action.getRouteProgress().getCurrentState() == RouteProgressState.COMPLETE) {
            calendar = Calendar.getInstance();
        } else {
            calendar = Calendar.getInstance();
            calendar.add(13, (int) action.getRouteProgress().getDurationRemaining());
        }
        float percentDistanceTraveled = getPercentDistanceTraveled(action.getRouteProgress());
        if (WhenMappings.$EnumSwitchMapping$0[action.getRouteProgress().getCurrentState().ordinal()] == 1) {
            return new TripProgressResult.RouteProgressCalculation(Calendar.getInstance().getTimeInMillis(), 0.0d, 0.0d, 0.0d, 100.0d);
        }
        long timeInMillis = calendar.getTimeInMillis();
        double distanceRemaining = action.getRouteProgress().getDistanceRemaining();
        RouteLegProgress currentLegProgress = action.getRouteProgress().getCurrentLegProgress();
        return new TripProgressResult.RouteProgressCalculation(timeInMillis, distanceRemaining, currentLegProgress == null ? 0.0d : currentLegProgress.getDurationRemaining(), action.getRouteProgress().getDurationRemaining(), percentDistanceTraveled);
    }

    private final float getPercentDistanceTraveled(RouteProgress routeProgress) {
        return routeProgress.getDistanceTraveled() / (routeProgress.getDistanceRemaining() + routeProgress.getDistanceTraveled());
    }

    @NotNull
    public final TripProgressResult process(@NotNull TripProgressAction action) {
        Intrinsics.j(action, "action");
        if (action instanceof TripProgressAction.CalculateTripDetails) {
            return calculateTripDetails((TripProgressAction.CalculateTripDetails) action);
        }
        if (action instanceof TripProgressAction.CalculateTripProgress) {
            return calculateTripProgress((TripProgressAction.CalculateTripProgress) action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
