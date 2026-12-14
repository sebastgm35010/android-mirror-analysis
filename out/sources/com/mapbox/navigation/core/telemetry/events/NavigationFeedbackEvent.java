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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002000/H\u0014J\r\u00101\u001a\u00020\bH\u0010¢\u0006\u0002\b2R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR$\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR$\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001c\u0010#\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\fR\u001c\u0010&\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\n\"\u0004\b(\u0010\fR\u0011\u0010)\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\n¨\u00063"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationFeedbackEvent;", "Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "navigationStepData", "Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;", "(Lcom/mapbox/navigation/core/telemetry/events/PhoneState;Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;)V", "description", "", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "feedbackId", "getFeedbackId", "feedbackSubType", "", "getFeedbackSubType", "()[Ljava/lang/String;", "setFeedbackSubType", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "feedbackType", "getFeedbackType", "setFeedbackType", "locationsAfter", "Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "getLocationsAfter", "()[Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "setLocationsAfter", "([Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;)V", "[Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "locationsBefore", "getLocationsBefore", "setLocationsBefore", "screenshot", "getScreenshot", "setScreenshot", "source", "getSource", "setSource", "step", "getStep", "()Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;", "userId", "getUserId", "customFields", "", "Lcom/mapbox/bindgen/Value;", "getEventName", "getEventName$libnavigation_core_release", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final class NavigationFeedbackEvent extends NavigationEvent {

    @Nullable
    private String description;

    @NotNull
    private final String feedbackId;

    @Nullable
    private String[] feedbackSubType;

    @Nullable
    private String feedbackType;

    @Nullable
    private TelemetryLocation[] locationsAfter;

    @Nullable
    private TelemetryLocation[] locationsBefore;

    @Nullable
    private String screenshot;

    @Nullable
    private String source;

    @NotNull
    private final NavigationStepData step;

    @NotNull
    private final String userId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationFeedbackEvent(@NotNull PhoneState phoneState, @NotNull NavigationStepData navigationStepData) {
        super(phoneState);
        Intrinsics.j(phoneState, "phoneState");
        Intrinsics.j(navigationStepData, "navigationStepData");
        this.userId = phoneState.getUserId();
        this.feedbackId = phoneState.getFeedbackId();
        this.step = navigationStepData;
        this.locationsBefore = new TelemetryLocation[0];
        this.locationsAfter = new TelemetryLocation[0];
        this.feedbackSubType = new String[0];
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @NotNull
    protected Map<String, Value> customFields() {
        HashMap map = new HashMap();
        map.put("userId", CoreTelemetryEventUtilsKt.toValue(getUserId()));
        map.put("feedbackId", CoreTelemetryEventUtilsKt.toValue(getFeedbackId()));
        map.put("step", CoreTelemetryEventUtilsKt.toValue(getStep()));
        String feedbackType = getFeedbackType();
        if (feedbackType != null) {
            map.put("feedbackType", CoreTelemetryEventUtilsKt.toValue(feedbackType));
        }
        String source = getSource();
        if (source != null) {
            map.put("source", CoreTelemetryEventUtilsKt.toValue(source));
        }
        String description = getDescription();
        if (description != null) {
            map.put("description", CoreTelemetryEventUtilsKt.toValue(description));
        }
        TelemetryLocation[] locationsBefore = getLocationsBefore();
        if (locationsBefore != null) {
            map.put("locationsBefore", CoreTelemetryEventUtilsKt.toValue(locationsBefore, new Function1<TelemetryLocation, Value>() { // from class: com.mapbox.navigation.core.telemetry.events.NavigationFeedbackEvent$customFields$1$4$1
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
            map.put("locationsAfter", CoreTelemetryEventUtilsKt.toValue(locationsAfter, new Function1<TelemetryLocation, Value>() { // from class: com.mapbox.navigation.core.telemetry.events.NavigationFeedbackEvent$customFields$1$5$1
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
        String[] feedbackSubType = getFeedbackSubType();
        if (feedbackSubType != null) {
            map.put("feedbackSubType", CoreTelemetryEventUtilsKt.toValue(feedbackSubType, new Function1<String, Value>() { // from class: com.mapbox.navigation.core.telemetry.events.NavigationFeedbackEvent$customFields$1$7$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Value invoke(@NotNull String toValue) {
                    Intrinsics.j(toValue, "$this$toValue");
                    return CoreTelemetryEventUtilsKt.toValue(toValue);
                }
            }));
        }
        return map;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Override // com.mapbox.navigation.core.telemetry.events.NavigationEvent
    @NotNull
    public String getEventName$libnavigation_core_release() {
        return NavigationMetrics.FEEDBACK;
    }

    @NotNull
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @Nullable
    public final String[] getFeedbackSubType() {
        return this.feedbackSubType;
    }

    @Nullable
    public final String getFeedbackType() {
        return this.feedbackType;
    }

    @Nullable
    public final TelemetryLocation[] getLocationsAfter() {
        return this.locationsAfter;
    }

    @Nullable
    public final TelemetryLocation[] getLocationsBefore() {
        return this.locationsBefore;
    }

    @Nullable
    public final String getScreenshot() {
        return this.screenshot;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final NavigationStepData getStep() {
        return this.step;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setFeedbackSubType(@Nullable String[] strArr) {
        this.feedbackSubType = strArr;
    }

    public final void setFeedbackType(@Nullable String str) {
        this.feedbackType = str;
    }

    public final void setLocationsAfter(@Nullable TelemetryLocation[] telemetryLocationArr) {
        this.locationsAfter = telemetryLocationArr;
    }

    public final void setLocationsBefore(@Nullable TelemetryLocation[] telemetryLocationArr) {
        this.locationsBefore = telemetryLocationArr;
    }

    public final void setScreenshot(@Nullable String str) {
        this.screenshot = str;
    }

    public final void setSource(@Nullable String str) {
        this.source = str;
    }
}
