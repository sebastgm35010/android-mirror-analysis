package com.mapbox.navigation.ui.speedlimit.model;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.navigation.base.formatter.UnitType;
import com.mapbox.navigation.base.speed.model.SpeedUnit;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\f\u0010\u000f\u001a\u00020\n*\u00020\nH\u0002J\f\u0010\u0010\u001a\u00020\n*\u00020\nH\u0002J\f\u0010\u0011\u001a\u00020\n*\u00020\nH\u0002J\f\u0010\u0012\u001a\u00020\n*\u00020\nH\u0002J\f\u0010\u0013\u001a\u00020\n*\u00020\nH\u0002J\f\u0010\u0014\u001a\u00020\n*\u00020\nH\u0002¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/PostedAndCurrentSpeedFormatter;", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "Lcom/mapbox/navigation/ui/speedlimit/model/SpeedData;", "", "()V", "format", "update", "(Lcom/mapbox/navigation/ui/speedlimit/model/SpeedData;)Ljava/lang/Integer;", "getPostedSpeedLimit", DirectionsCriteria.ANNOTATION_SPEED, "", "fromUnit", "Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "toUnit", "Lcom/mapbox/navigation/base/formatter/UnitType;", "kilometersToMiles", "metersPerSecondToKilometersPerHour", "metersPerSecondToMilesPerHour", "metersToKilometers", "metersToMiles", "milesToKilometers", "Companion", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PostedAndCurrentSpeedFormatter implements ValueFormatter<SpeedData, Integer> {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final double KILOMETERS_IN_MILE = 1.609d;

    @Deprecated
    private static final double METERS_IN_KILOMETER = 1000.0d;

    @Deprecated
    private static final int SECONDS_IN_HOUR = 3600;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/PostedAndCurrentSpeedFormatter$Companion;", "", "()V", "KILOMETERS_IN_MILE", "", "METERS_IN_KILOMETER", "SECONDS_IN_HOUR", "", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SpeedUnit.values().length];
            iArr[SpeedUnit.METERS_PER_SECOND.ordinal()] = 1;
            iArr[SpeedUnit.KILOMETERS_PER_HOUR.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[UnitType.values().length];
            iArr2[UnitType.IMPERIAL.ordinal()] = 1;
            iArr2[UnitType.METRIC.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final int getPostedSpeedLimit(double speed, SpeedUnit fromUnit, UnitType toUnit) {
        double dMetersPerSecondToMilesPerHour;
        int iB;
        int i7 = WhenMappings.$EnumSwitchMapping$0[fromUnit.ordinal()];
        if (i7 == 1) {
            int i8 = WhenMappings.$EnumSwitchMapping$1[toUnit.ordinal()];
            if (i8 == 1) {
                dMetersPerSecondToMilesPerHour = metersPerSecondToMilesPerHour(speed);
            } else {
                if (i8 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                dMetersPerSecondToMilesPerHour = metersPerSecondToKilometersPerHour(speed);
            }
            return c.b(dMetersPerSecondToMilesPerHour);
        }
        if (i7 != 2) {
            int i9 = WhenMappings.$EnumSwitchMapping$1[toUnit.ordinal()];
            if (i9 == 1) {
                return c.b(speed);
            }
            if (i9 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iB = c.b(milesToKilometers(speed) / ((double) 5));
        } else {
            int i10 = WhenMappings.$EnumSwitchMapping$1[toUnit.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return c.b(speed);
                }
                throw new NoWhenBranchMatchedException();
            }
            iB = c.b(kilometersToMiles(speed) / ((double) 5));
        }
        return iB * 5;
    }

    private final double kilometersToMiles(double d7) {
        return d7 / KILOMETERS_IN_MILE;
    }

    private final double metersPerSecondToKilometersPerHour(double d7) {
        return metersToKilometers(d7) * ((double) 3600);
    }

    private final double metersPerSecondToMilesPerHour(double d7) {
        return metersToMiles(d7) * ((double) 3600);
    }

    private final double metersToKilometers(double d7) {
        return d7 / 1000.0d;
    }

    private final double metersToMiles(double d7) {
        return kilometersToMiles(metersToKilometers(d7));
    }

    private final double milesToKilometers(double d7) {
        return d7 * KILOMETERS_IN_MILE;
    }

    @Override // com.mapbox.navigation.ui.base.formatter.ValueFormatter
    @NotNull
    public Integer format(@NotNull SpeedData update) {
        Intrinsics.j(update, "update");
        return Integer.valueOf(getPostedSpeedLimit(update.getSpeed(), update.getFromUnit(), update.getToUnit()));
    }
}
