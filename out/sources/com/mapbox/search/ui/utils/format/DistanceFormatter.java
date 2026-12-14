package com.mapbox.search.ui.utils.format;

import android.content.Context;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.view.DistanceUnitType;
import com.mapbox.turf.TurfConstants;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/ui/utils/format/DistanceFormatter;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "format", "", "distanceMeters", "", "distanceUnit", "Lcom/mapbox/search/ui/view/DistanceUnitType;", "formatImperialUnitSystem", "formatMetricUnitSystem", "Companion", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DistanceFormatter {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final DecimalFormat DISTANCE_FORMAT = new DecimalFormat("#.#");

    @Deprecated
    public static final double DIST_TO_DROP_DIGITS_AFTER_COMMA_KM = 100.0d;

    @Deprecated
    public static final double KM = 1000.0d;

    @Deprecated
    private static final double METERS_TO_MILES_MULTIPLIER = 6.21371E-4d;

    @Deprecated
    private static final double MILES_TO_FEET_MULTIPLIER = 5280.0d;

    @Deprecated
    public static final double MILES_TO_FOOT_THRESHOLD = 0.1d;

    @NotNull
    private final Context context;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/ui/utils/format/DistanceFormatter$Companion;", "", "()V", "DISTANCE_FORMAT", "Ljava/text/DecimalFormat;", "getDISTANCE_FORMAT", "()Ljava/text/DecimalFormat;", "DIST_TO_DROP_DIGITS_AFTER_COMMA_KM", "", "KM", "METERS_TO_MILES_MULTIPLIER", "MILES_TO_FEET_MULTIPLIER", "MILES_TO_FOOT_THRESHOLD", "metersToMiles", TurfConstants.UNIT_METERS, "milesToFeet", TurfConstants.UNIT_MILES, "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DecimalFormat getDISTANCE_FORMAT() {
            return DistanceFormatter.DISTANCE_FORMAT;
        }

        public final double metersToMiles(double meters) {
            return meters * DistanceFormatter.METERS_TO_MILES_MULTIPLIER;
        }

        public final double milesToFeet(double miles) {
            return miles * DistanceFormatter.MILES_TO_FEET_MULTIPLIER;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DistanceUnitType.values().length];
            iArr[DistanceUnitType.METRIC.ordinal()] = 1;
            iArr[DistanceUnitType.IMPERIAL.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DistanceFormatter(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
    }

    private final String formatImperialUnitSystem(double distanceMeters) {
        Companion companion = Companion;
        double dMetersToMiles = companion.metersToMiles(distanceMeters);
        if (dMetersToMiles >= 0.1d) {
            String string = this.context.getString(R.string.mapbox_search_sdk_distance_miles, DISTANCE_FORMAT.format(dMetersToMiles));
            Intrinsics.i(string, "{\n            context.ge….format(miles))\n        }");
            return string;
        }
        String string2 = this.context.getString(R.string.mapbox_search_sdk_distance_feet, String.valueOf((int) companion.milesToFeet(dMetersToMiles)));
        Intrinsics.i(string2, "{\n            val feet =…t().toString())\n        }");
        return string2;
    }

    private final String formatMetricUnitSystem(double distanceMeters) {
        if (distanceMeters < 1000.0d) {
            String string = this.context.getString(R.string.mapbox_search_sdk_distance_meters, String.valueOf((int) distanceMeters));
            Intrinsics.i(string, "{\n            context.ge…t().toString())\n        }");
            return string;
        }
        double d7 = distanceMeters / 1000.0d;
        if (d7 > 100.0d) {
            d7 = (int) d7;
        }
        String string2 = this.context.getString(R.string.mapbox_search_sdk_distance_km, DISTANCE_FORMAT.format(d7));
        Intrinsics.i(string2, "{\n            var distan…eInKilometres))\n        }");
        return string2;
    }

    @NotNull
    public final String format(double distanceMeters, @NotNull DistanceUnitType distanceUnit) {
        Intrinsics.j(distanceUnit, "distanceUnit");
        int i7 = WhenMappings.$EnumSwitchMapping$0[distanceUnit.ordinal()];
        if (i7 == 1) {
            return formatMetricUnitSystem(distanceMeters);
        }
        if (i7 == 2) {
            return formatImperialUnitSystem(distanceMeters);
        }
        throw new NoWhenBranchMatchedException();
    }
}
