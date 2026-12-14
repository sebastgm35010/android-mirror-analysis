package com.mapbox.navigation.core.telemetry.events;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.bindgen.Value;
import com.mapbox.common.TelemetrySystemUtils;
import com.mapbox.navigation.base.internal.metric.MetricEventInternal;
import com.mapbox.navigation.base.metrics.NavigationMetrics;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 H2\u00020\u0001:\u0001HB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020GH\u0017R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0006R\u001a\u0010\u001a\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\fR\u0014\u0010\u001d\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001c\u0010+\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\u0010R\u0014\u0010.\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0006R\u0011\u00100\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0006R\u001c\u00102\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\u0010R\u001c\u00105\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\u0010R\u001a\u00108\u001a\u000209X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u0010\u0010R\u0014\u0010A\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0006¨\u0006I"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationCustomEvent;", "Lcom/mapbox/navigation/base/internal/metric/MetricEventInternal;", "()V", "created", "", "getCreated", "()Ljava/lang/String;", "createdMonotime", "", "getCreatedMonotime", "()I", "setCreatedMonotime", "(I)V", "customEventVersion", "getCustomEventVersion", "setCustomEventVersion", "(Ljava/lang/String;)V", EasyDriveProp.DEVICE, "getDevice", "driverMode", "getDriverMode", "setDriverMode", "driverModeId", "getDriverModeId", "driverModeStartTimestamp", "getDriverModeStartTimestamp", "driverModeStartTimestampMonotime", "getDriverModeStartTimestampMonotime", "setDriverModeStartTimestampMonotime", NotificationCompat.CATEGORY_EVENT, "getEvent", "eventVersion", "getEventVersion", "setEventVersion", f.C, "", "getLat", "()D", "setLat", "(D)V", f.D, "getLng", "setLng", "locationEngine", "getLocationEngine", "setLocationEngine", "metricName", "getMetricName", "operatingSystem", "getOperatingSystem", "payload", "getPayload", "setPayload", "sdkIdentifier", "getSdkIdentifier", "setSdkIdentifier", "simulation", "", "getSimulation", "()Z", "setSimulation", "(Z)V", "type", "getType", "setType", WiseOpenHianalyticsData.UNION_VERSION, "getVersion", "toJson", "gson", "Lcom/google/gson/Gson;", "toValue", "Lcom/mapbox/bindgen/Value;", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final class NavigationCustomEvent implements MetricEventInternal {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String OPERATING_SYSTEM = Intrinsics.s("Android - ", Build.VERSION.RELEASE);

    @NotNull
    private final String created;
    private int createdMonotime;

    @Nullable
    private final String device;

    @NotNull
    private String driverMode;

    @NotNull
    private final String driverModeId;

    @NotNull
    private final String driverModeStartTimestamp;
    private int driverModeStartTimestampMonotime;
    private int eventVersion;
    private double lat;
    private double lng;

    @Nullable
    private String locationEngine;

    @NotNull
    private final String operatingSystem;

    @Nullable
    private String payload;

    @Nullable
    private String sdkIdentifier;
    private boolean simulation;

    @NotNull
    private String type = "";

    @NotNull
    private final String version = "2.4";

    @NotNull
    private String customEventVersion = "1.0.0";

    @NotNull
    private final String event = NavigationMetrics.CUSTOM_EVENT;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationCustomEvent$Companion;", "", "()V", "OPERATING_SYSTEM", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NavigationCustomEvent() {
        String strObtainCurrentDate = TelemetrySystemUtils.obtainCurrentDate();
        Intrinsics.i(strObtainCurrentDate, "obtainCurrentDate()");
        this.created = strObtainCurrentDate;
        this.operatingSystem = OPERATING_SYSTEM;
        this.device = Build.MODEL;
        this.driverMode = "";
        this.driverModeId = "00000000-0000-0000-0000-000000000000";
        this.driverModeStartTimestamp = "non_valid";
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    public final int getCreatedMonotime() {
        return this.createdMonotime;
    }

    @NotNull
    public final String getCustomEventVersion() {
        return this.customEventVersion;
    }

    @Nullable
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final String getDriverMode() {
        return this.driverMode;
    }

    @NotNull
    public final String getDriverModeId() {
        return this.driverModeId;
    }

    @NotNull
    public final String getDriverModeStartTimestamp() {
        return this.driverModeStartTimestamp;
    }

    public final int getDriverModeStartTimestampMonotime() {
        return this.driverModeStartTimestampMonotime;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }

    public final int getEventVersion() {
        return this.eventVersion;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLng() {
        return this.lng;
    }

    @Nullable
    public final String getLocationEngine() {
        return this.locationEngine;
    }

    @Override // com.mapbox.navigation.base.metrics.MetricEvent
    @NotNull
    public String getMetricName() {
        return NavigationMetrics.CUSTOM_EVENT;
    }

    @NotNull
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    @Nullable
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    public final String getSdkIdentifier() {
        return this.sdkIdentifier;
    }

    public final boolean getSimulation() {
        return this.simulation;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public final void setCreatedMonotime(int i7) {
        this.createdMonotime = i7;
    }

    public final void setCustomEventVersion(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.customEventVersion = str;
    }

    public final void setDriverMode(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.driverMode = str;
    }

    public final void setDriverModeStartTimestampMonotime(int i7) {
        this.driverModeStartTimestampMonotime = i7;
    }

    public final void setEventVersion(int i7) {
        this.eventVersion = i7;
    }

    public final void setLat(double d7) {
        this.lat = d7;
    }

    public final void setLng(double d7) {
        this.lng = d7;
    }

    public final void setLocationEngine(@Nullable String str) {
        this.locationEngine = str;
    }

    public final void setPayload(@Nullable String str) {
        this.payload = str;
    }

    public final void setSdkIdentifier(@Nullable String str) {
        this.sdkIdentifier = str;
    }

    public final void setSimulation(boolean z6) {
        this.simulation = z6;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.type = str;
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
    @CallSuper
    @NotNull
    public Value toValue() {
        HashMap map = new HashMap();
        map.put("type", CoreTelemetryEventUtilsKt.toValue(this.type));
        String str = this.payload;
        if (str != null) {
            map.put("payload", CoreTelemetryEventUtilsKt.toValue(str));
        }
        map.put(WiseOpenHianalyticsData.UNION_VERSION, CoreTelemetryEventUtilsKt.toValue(this.version));
        map.put("customEventVersion", CoreTelemetryEventUtilsKt.toValue(this.customEventVersion));
        map.put(NotificationCompat.CATEGORY_EVENT, CoreTelemetryEventUtilsKt.toValue(this.event));
        map.put("created", CoreTelemetryEventUtilsKt.toValue(this.created));
        map.put("createdMonotime", CoreTelemetryEventUtilsKt.toValue(this.createdMonotime));
        map.put("operatingSystem", CoreTelemetryEventUtilsKt.toValue(this.operatingSystem));
        String str2 = this.device;
        if (str2 != null) {
            map.put(EasyDriveProp.DEVICE, CoreTelemetryEventUtilsKt.toValue(str2));
        }
        map.put("driverMode", CoreTelemetryEventUtilsKt.toValue(this.driverMode));
        map.put("driverModeId", CoreTelemetryEventUtilsKt.toValue(this.driverModeId));
        map.put("driverModeStartTimestamp", CoreTelemetryEventUtilsKt.toValue(this.driverModeStartTimestamp));
        map.put("driverModeStartTimestampMonotime", CoreTelemetryEventUtilsKt.toValue(this.driverModeStartTimestampMonotime));
        String str3 = this.sdkIdentifier;
        if (str3 != null) {
            map.put("sdkIdentifier", CoreTelemetryEventUtilsKt.toValue(str3));
        }
        map.put("eventVersion", CoreTelemetryEventUtilsKt.toValue(this.eventVersion));
        map.put("simulation", CoreTelemetryEventUtilsKt.toValue(this.simulation));
        String str4 = this.locationEngine;
        if (str4 != null) {
            map.put("locationEngine", CoreTelemetryEventUtilsKt.toValue(str4));
        }
        map.put(f.C, CoreTelemetryEventUtilsKt.toValue(this.lat));
        map.put(f.D, CoreTelemetryEventUtilsKt.toValue(this.lng));
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) map);
        Intrinsics.i(valueValueOf, "valueOf(fields)");
        return valueValueOf;
    }
}
