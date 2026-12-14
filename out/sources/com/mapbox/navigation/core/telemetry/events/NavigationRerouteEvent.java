package com.mapbox.navigation.core.telemetry.events;

import android.annotation.SuppressLint;
import com.mapbox.bindgen.Value;
import com.mapbox.navigation.base.metrics.NavigationMetrics;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.\u0018\u00010-H\u0014J\r\u0010/\u001a\u00020\bH\u0010¢\u0006\u0002\b0R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\"R\u001a\u0010&\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\u0011\u0010)\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationRerouteEvent;", "Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "navigationStepData", "Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;", "(Lcom/mapbox/navigation/core/telemetry/events/PhoneState;Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;)V", "feedbackId", "", "getFeedbackId", "()Ljava/lang/String;", "locationsAfter", "", "Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "getLocationsAfter", "()[Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "setLocationsAfter", "([Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;)V", "[Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "locationsBefore", "getLocationsBefore", "setLocationsBefore", "newDistanceRemaining", "", "getNewDistanceRemaining", "()I", "setNewDistanceRemaining", "(I)V", "newDurationRemaining", "getNewDurationRemaining", "setNewDurationRemaining", "newGeometry", "getNewGeometry", "setNewGeometry", "(Ljava/lang/String;)V", "screenshot", "getScreenshot", "setScreenshot", "secondsSinceLastReroute", "getSecondsSinceLastReroute", "setSecondsSinceLastReroute", "step", "getStep", "()Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;", "customFields", "", "Lcom/mapbox/bindgen/Value;", "getEventName", "getEventName$libnavigation_core_release", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final class NavigationRerouteEvent extends NavigationEvent {

    @NotNull
    private final String feedbackId;

    @Nullable
    private TelemetryLocation[] locationsAfter;

    @Nullable
    private TelemetryLocation[] locationsBefore;
    private int newDistanceRemaining;
    private int newDurationRemaining;

    @Nullable
    private String newGeometry;

    @Nullable
    private String screenshot;
    private int secondsSinceLastReroute;

    @NotNull
    private final NavigationStepData step;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRerouteEvent(@NotNull PhoneState phoneState, @NotNull NavigationStepData navigationStepData) {
        super(phoneState);
        Intrinsics.j(phoneState, "phoneState");
        Intrinsics.j(navigationStepData, "navigationStepData");
        this.feedbackId = phoneState.getFeedbackId();
        this.step = navigationStepData;
        this.locationsBefore = new TelemetryLocation[0];
        this.locationsAfter = new TelemetryLocation[0];
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @Nullable
    protected Map<String, Value> customFields() {
        HashMap map = new HashMap();
        map.put("newDistanceRemaining", CoreTelemetryEventUtilsKt.toValue(getNewDistanceRemaining()));
        map.put("newDurationRemaining", CoreTelemetryEventUtilsKt.toValue(getNewDurationRemaining()));
        map.put("feedbackId", CoreTelemetryEventUtilsKt.toValue(getFeedbackId()));
        String newGeometry = getNewGeometry();
        if (newGeometry != null) {
            map.put("newGeometry", CoreTelemetryEventUtilsKt.toValue(newGeometry));
        }
        map.put("step", CoreTelemetryEventUtilsKt.toValue(getStep()));
        map.put("secondsSinceLastReroute", CoreTelemetryEventUtilsKt.toValue(getSecondsSinceLastReroute()));
        TelemetryLocation[] locationsBefore = getLocationsBefore();
        if (locationsBefore != null) {
            map.put("locationsBefore", CoreTelemetryEventUtilsKt.toValue(locationsBefore, new Function1<TelemetryLocation, Value>() { // from class: com.mapbox.navigation.core.telemetry.events.NavigationRerouteEvent$customFields$1$2$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Value invoke(@NotNull TelemetryLocation toValue) {
                    Intrinsics.j(toValue, "$this$toValue");
                    return CoreTelemetryEventUtilsKt.toValue(toValue);
                }
            }));
        }
        TelemetryLocation[] locationsAfter = getLocationsAfter();
        if (locationsAfter != null) {
            map.put("locationsAfter", CoreTelemetryEventUtilsKt.toValue(locationsAfter, new Function1<TelemetryLocation, Value>() { // from class: com.mapbox.navigation.core.telemetry.events.NavigationRerouteEvent$customFields$1$3$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Value invoke(@NotNull TelemetryLocation toValue) {
                    Intrinsics.j(toValue, "$this$toValue");
                    return CoreTelemetryEventUtilsKt.toValue(toValue);
                }
            }));
        }
        String screenshot = getScreenshot();
        if (screenshot != null) {
            map.put("screenshot", CoreTelemetryEventUtilsKt.toValue(screenshot));
        }
        return map;
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @NotNull
    public String getEventName$libnavigation_core_release() {
        return NavigationMetrics.REROUTE;
    }

    @NotNull
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @Nullable
    public final TelemetryLocation[] getLocationsAfter() {
        return this.locationsAfter;
    }

    @Nullable
    public final TelemetryLocation[] getLocationsBefore() {
        return this.locationsBefore;
    }

    public final int getNewDistanceRemaining() {
        return this.newDistanceRemaining;
    }

    public final int getNewDurationRemaining() {
        return this.newDurationRemaining;
    }

    @Nullable
    public final String getNewGeometry() {
        return this.newGeometry;
    }

    @Nullable
    public final String getScreenshot() {
        return this.screenshot;
    }

    public final int getSecondsSinceLastReroute() {
        return this.secondsSinceLastReroute;
    }

    @NotNull
    public final NavigationStepData getStep() {
        return this.step;
    }

    public final void setLocationsAfter(@Nullable TelemetryLocation[] telemetryLocationArr) {
        this.locationsAfter = telemetryLocationArr;
    }

    public final void setLocationsBefore(@Nullable TelemetryLocation[] telemetryLocationArr) {
        this.locationsBefore = telemetryLocationArr;
    }

    public final void setNewDistanceRemaining(int i7) {
        this.newDistanceRemaining = i7;
    }

    public final void setNewDurationRemaining(int i7) {
        this.newDurationRemaining = i7;
    }

    public final void setNewGeometry(@Nullable String str) {
        this.newGeometry = str;
    }

    public final void setScreenshot(@Nullable String str) {
        this.screenshot = str;
    }

    public final void setSecondsSinceLastReroute(int i7) {
        this.secondsSinceLastReroute = i7;
    }
}
