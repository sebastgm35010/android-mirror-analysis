package com.mapbox.navigation.ui.tripprogress.api;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.ui.tripprogress.TripProgressAction;
import com.mapbox.navigation.ui.tripprogress.TripProgressProcessor;
import com.mapbox.navigation.ui.tripprogress.TripProgressResult;
import com.mapbox.navigation.ui.tripprogress.model.RouteLegTripOverview;
import com.mapbox.navigation.ui.tripprogress.model.TripOverviewError;
import com.mapbox.navigation.ui.tripprogress.model.TripOverviewValue;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateFormatter;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0004R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/api/MapboxTripProgressApi;", "", "formatter", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "(Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;)V", "processor", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressProcessor;", "(Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;Lcom/mapbox/navigation/ui/tripprogress/TripProgressProcessor;)V", "getFormatter", "()Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "setFormatter", "getTripDetails", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/tripprogress/model/TripOverviewError;", "Lcom/mapbox/navigation/ui/tripprogress/model/TripOverviewValue;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "getTripProgress", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateValue;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxTripProgressApi {

    @NotNull
    private TripProgressUpdateFormatter formatter;

    @NotNull
    private final TripProgressProcessor processor;

    public MapboxTripProgressApi(@NotNull TripProgressUpdateFormatter formatter, @NotNull TripProgressProcessor processor) {
        Intrinsics.j(formatter, "formatter");
        Intrinsics.j(processor, "processor");
        this.formatter = formatter;
        this.processor = processor;
    }

    @NotNull
    public final TripProgressUpdateFormatter getFormatter() {
        return this.formatter;
    }

    @NotNull
    public final Expected<TripOverviewError, TripOverviewValue> getTripDetails(@NotNull NavigationRoute route) {
        Intrinsics.j(route, "route");
        TripProgressResult.TripOverview tripOverview = (TripProgressResult.TripOverview) this.processor.process(new TripProgressAction.CalculateTripDetails(route));
        if (!(tripOverview instanceof TripProgressResult.TripOverview.Success)) {
            if (!(tripOverview instanceof TripProgressResult.TripOverview.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            TripProgressResult.TripOverview.Failure failure = (TripProgressResult.TripOverview.Failure) tripOverview;
            Expected<TripOverviewError, TripOverviewValue> expectedCreateError = ExpectedFactory.createError(new TripOverviewError(failure.getErrorMessage(), failure.getThrowable()));
            Intrinsics.i(expectedCreateError, "{\n                Expect…          )\n            }");
            return expectedCreateError;
        }
        TripProgressResult.TripOverview.Success success = (TripProgressResult.TripOverview.Success) tripOverview;
        List<TripProgressResult.TripOverview.RouteLegTripOverview> routeLegTripDetail = success.getRouteLegTripDetail();
        ArrayList arrayList = new ArrayList(g.v(routeLegTripDetail, 10));
        for (TripProgressResult.TripOverview.RouteLegTripOverview routeLegTripOverview : routeLegTripDetail) {
            arrayList.add(new RouteLegTripOverview(routeLegTripOverview.getLegIndex(), routeLegTripOverview.getLegTime(), routeLegTripOverview.getLegDistance(), routeLegTripOverview.getEstimatedTimeToArrival()));
        }
        Expected<TripOverviewError, TripOverviewValue> expectedCreateValue = ExpectedFactory.createValue(new TripOverviewValue(arrayList, success.getTotalTime(), success.getTotalDistance(), success.getTotalEstimatedTimeToArrival(), this.formatter));
        Intrinsics.i(expectedCreateValue, "{\n                Expect…          )\n            }");
        return expectedCreateValue;
    }

    @NotNull
    public final TripProgressUpdateValue getTripProgress(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        TripProgressResult.RouteProgressCalculation routeProgressCalculation = (TripProgressResult.RouteProgressCalculation) this.processor.process(new TripProgressAction.CalculateTripProgress(routeProgress));
        return new TripProgressUpdateValue(routeProgressCalculation.getEstimatedTimeToArrival(), routeProgressCalculation.getDistanceRemaining(), routeProgressCalculation.getCurrentLegTimeRemaining(), routeProgressCalculation.getTotalTimeRemaining(), routeProgressCalculation.getPercentRouteTraveled(), -1, this.formatter);
    }

    public final void setFormatter(@NotNull TripProgressUpdateFormatter tripProgressUpdateFormatter) {
        Intrinsics.j(tripProgressUpdateFormatter, "<set-?>");
        this.formatter = tripProgressUpdateFormatter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxTripProgressApi(@NotNull TripProgressUpdateFormatter formatter) {
        this(formatter, new TripProgressProcessor());
        Intrinsics.j(formatter, "formatter");
    }
}
