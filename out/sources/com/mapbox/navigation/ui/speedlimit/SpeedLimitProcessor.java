package com.mapbox.navigation.ui.speedlimit;

import com.mapbox.navigation.base.formatter.UnitType;
import com.mapbox.navigation.base.speed.model.SpeedUnit;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.speedlimit.model.SpeedData;
import com.umeng.commonsdk.framework.UMModuleRegister;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitProcessor;", "", "()V", "calculateSpeedLimitUpdate", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitResult;", "action", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction$CalculateSpeedLimitUpdate;", "getPostedAndCurrentSpeed", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction$FindPostedAndCurrentSpeed;", UMModuleRegister.PROCESS, "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedLimitProcessor {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnitType.values().length];
            iArr[UnitType.METRIC.ordinal()] = 1;
            iArr[UnitType.IMPERIAL.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final SpeedLimitResult calculateSpeedLimitUpdate(SpeedLimitAction.CalculateSpeedLimitUpdate action) {
        Integer speedKmph = action.getSpeedLimit().getSpeedKmph();
        return new SpeedLimitResult.SpeedLimitCalculation(speedKmph == null ? 0 : speedKmph.intValue(), action.getSpeedLimit().getSpeedLimitUnit(), action.getSpeedLimit().getSpeedLimitSign());
    }

    private final SpeedLimitResult getPostedAndCurrentSpeed(SpeedLimitAction.FindPostedAndCurrentSpeed action) {
        Integer numValueOf;
        SpeedUnit speedUnit;
        LocationMatcherResult locationMatcherResult = action.getLocationMatcherResult();
        int iIntValue = action.getFormatter().format(new SpeedData(locationMatcherResult.getEnhancedLocation().getSpeed(), SpeedUnit.METERS_PER_SECOND, action.getDistanceFormatterOptions().getUnitType())).intValue();
        Integer speed = locationMatcherResult.getSpeedLimitInfo().getSpeed();
        if (speed == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(action.getFormatter().format(new SpeedData(speed.intValue(), locationMatcherResult.getSpeedLimitInfo().getUnit(), action.getDistanceFormatterOptions().getUnitType())).intValue());
        }
        int i7 = WhenMappings.$EnumSwitchMapping$0[action.getDistanceFormatterOptions().getUnitType().ordinal()];
        if (i7 == 1) {
            speedUnit = SpeedUnit.KILOMETERS_PER_HOUR;
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            speedUnit = SpeedUnit.MILES_PER_HOUR;
        }
        return new SpeedLimitResult.PostedAndCurrentSpeed(numValueOf, iIntValue, speedUnit, locationMatcherResult.getSpeedLimitInfo().getSign());
    }

    @NotNull
    public final SpeedLimitResult process(@NotNull SpeedLimitAction action) {
        Intrinsics.j(action, "action");
        if (action instanceof SpeedLimitAction.CalculateSpeedLimitUpdate) {
            return calculateSpeedLimitUpdate((SpeedLimitAction.CalculateSpeedLimitUpdate) action);
        }
        if (action instanceof SpeedLimitAction.FindPostedAndCurrentSpeed) {
            return getPostedAndCurrentSpeed((SpeedLimitAction.FindPostedAndCurrentSpeed) action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
