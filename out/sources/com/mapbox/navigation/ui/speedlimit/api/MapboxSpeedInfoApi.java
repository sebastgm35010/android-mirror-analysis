package com.mapbox.navigation.ui.speedlimit.api;

import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import com.mapbox.navigation.ui.speedlimit.SpeedLimitAction;
import com.mapbox.navigation.ui.speedlimit.SpeedLimitProcessor;
import com.mapbox.navigation.ui.speedlimit.SpeedLimitResult;
import com.mapbox.navigation.ui.speedlimit.model.PostedAndCurrentSpeedFormatter;
import com.mapbox.navigation.ui.speedlimit.model.SpeedData;
import com.mapbox.navigation.ui.speedlimit.model.SpeedInfoValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/api/MapboxSpeedInfoApi;", "", "()V", "processor", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitProcessor;", "(Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitProcessor;)V", "updatePostedAndCurrentSpeed", "Lcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoValue;", "locationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "distanceFormatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "formatter", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "Lcom/mapbox/navigation/ui/speedlimit/model/SpeedData;", "", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSpeedInfoApi {

    @NotNull
    private final SpeedLimitProcessor processor;

    public MapboxSpeedInfoApi(@NotNull SpeedLimitProcessor processor) {
        Intrinsics.j(processor, "processor");
        this.processor = processor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpeedInfoValue updatePostedAndCurrentSpeed$default(MapboxSpeedInfoApi mapboxSpeedInfoApi, LocationMatcherResult locationMatcherResult, DistanceFormatterOptions distanceFormatterOptions, ValueFormatter valueFormatter, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            valueFormatter = new PostedAndCurrentSpeedFormatter();
        }
        return mapboxSpeedInfoApi.updatePostedAndCurrentSpeed(locationMatcherResult, distanceFormatterOptions, valueFormatter);
    }

    @NotNull
    public final SpeedInfoValue updatePostedAndCurrentSpeed(@NotNull LocationMatcherResult locationMatcherResult, @NotNull DistanceFormatterOptions distanceFormatterOptions, @NotNull ValueFormatter<? super SpeedData, Integer> formatter) {
        Intrinsics.j(locationMatcherResult, "locationMatcherResult");
        Intrinsics.j(distanceFormatterOptions, "distanceFormatterOptions");
        Intrinsics.j(formatter, "formatter");
        SpeedLimitResult.PostedAndCurrentSpeed postedAndCurrentSpeed = (SpeedLimitResult.PostedAndCurrentSpeed) this.processor.process(new SpeedLimitAction.FindPostedAndCurrentSpeed(formatter, locationMatcherResult, distanceFormatterOptions));
        return new SpeedInfoValue(postedAndCurrentSpeed.getPostedSpeed(), postedAndCurrentSpeed.getCurrentSpeed(), postedAndCurrentSpeed.getPostedSpeedUnit(), postedAndCurrentSpeed.getSpeedSignConvention());
    }

    public MapboxSpeedInfoApi() {
        this(new SpeedLimitProcessor());
    }
}
