package com.mapbox.navigation.core.telemetry.events;

import android.location.Location;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.internal.telemetry.TelemetryExKt;
import com.mapbox.navigation.core.telemetry.LocationsCollector;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\u0006\u0010#\u001a\u00020$R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u0012\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadataWrapper;", "", "sessionIdentifier", "", "driverModeIdentifier", "driverMode", "driverModeStartTime", "rerouteCount", "", "lastLocation", "Lcom/mapbox/geojson/Point;", "locationEngineNameExternal", "percentTimeInPortrait", "percentTimeInForeground", "eventVersion", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "metricsDirectionsRoute", "Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;", "metricsRouteProgress", "Lcom/mapbox/navigation/core/telemetry/events/MetricsRouteProgress;", "appMetadata", "Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "locationsCollector", "Lcom/mapbox/navigation/core/telemetry/LocationsCollector;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/mapbox/geojson/Point;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ILcom/mapbox/navigation/core/telemetry/events/PhoneState;Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;Lcom/mapbox/navigation/core/telemetry/events/MetricsRouteProgress;Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;Lcom/mapbox/navigation/core/telemetry/LocationsCollector;)V", "bufferFlushed", "", "locationsAfter", "", "Landroid/location/Location;", "locationsBefore", "locationsBufferListener", "Lcom/mapbox/navigation/core/telemetry/LocationsCollector$LocationsCollectorListener;", "Ljava/lang/Integer;", "get", "Lcom/mapbox/navigation/core/telemetry/events/FeedbackMetadata;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class FeedbackMetadataWrapper {

    @Nullable
    private final AppMetadata appMetadata;
    private boolean bufferFlushed;

    @NotNull
    private final String driverMode;

    @NotNull
    private final String driverModeIdentifier;

    @NotNull
    private final String driverModeStartTime;
    private final int eventVersion;

    @Nullable
    private final Point lastLocation;

    @NotNull
    private final String locationEngineNameExternal;

    @NotNull
    private final List<Location> locationsAfter;

    @NotNull
    private final List<Location> locationsBefore;

    @NotNull
    private final LocationsCollector.LocationsCollectorListener locationsBufferListener;

    @NotNull
    private final LocationsCollector locationsCollector;

    @NotNull
    private final MetricsDirectionsRoute metricsDirectionsRoute;

    @NotNull
    private final MetricsRouteProgress metricsRouteProgress;

    @Nullable
    private final Integer percentTimeInForeground;

    @Nullable
    private final Integer percentTimeInPortrait;

    @NotNull
    private final PhoneState phoneState;
    private final int rerouteCount;

    @NotNull
    private final String sessionIdentifier;

    public FeedbackMetadataWrapper(@NotNull String sessionIdentifier, @NotNull String driverModeIdentifier, @NotNull String driverMode, @NotNull String driverModeStartTime, int i7, @Nullable Point point, @NotNull String locationEngineNameExternal, @Nullable Integer num, @Nullable Integer num2, int i8, @NotNull PhoneState phoneState, @NotNull MetricsDirectionsRoute metricsDirectionsRoute, @NotNull MetricsRouteProgress metricsRouteProgress, @Nullable AppMetadata appMetadata, @NotNull LocationsCollector locationsCollector) {
        Intrinsics.j(sessionIdentifier, "sessionIdentifier");
        Intrinsics.j(driverModeIdentifier, "driverModeIdentifier");
        Intrinsics.j(driverMode, "driverMode");
        Intrinsics.j(driverModeStartTime, "driverModeStartTime");
        Intrinsics.j(locationEngineNameExternal, "locationEngineNameExternal");
        Intrinsics.j(phoneState, "phoneState");
        Intrinsics.j(metricsDirectionsRoute, "metricsDirectionsRoute");
        Intrinsics.j(metricsRouteProgress, "metricsRouteProgress");
        Intrinsics.j(locationsCollector, "locationsCollector");
        this.sessionIdentifier = sessionIdentifier;
        this.driverModeIdentifier = driverModeIdentifier;
        this.driverMode = driverMode;
        this.driverModeStartTime = driverModeStartTime;
        this.rerouteCount = i7;
        this.lastLocation = point;
        this.locationEngineNameExternal = locationEngineNameExternal;
        this.percentTimeInPortrait = num;
        this.percentTimeInForeground = num2;
        this.eventVersion = i8;
        this.phoneState = phoneState;
        this.metricsDirectionsRoute = metricsDirectionsRoute;
        this.metricsRouteProgress = metricsRouteProgress;
        this.appMetadata = appMetadata;
        this.locationsCollector = locationsCollector;
        this.locationsBefore = new ArrayList();
        this.locationsAfter = new ArrayList();
        LocationsCollector.LocationsCollectorListener locationsCollectorListener = new LocationsCollector.LocationsCollectorListener() { // from class: com.mapbox.navigation.core.telemetry.events.a
            @Override // com.mapbox.navigation.core.telemetry.LocationsCollector.LocationsCollectorListener
            public final void onBufferFull(List list, List list2) {
                FeedbackMetadataWrapper.m2044locationsBufferListener$lambda0(this.f45240a, list, list2);
            }
        };
        this.locationsBufferListener = locationsCollectorListener;
        locationsCollector.collectLocations(locationsCollectorListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: locationsBufferListener$lambda-0, reason: not valid java name */
    public static final void m2044locationsBufferListener$lambda0(FeedbackMetadataWrapper this$0, List preEventLocations, List postEventLocations) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(preEventLocations, "preEventLocations");
        Intrinsics.j(postEventLocations, "postEventLocations");
        this$0.locationsBefore.addAll(preEventLocations);
        this$0.locationsAfter.addAll(postEventLocations);
        this$0.bufferFlushed = true;
    }

    @NotNull
    public final FeedbackMetadata get() {
        if (!this.bufferFlushed) {
            this.locationsCollector.flushBufferFor(this.locationsBufferListener);
        }
        return new FeedbackMetadata(this.sessionIdentifier, this.driverModeIdentifier, this.driverMode, this.driverModeStartTime, this.rerouteCount, TelemetryExKt.toTelemetryLocations(this.locationsBefore), TelemetryExKt.toTelemetryLocations(this.locationsAfter), this.lastLocation, this.locationEngineNameExternal, this.percentTimeInPortrait, this.percentTimeInForeground, this.eventVersion, this.phoneState, this.metricsDirectionsRoute, this.metricsRouteProgress, this.appMetadata);
    }
}
