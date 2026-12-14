package com.mapbox.navigation.core.telemetry;

import android.content.Context;
import android.location.Location;
import android.media.AudioManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.StepManeuver;
import com.mapbox.common.TelemetrySystemUtils;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.utils.PolylineUtils;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.core.telemetry.audio.AudioTypeChain;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u001a\b\u0010\u0007\u001a\u00020\bH\u0000\u001a\b\u0010\t\u001a\u00020\bH\u0000\u001a\b\u0010\n\u001a\u00020\bH\u0000\u001a\b\u0010\u000b\u001a\u00020\bH\u0000\u001a\u001a\u0010\f\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\u001a\u0010\f\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000\u001a\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0000\u001a\u0010\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u0012\u0010\u001b\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000\u001a\u0010\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"BRIGHTNESS_EXCEPTION_VALUE", "", "PERCENT_NORMALIZER", "", "SCREEN_BRIGHTNESS_MAX", "calculateScreenBrightnessPercentage", "screenBrightness", "navObtainUniversalSessionId", "", "navObtainUniversalTelemetryNavigationModeId", "navObtainUniversalTelemetryNavigationSessionId", "navObtainUniversalTelemetryTripId", "obtainAbsoluteDistance", "currentLocation", "Landroid/location/Location;", "finalPoint", "Lcom/mapbox/geojson/Point;", "currentPoint", "obtainAudioType", "context", "Landroid/content/Context;", "obtainGeometry", "directionsRoute", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "obtainRouteDestination", PlaceTypes.ROUTE, "obtainScreenBrightness", "obtainStepCount", "obtainVolumeLevel", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NavTelemetryUtilsKt {
    private static final int BRIGHTNESS_EXCEPTION_VALUE = -1;
    private static final double PERCENT_NORMALIZER = 100.0d;
    private static final double SCREEN_BRIGHTNESS_MAX = 255.0d;

    private static final int calculateScreenBrightnessPercentage(int i7) {
        return (int) Math.floor((((double) i7) * 100.0d) / SCREEN_BRIGHTNESS_MAX);
    }

    @NotNull
    public static final String navObtainUniversalSessionId() {
        String strObtainUniversalUniqueIdentifier = TelemetrySystemUtils.obtainUniversalUniqueIdentifier();
        Intrinsics.i(strObtainUniversalUniqueIdentifier, "obtainUniversalUniqueIdentifier()");
        return strObtainUniversalUniqueIdentifier;
    }

    @NotNull
    public static final String navObtainUniversalTelemetryNavigationModeId() {
        String strObtainUniversalUniqueIdentifier = TelemetrySystemUtils.obtainUniversalUniqueIdentifier();
        Intrinsics.i(strObtainUniversalUniqueIdentifier, "obtainUniversalUniqueIdentifier()");
        return strObtainUniversalUniqueIdentifier;
    }

    @NotNull
    public static final String navObtainUniversalTelemetryNavigationSessionId() {
        String strObtainUniversalUniqueIdentifier = TelemetrySystemUtils.obtainUniversalUniqueIdentifier();
        Intrinsics.i(strObtainUniversalUniqueIdentifier, "obtainUniversalUniqueIdentifier()");
        return strObtainUniversalUniqueIdentifier;
    }

    @NotNull
    public static final String navObtainUniversalTelemetryTripId() {
        String strObtainUniversalUniqueIdentifier = TelemetrySystemUtils.obtainUniversalUniqueIdentifier();
        Intrinsics.i(strObtainUniversalUniqueIdentifier, "obtainUniversalUniqueIdentifier()");
        return strObtainUniversalUniqueIdentifier;
    }

    public static final int obtainAbsoluteDistance(@Nullable Location location, @NotNull Point finalPoint) {
        Intrinsics.j(finalPoint, "finalPoint");
        return obtainAbsoluteDistance(location == null ? null : Point.fromLngLat(location.getLongitude(), location.getLatitude()), finalPoint);
    }

    @NotNull
    public static final String obtainAudioType(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return AudioTypeChain.setup$default(new AudioTypeChain(), null, null, null, null, 15, null).obtainAudioType(context);
    }

    @NotNull
    public static final String obtainGeometry(@Nullable DirectionsRoute directionsRoute) {
        String strEncode = null;
        String strGeometry = directionsRoute == null ? null : directionsRoute.geometry();
        if (directionsRoute != null && strGeometry != null) {
            if (TextUtils.isEmpty(strGeometry)) {
                strEncode = "";
            } else {
                strEncode = PolylineUtils.encode(DecodeUtils.completeGeometryToPoints(directionsRoute), 5);
                Intrinsics.i(strEncode, "encode(positions, Constants.PRECISION_5)");
            }
        }
        return strEncode == null ? "" : strEncode;
    }

    @NotNull
    public static final Point obtainRouteDestination(@Nullable DirectionsRoute directionsRoute) {
        List<RouteLeg> listLegs;
        RouteLeg routeLeg;
        List<LegStep> listSteps;
        LegStep legStep;
        StepManeuver stepManeuverManeuver;
        Point pointLocation = null;
        if (directionsRoute != null && (listLegs = directionsRoute.legs()) != null && (routeLeg = (RouteLeg) CollectionsKt___CollectionsKt.t0(listLegs)) != null && (listSteps = routeLeg.steps()) != null && (legStep = (LegStep) CollectionsKt___CollectionsKt.t0(listSteps)) != null && (stepManeuverManeuver = legStep.maneuver()) != null) {
            pointLocation = stepManeuverManeuver.location();
        }
        if (pointLocation != null) {
            return pointLocation;
        }
        Point pointFromLngLat = Point.fromLngLat(0.0d, 0.0d);
        Intrinsics.i(pointFromLngLat, "fromLngLat(0.0, 0.0)");
        return pointFromLngLat;
    }

    public static final int obtainScreenBrightness(@NotNull Context context) {
        Intrinsics.j(context, "context");
        try {
            return calculateScreenBrightnessPercentage(Settings.System.getInt(context.getContentResolver(), "screen_brightness"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public static final int obtainStepCount(@Nullable DirectionsRoute directionsRoute) {
        Integer numValueOf = null;
        List<RouteLeg> listLegs = directionsRoute == null ? null : directionsRoute.legs();
        if (directionsRoute != null && listLegs != null) {
            Iterator<RouteLeg> it = listLegs.iterator();
            int size = 0;
            while (it.hasNext()) {
                List<LegStep> listSteps = it.next().steps();
                size += listSteps == null ? 0 : listSteps.size();
            }
            numValueOf = Integer.valueOf(size);
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    public static final int obtainVolumeLevel(@NotNull Context context) {
        Intrinsics.j(context, "context");
        Object systemService = context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
        }
        AudioManager audioManager = (AudioManager) systemService;
        return (int) Math.floor((((double) audioManager.getStreamVolume(3)) * 100.0d) / ((double) audioManager.getStreamMaxVolume(3)));
    }

    public static final int obtainAbsoluteDistance(@Nullable Point point, @NotNull Point finalPoint) {
        Intrinsics.j(finalPoint, "finalPoint");
        if (point == null) {
            return 0;
        }
        return (int) TurfMeasurement.distance(point, finalPoint, TurfConstants.UNIT_METERS);
    }
}
