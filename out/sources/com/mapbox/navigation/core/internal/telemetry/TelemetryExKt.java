package com.mapbox.navigation.core.internal.telemetry;

import android.location.Location;
import android.os.Build;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import com.mapbox.navigation.core.telemetry.events.FeedbackMetadata;
import com.mapbox.navigation.core.telemetry.events.TelemetryLocation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001aY\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0010\u001a&\u0010\u0011\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0007\u001a\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0000\u001a\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\r*\b\u0012\u0004\u0012\u00020\u00170\u0019H\u0000¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"registerUserFeedbackCallback", "", "userFeedbackCallback", "Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;", "unregisterUserFeedbackCallback", "postUserFeedback", "Lcom/mapbox/navigation/core/MapboxNavigation;", "feedbackType", "", "description", "feedbackSource", "screenshot", "feedbackSubType", "", "feedbackMetadata", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;", "(Lcom/mapbox/navigation/core/MapboxNavigation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;Lcom/mapbox/navigation/core/internal/telemetry/UserFeedbackCallback;)V", "sendCustomEvent", "payload", "customEventType", "customEventVersion", "toTelemetryLocation", "Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "Landroid/location/Location;", "toTelemetryLocations", "", "(Ljava/util/List;)[Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class TelemetryExKt {
    @JvmOverloads
    @ExperimentalPreviewMapboxNavigationAPI
    public static final void postUserFeedback(@NotNull MapboxNavigation mapboxNavigation, @NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @NotNull UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(mapboxNavigation, "<this>");
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        Intrinsics.j(userFeedbackCallback, "userFeedbackCallback");
        postUserFeedback$default(mapboxNavigation, feedbackType, description, feedbackSource, screenshot, null, null, userFeedbackCallback, 48, null);
    }

    public static /* synthetic */ void postUserFeedback$default(MapboxNavigation mapboxNavigation, String str, String str2, String str3, String str4, String[] strArr, FeedbackMetadata feedbackMetadata, UserFeedbackCallback userFeedbackCallback, int i7, Object obj) {
        postUserFeedback(mapboxNavigation, str, str2, str3, str4, (i7 & 16) != 0 ? new String[0] : strArr, (i7 & 32) != 0 ? null : feedbackMetadata, userFeedbackCallback);
    }

    public static final void registerUserFeedbackCallback(@NotNull UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(userFeedbackCallback, "userFeedbackCallback");
        MapboxNavigationTelemetry.INSTANCE.registerUserFeedbackCallback(userFeedbackCallback);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static final void sendCustomEvent(@NotNull MapboxNavigation mapboxNavigation, @NotNull String payload, @CustomEvent.Type @NotNull String customEventType, @NotNull String customEventVersion) {
        Intrinsics.j(mapboxNavigation, "<this>");
        Intrinsics.j(payload, "payload");
        Intrinsics.j(customEventType, "customEventType");
        Intrinsics.j(customEventVersion, "customEventVersion");
        mapboxNavigation.postCustomEvent$libnavigation_core_release(payload, customEventType, customEventVersion);
    }

    @NotNull
    public static final TelemetryLocation toTelemetryLocation(@NotNull Location location) {
        Intrinsics.j(location, "<this>");
        return new TelemetryLocation(location.getLatitude(), location.getLongitude(), location.getSpeed(), location.getBearing(), location.getAltitude(), String.valueOf(location.getTime()), location.getAccuracy(), Build.VERSION.SDK_INT >= 26 ? location.getVerticalAccuracyMeters() : 0.0f);
    }

    @NotNull
    public static final TelemetryLocation[] toTelemetryLocations(@NotNull List<? extends Location> list) {
        Intrinsics.j(list, "<this>");
        int size = list.size();
        TelemetryLocation[] telemetryLocationArr = new TelemetryLocation[size];
        for (int i7 = 0; i7 < size; i7++) {
            telemetryLocationArr[i7] = toTelemetryLocation(list.get(i7));
        }
        return telemetryLocationArr;
    }

    public static final void unregisterUserFeedbackCallback(@NotNull UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(userFeedbackCallback, "userFeedbackCallback");
        MapboxNavigationTelemetry.INSTANCE.unregisterUserFeedbackCallback(userFeedbackCallback);
    }

    @JvmOverloads
    @ExperimentalPreviewMapboxNavigationAPI
    public static final void postUserFeedback(@NotNull MapboxNavigation mapboxNavigation, @NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @Nullable String[] strArr, @NotNull UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(mapboxNavigation, "<this>");
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        Intrinsics.j(userFeedbackCallback, "userFeedbackCallback");
        postUserFeedback$default(mapboxNavigation, feedbackType, description, feedbackSource, screenshot, strArr, null, userFeedbackCallback, 32, null);
    }

    @JvmOverloads
    @ExperimentalPreviewMapboxNavigationAPI
    public static final void postUserFeedback(@NotNull MapboxNavigation mapboxNavigation, @NotNull String feedbackType, @NotNull String description, @FeedbackEvent.Source @NotNull String feedbackSource, @NotNull String screenshot, @Nullable String[] strArr, @Nullable FeedbackMetadata feedbackMetadata, @NotNull UserFeedbackCallback userFeedbackCallback) {
        Intrinsics.j(mapboxNavigation, "<this>");
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(description, "description");
        Intrinsics.j(feedbackSource, "feedbackSource");
        Intrinsics.j(screenshot, "screenshot");
        Intrinsics.j(userFeedbackCallback, "userFeedbackCallback");
        mapboxNavigation.postUserFeedback$libnavigation_core_release(feedbackType, description, feedbackSource, screenshot, strArr, feedbackMetadata, userFeedbackCallback);
    }
}
