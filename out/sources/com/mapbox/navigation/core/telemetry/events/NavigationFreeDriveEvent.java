package com.mapbox.navigation.core.telemetry.events;

import android.annotation.SuppressLint;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.bindgen.Value;
import com.mapbox.common.TelemetrySystemUtils;
import com.mapbox.navigation.base.internal.metric.MetricEventInternal;
import com.mapbox.navigation.base.metrics.NavigationMetrics;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020MH\u0016J\b\u0010N\u001a\u00020OH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000eR\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010\"R\u0014\u00100\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u000eR\u001c\u00102\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u000e\"\u0004\b4\u0010\"R\u001a\u00105\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0014\"\u0004\b7\u0010&R\u001a\u00108\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0014\"\u0004\b:\u0010&R\u0011\u0010;\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0014R\u001c\u0010=\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u000e\"\u0004\b?\u0010\"R\u001a\u0010@\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0018\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u000e\"\u0004\bF\u0010\"R\u0014\u0010G\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u000eR\u0011\u0010I\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0014¨\u0006P"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationFreeDriveEvent;", "Lcom/mapbox/navigation/base/internal/metric/MetricEventInternal;", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "(Lcom/mapbox/navigation/core/telemetry/events/PhoneState;)V", "appMetadata", "Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "getAppMetadata", "()Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "setAppMetadata", "(Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;)V", "applicationState", "", "getApplicationState", "()Ljava/lang/String;", "audioType", "getAudioType", "batteryLevel", "", "getBatteryLevel", "()I", "batteryPluggedIn", "", "getBatteryPluggedIn", "()Z", "connectivity", "getConnectivity", "created", "getCreated", NotificationCompat.CATEGORY_EVENT, "getEvent", "eventType", "getEventType", "setEventType", "(Ljava/lang/String;)V", "eventVersion", "getEventVersion", "setEventVersion", "(I)V", EasyDriveProp.LOC, "Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "getLocation", "()Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "setLocation", "(Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;)V", "locationEngine", "getLocationEngine", "setLocationEngine", "metricName", "getMetricName", "navigatorSessionIdentifier", "getNavigatorSessionIdentifier", "setNavigatorSessionIdentifier", "percentTimeInForeground", "getPercentTimeInForeground", "setPercentTimeInForeground", "percentTimeInPortrait", "getPercentTimeInPortrait", "setPercentTimeInPortrait", "screenBrightness", "getScreenBrightness", "sessionIdentifier", "getSessionIdentifier", "setSessionIdentifier", "simulation", "getSimulation", "setSimulation", "(Z)V", "startTimestamp", "getStartTimestamp", "setStartTimestamp", WiseOpenHianalyticsData.UNION_VERSION, "getVersion", "volumeLevel", "getVolumeLevel", "toJson", "gson", "Lcom/google/gson/Gson;", "toValue", "Lcom/mapbox/bindgen/Value;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final class NavigationFreeDriveEvent implements MetricEventInternal {

    @Nullable
    private AppMetadata appMetadata;

    @NotNull
    private final String applicationState;

    @NotNull
    private final String audioType;
    private final int batteryLevel;
    private final boolean batteryPluggedIn;

    @NotNull
    private final String connectivity;

    @NotNull
    private final String created;

    @NotNull
    private final String event;

    @Nullable
    private String eventType;
    private int eventVersion;

    @Nullable
    private TelemetryLocation location;

    @Nullable
    private String locationEngine;

    @Nullable
    private String navigatorSessionIdentifier;
    private int percentTimeInForeground;
    private int percentTimeInPortrait;
    private final int screenBrightness;

    @Nullable
    private String sessionIdentifier;
    private boolean simulation;

    @Nullable
    private String startTimestamp;

    @NotNull
    private final String version;
    private final int volumeLevel;

    public NavigationFreeDriveEvent(@NotNull PhoneState phoneState) {
        Intrinsics.j(phoneState, "phoneState");
        this.version = "2.2";
        String strObtainCurrentDate = TelemetrySystemUtils.obtainCurrentDate();
        Intrinsics.i(strObtainCurrentDate, "obtainCurrentDate()");
        this.created = strObtainCurrentDate;
        this.volumeLevel = phoneState.getVolumeLevel();
        this.batteryLevel = phoneState.getBatteryLevel();
        this.screenBrightness = phoneState.getScreenBrightness();
        this.batteryPluggedIn = phoneState.isBatteryPluggedIn();
        this.connectivity = phoneState.getConnectivity();
        this.audioType = phoneState.getAudioType();
        this.applicationState = phoneState.getApplicationState();
        this.event = NavigationMetrics.FREE_DRIVE;
    }

    @Nullable
    public final AppMetadata getAppMetadata() {
        return this.appMetadata;
    }

    @NotNull
    public final String getApplicationState() {
        return this.applicationState;
    }

    @NotNull
    public final String getAudioType() {
        return this.audioType;
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    public final boolean getBatteryPluggedIn() {
        return this.batteryPluggedIn;
    }

    @NotNull
    public final String getConnectivity() {
        return this.connectivity;
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }

    @Nullable
    public final String getEventType() {
        return this.eventType;
    }

    public final int getEventVersion() {
        return this.eventVersion;
    }

    @Nullable
    public final TelemetryLocation getLocation() {
        return this.location;
    }

    @Nullable
    public final String getLocationEngine() {
        return this.locationEngine;
    }

    @Override // com.mapbox.navigation.base.metrics.MetricEvent
    @NotNull
    public String getMetricName() {
        return NavigationMetrics.FREE_DRIVE;
    }

    @Nullable
    public final String getNavigatorSessionIdentifier() {
        return this.navigatorSessionIdentifier;
    }

    public final int getPercentTimeInForeground() {
        return this.percentTimeInForeground;
    }

    public final int getPercentTimeInPortrait() {
        return this.percentTimeInPortrait;
    }

    public final int getScreenBrightness() {
        return this.screenBrightness;
    }

    @Nullable
    public final String getSessionIdentifier() {
        return this.sessionIdentifier;
    }

    public final boolean getSimulation() {
        return this.simulation;
    }

    @Nullable
    public final String getStartTimestamp() {
        return this.startTimestamp;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public final int getVolumeLevel() {
        return this.volumeLevel;
    }

    public final void setAppMetadata(@Nullable AppMetadata appMetadata) {
        this.appMetadata = appMetadata;
    }

    public final void setEventType(@Nullable String str) {
        this.eventType = str;
    }

    public final void setEventVersion(int i7) {
        this.eventVersion = i7;
    }

    public final void setLocation(@Nullable TelemetryLocation telemetryLocation) {
        this.location = telemetryLocation;
    }

    public final void setLocationEngine(@Nullable String str) {
        this.locationEngine = str;
    }

    public final void setNavigatorSessionIdentifier(@Nullable String str) {
        this.navigatorSessionIdentifier = str;
    }

    public final void setPercentTimeInForeground(int i7) {
        this.percentTimeInForeground = i7;
    }

    public final void setPercentTimeInPortrait(int i7) {
        this.percentTimeInPortrait = i7;
    }

    public final void setSessionIdentifier(@Nullable String str) {
        this.sessionIdentifier = str;
    }

    public final void setSimulation(boolean z6) {
        this.simulation = z6;
    }

    public final void setStartTimestamp(@Nullable String str) {
        this.startTimestamp = str;
    }

    @Override // com.mapbox.navigation.base.metrics.MetricEvent
    @NotNull
    public String toJson(@NotNull Gson gson) {
        Intrinsics.j(gson, "gson");
        String json = gson.toJson(this);
        Intrinsics.i(json, "gson.toJson(this)");
        return json;
    }

    @Override // com.mapbox.navigation.base.internal.metric.MetricEventInternal
    @NotNull
    public Value toValue() {
        HashMap map = new HashMap();
        map.put(WiseOpenHianalyticsData.UNION_VERSION, CoreTelemetryEventUtilsKt.toValue(this.version));
        map.put("created", CoreTelemetryEventUtilsKt.toValue(this.created));
        map.put("volumeLevel", CoreTelemetryEventUtilsKt.toValue(this.volumeLevel));
        map.put("batteryLevel", CoreTelemetryEventUtilsKt.toValue(this.batteryLevel));
        map.put("screenBrightness", CoreTelemetryEventUtilsKt.toValue(this.screenBrightness));
        map.put("batteryPluggedIn", CoreTelemetryEventUtilsKt.toValue(this.batteryPluggedIn));
        map.put("connectivity", CoreTelemetryEventUtilsKt.toValue(this.connectivity));
        map.put("audioType", CoreTelemetryEventUtilsKt.toValue(this.audioType));
        map.put("applicationState", CoreTelemetryEventUtilsKt.toValue(this.applicationState));
        map.put(NotificationCompat.CATEGORY_EVENT, CoreTelemetryEventUtilsKt.toValue(this.event));
        map.put("eventVersion", CoreTelemetryEventUtilsKt.toValue(this.eventVersion));
        String str = this.locationEngine;
        if (str != null) {
            map.put("locationEngine", CoreTelemetryEventUtilsKt.toValue(str));
        }
        map.put("percentTimeInPortrait", CoreTelemetryEventUtilsKt.toValue(this.percentTimeInPortrait));
        map.put("percentTimeInForeground", CoreTelemetryEventUtilsKt.toValue(this.percentTimeInForeground));
        map.put("simulation", CoreTelemetryEventUtilsKt.toValue(this.simulation));
        String str2 = this.navigatorSessionIdentifier;
        if (str2 != null) {
            map.put("navigatorSessionIdentifier", CoreTelemetryEventUtilsKt.toValue(str2));
        }
        String str3 = this.startTimestamp;
        if (str3 != null) {
            map.put("startTimestamp", CoreTelemetryEventUtilsKt.toValue(str3));
        }
        String str4 = this.sessionIdentifier;
        if (str4 != null) {
            map.put("sessionIdentifier", CoreTelemetryEventUtilsKt.toValue(str4));
        }
        TelemetryLocation telemetryLocation = this.location;
        if (telemetryLocation != null) {
            map.put(EasyDriveProp.LOC, CoreTelemetryEventUtilsKt.toValue(telemetryLocation));
        }
        String str5 = this.eventType;
        if (str5 != null) {
            map.put("eventType", CoreTelemetryEventUtilsKt.toValue(str5));
        }
        AppMetadata appMetadata = this.appMetadata;
        if (appMetadata != null) {
            map.put("appMetadata", CoreTelemetryEventUtilsKt.toValue(appMetadata));
        }
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) map);
        Intrinsics.i(valueValueOf, "valueOf(fields)");
        return valueValueOf;
    }
}
