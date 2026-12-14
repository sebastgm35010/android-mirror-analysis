package com.mapbox.navigation.core.telemetry.events;

import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.Scopes;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.bindgen.Value;
import com.mapbox.common.TelemetrySystemUtils;
import com.mapbox.navigation.base.internal.metric.MetricEventInternal;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0006\n\u0002\bZ\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000 ¥\u00012\u00020\u0001:\u0002¥\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u009c\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u009d\u0001H$J\u000f\u0010\u009f\u0001\u001a\u00020\u0012H ¢\u0006\u0003\b \u0001J\u0013\u0010¡\u0001\u001a\u00020\u00122\b\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\n\u0010¤\u0001\u001a\u00030\u009e\u0001H\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u0011\u0010\u001a\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\"\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0013\u0010$\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014R\u001a\u0010&\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR\u001a\u0010)\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\b\"\u0004\b+\u0010\nR\u001c\u0010,\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\b\"\u0004\b2\u0010\nR\u001a\u00103\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\nR\u001a\u00106\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\b\"\u0004\b8\u0010\nR\u0011\u00109\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0014R\u001a\u0010;\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\b\"\u0004\b=\u0010\nR\u001c\u0010>\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0014\"\u0004\b@\u0010/R\u001a\u0010A\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\b\"\u0004\bI\u0010\nR\u001a\u0010J\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\b\"\u0004\bL\u0010\nR\u001a\u0010M\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010D\"\u0004\bO\u0010FR\u001c\u0010P\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0014\"\u0004\bR\u0010/R\u0014\u0010S\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u0014R\u001c\u0010U\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0014\"\u0004\bW\u0010/R\u0011\u0010X\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0014R\u001a\u0010Z\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\b\"\u0004\b\\\u0010\nR\u001a\u0010]\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\b\"\u0004\b_\u0010\nR\u001c\u0010`\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u0014\"\u0004\bb\u0010/R\u001c\u0010c\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u0014\"\u0004\be\u0010/R\u001a\u0010f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\b\"\u0004\bh\u0010\nR\u001a\u0010i\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\b\"\u0004\bk\u0010\nR\u001a\u0010l\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\b\"\u0004\bn\u0010\nR\u001c\u0010o\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\u0014\"\u0004\bq\u0010/R\u001c\u0010r\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\u0014\"\u0004\bt\u0010/R\u001a\u0010u\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\b\"\u0004\bw\u0010\nR\u0011\u0010x\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\by\u0010\bR\u001c\u0010z\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u0014\"\u0004\b|\u0010/R\u0014\u0010}\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b~\u0010\u0014R\u001e\u0010\u007f\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0014\"\u0005\b\u0081\u0001\u0010/R\u001e\u0010\u0082\u0001\u001a\u00020\u001dX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u001f\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0014\"\u0005\b\u0088\u0001\u0010/R\u001d\u0010\u0089\u0001\u001a\u00020\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\b\"\u0005\b\u008b\u0001\u0010\nR\u001d\u0010\u008c\u0001\u001a\u00020\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\b\"\u0005\b\u008e\u0001\u0010\nR\u001d\u0010\u008f\u0001\u001a\u00020\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\b\"\u0005\b\u0091\u0001\u0010\nR\u001f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0014\"\u0005\b\u0094\u0001\u0010/R\u0016\u0010\u0095\u0001\u001a\u00020\u0012X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0014R\u001d\u0010\u0097\u0001\u001a\u00020\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010\b\"\u0005\b\u0099\u0001\u0010\nR\u0013\u0010\u009a\u0001\u001a\u00020\u0006¢\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\b¨\u0006¦\u0001"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;", "Lcom/mapbox/navigation/base/internal/metric/MetricEventInternal;", "phoneState", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "(Lcom/mapbox/navigation/core/telemetry/events/PhoneState;)V", "absoluteDistanceToDestination", "", "getAbsoluteDistanceToDestination", "()I", "setAbsoluteDistanceToDestination", "(I)V", "appMetadata", "Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "getAppMetadata", "()Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "setAppMetadata", "(Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;)V", "applicationState", "", "getApplicationState", "()Ljava/lang/String;", "audioType", "getAudioType", "bannerIndex", "getBannerIndex", "setBannerIndex", "batteryLevel", "getBatteryLevel", "batteryPluggedIn", "", "getBatteryPluggedIn", "()Z", "connectivity", "getConnectivity", "created", "getCreated", EasyDriveProp.DEVICE, "getDevice", "distanceCompleted", "getDistanceCompleted", "setDistanceCompleted", "distanceRemaining", "getDistanceRemaining", "setDistanceRemaining", "driverMode", "getDriverMode", "setDriverMode", "(Ljava/lang/String;)V", "durationRemaining", "getDurationRemaining", "setDurationRemaining", "estimatedDistance", "getEstimatedDistance", "setEstimatedDistance", "estimatedDuration", "getEstimatedDuration", "setEstimatedDuration", NotificationCompat.CATEGORY_EVENT, "getEvent", "eventVersion", "getEventVersion", "setEventVersion", "geometry", "getGeometry", "setGeometry", f.C, "", "getLat", "()D", "setLat", "(D)V", "legCount", "getLegCount", "setLegCount", "legIndex", "getLegIndex", "setLegIndex", f.D, "getLng", "setLng", "locationEngine", "getLocationEngine", "setLocationEngine", "metricName", "getMetricName", "navigatorSessionIdentifier", "getNavigatorSessionIdentifier", "setNavigatorSessionIdentifier", "operatingSystem", "getOperatingSystem", "originalEstimatedDistance", "getOriginalEstimatedDistance", "setOriginalEstimatedDistance", "originalEstimatedDuration", "getOriginalEstimatedDuration", "setOriginalEstimatedDuration", "originalGeometry", "getOriginalGeometry", "setOriginalGeometry", "originalRequestIdentifier", "getOriginalRequestIdentifier", "setOriginalRequestIdentifier", "originalStepCount", "getOriginalStepCount", "setOriginalStepCount", "percentTimeInForeground", "getPercentTimeInForeground", "setPercentTimeInForeground", "percentTimeInPortrait", "getPercentTimeInPortrait", "setPercentTimeInPortrait", Scopes.PROFILE, "getProfile", "setProfile", "requestIdentifier", "getRequestIdentifier", "setRequestIdentifier", "rerouteCount", "getRerouteCount", "setRerouteCount", "screenBrightness", "getScreenBrightness", "sdkIdentifier", "getSdkIdentifier", "setSdkIdentifier", "sdkVersion", "getSdkVersion", "sessionIdentifier", "getSessionIdentifier", "setSessionIdentifier", "simulation", "getSimulation", "setSimulation", "(Z)V", "startTimestamp", "getStartTimestamp", "setStartTimestamp", "stepCount", "getStepCount", "setStepCount", "stepIndex", "getStepIndex", "setStepIndex", "totalStepCount", "getTotalStepCount", "setTotalStepCount", "tripIdentifier", "getTripIdentifier", "setTripIdentifier", WiseOpenHianalyticsData.UNION_VERSION, "getVersion", "voiceIndex", "getVoiceIndex", "setVoiceIndex", "volumeLevel", "getVolumeLevel", "customFields", "", "Lcom/mapbox/bindgen/Value;", "getEventName", "getEventName$libnavigation_core_release", "toJson", "gson", "Lcom/google/gson/Gson;", "toValue", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class NavigationEvent implements MetricEventInternal {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String OPERATING_SYSTEM = Intrinsics.s("Android - ", Build.VERSION.RELEASE);
    private int absoluteDistanceToDestination;

    @Nullable
    private AppMetadata appMetadata;

    @NotNull
    private final String applicationState;

    @NotNull
    private final String audioType;
    private int bannerIndex;
    private final int batteryLevel;
    private final boolean batteryPluggedIn;

    @NotNull
    private final String connectivity;

    @NotNull
    private final String created;

    @Nullable
    private final String device;
    private int distanceCompleted;
    private int distanceRemaining;

    @Nullable
    private String driverMode;
    private int durationRemaining;
    private int estimatedDistance;
    private int estimatedDuration;

    @NotNull
    private final String event;
    private int eventVersion;

    @Nullable
    private String geometry;
    private double lat;
    private int legCount;
    private int legIndex;
    private double lng;

    @Nullable
    private String locationEngine;

    @Nullable
    private String navigatorSessionIdentifier;

    @NotNull
    private final String operatingSystem;
    private int originalEstimatedDistance;
    private int originalEstimatedDuration;

    @Nullable
    private String originalGeometry;

    @Nullable
    private String originalRequestIdentifier;
    private int originalStepCount;
    private int percentTimeInForeground;
    private int percentTimeInPortrait;

    @Nullable
    private String profile;

    @Nullable
    private String requestIdentifier;
    private int rerouteCount;
    private final int screenBrightness;

    @Nullable
    private String sdkIdentifier;

    @NotNull
    private final String sdkVersion;

    @Nullable
    private String sessionIdentifier;
    private boolean simulation;

    @Nullable
    private String startTimestamp;
    private int stepCount;
    private int stepIndex;
    private int totalStepCount;

    @Nullable
    private String tripIdentifier;

    @NotNull
    private final String version;
    private int voiceIndex;
    private final int volumeLevel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent$Companion;", "", "()V", "OPERATING_SYSTEM", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NavigationEvent(@NotNull PhoneState phoneState) {
        Intrinsics.j(phoneState, "phoneState");
        this.version = "2.2";
        this.operatingSystem = OPERATING_SYSTEM;
        this.device = Build.MODEL;
        this.sdkVersion = "2.21.0";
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
        this.event = getEventName$libnavigation_core_release();
    }

    @Nullable
    protected abstract Map<String, Value> customFields();

    public final int getAbsoluteDistanceToDestination() {
        return this.absoluteDistanceToDestination;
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

    public final int getBannerIndex() {
        return this.bannerIndex;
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

    @Nullable
    public final String getDevice() {
        return this.device;
    }

    public final int getDistanceCompleted() {
        return this.distanceCompleted;
    }

    public final int getDistanceRemaining() {
        return this.distanceRemaining;
    }

    @Nullable
    public final String getDriverMode() {
        return this.driverMode;
    }

    public final int getDurationRemaining() {
        return this.durationRemaining;
    }

    public final int getEstimatedDistance() {
        return this.estimatedDistance;
    }

    public final int getEstimatedDuration() {
        return this.estimatedDuration;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }

    @NotNull
    public abstract String getEventName$libnavigation_core_release();

    public final int getEventVersion() {
        return this.eventVersion;
    }

    @Nullable
    public final String getGeometry() {
        return this.geometry;
    }

    public final double getLat() {
        return this.lat;
    }

    public final int getLegCount() {
        return this.legCount;
    }

    public final int getLegIndex() {
        return this.legIndex;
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
        return getEventName$libnavigation_core_release();
    }

    @Nullable
    public final String getNavigatorSessionIdentifier() {
        return this.navigatorSessionIdentifier;
    }

    @NotNull
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    public final int getOriginalEstimatedDistance() {
        return this.originalEstimatedDistance;
    }

    public final int getOriginalEstimatedDuration() {
        return this.originalEstimatedDuration;
    }

    @Nullable
    public final String getOriginalGeometry() {
        return this.originalGeometry;
    }

    @Nullable
    public final String getOriginalRequestIdentifier() {
        return this.originalRequestIdentifier;
    }

    public final int getOriginalStepCount() {
        return this.originalStepCount;
    }

    public final int getPercentTimeInForeground() {
        return this.percentTimeInForeground;
    }

    public final int getPercentTimeInPortrait() {
        return this.percentTimeInPortrait;
    }

    @Nullable
    public final String getProfile() {
        return this.profile;
    }

    @Nullable
    public final String getRequestIdentifier() {
        return this.requestIdentifier;
    }

    public final int getRerouteCount() {
        return this.rerouteCount;
    }

    public final int getScreenBrightness() {
        return this.screenBrightness;
    }

    @Nullable
    public final String getSdkIdentifier() {
        return this.sdkIdentifier;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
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

    public final int getStepCount() {
        return this.stepCount;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    public final int getTotalStepCount() {
        return this.totalStepCount;
    }

    @Nullable
    public final String getTripIdentifier() {
        return this.tripIdentifier;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public final int getVoiceIndex() {
        return this.voiceIndex;
    }

    public final int getVolumeLevel() {
        return this.volumeLevel;
    }

    public final void setAbsoluteDistanceToDestination(int i7) {
        this.absoluteDistanceToDestination = i7;
    }

    public final void setAppMetadata(@Nullable AppMetadata appMetadata) {
        this.appMetadata = appMetadata;
    }

    public final void setBannerIndex(int i7) {
        this.bannerIndex = i7;
    }

    public final void setDistanceCompleted(int i7) {
        this.distanceCompleted = i7;
    }

    public final void setDistanceRemaining(int i7) {
        this.distanceRemaining = i7;
    }

    public final void setDriverMode(@Nullable String str) {
        this.driverMode = str;
    }

    public final void setDurationRemaining(int i7) {
        this.durationRemaining = i7;
    }

    public final void setEstimatedDistance(int i7) {
        this.estimatedDistance = i7;
    }

    public final void setEstimatedDuration(int i7) {
        this.estimatedDuration = i7;
    }

    public final void setEventVersion(int i7) {
        this.eventVersion = i7;
    }

    public final void setGeometry(@Nullable String str) {
        this.geometry = str;
    }

    public final void setLat(double d7) {
        this.lat = d7;
    }

    public final void setLegCount(int i7) {
        this.legCount = i7;
    }

    public final void setLegIndex(int i7) {
        this.legIndex = i7;
    }

    public final void setLng(double d7) {
        this.lng = d7;
    }

    public final void setLocationEngine(@Nullable String str) {
        this.locationEngine = str;
    }

    public final void setNavigatorSessionIdentifier(@Nullable String str) {
        this.navigatorSessionIdentifier = str;
    }

    public final void setOriginalEstimatedDistance(int i7) {
        this.originalEstimatedDistance = i7;
    }

    public final void setOriginalEstimatedDuration(int i7) {
        this.originalEstimatedDuration = i7;
    }

    public final void setOriginalGeometry(@Nullable String str) {
        this.originalGeometry = str;
    }

    public final void setOriginalRequestIdentifier(@Nullable String str) {
        this.originalRequestIdentifier = str;
    }

    public final void setOriginalStepCount(int i7) {
        this.originalStepCount = i7;
    }

    public final void setPercentTimeInForeground(int i7) {
        this.percentTimeInForeground = i7;
    }

    public final void setPercentTimeInPortrait(int i7) {
        this.percentTimeInPortrait = i7;
    }

    public final void setProfile(@Nullable String str) {
        this.profile = str;
    }

    public final void setRequestIdentifier(@Nullable String str) {
        this.requestIdentifier = str;
    }

    public final void setRerouteCount(int i7) {
        this.rerouteCount = i7;
    }

    public final void setSdkIdentifier(@Nullable String str) {
        this.sdkIdentifier = str;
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

    public final void setStepCount(int i7) {
        this.stepCount = i7;
    }

    public final void setStepIndex(int i7) {
        this.stepIndex = i7;
    }

    public final void setTotalStepCount(int i7) {
        this.totalStepCount = i7;
    }

    public final void setTripIdentifier(@Nullable String str) {
        this.tripIdentifier = str;
    }

    public final void setVoiceIndex(int i7) {
        this.voiceIndex = i7;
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
        map.put(WiseOpenHianalyticsData.UNION_VERSION, CoreTelemetryEventUtilsKt.toValue(this.version));
        map.put("operatingSystem", CoreTelemetryEventUtilsKt.toValue(this.operatingSystem));
        String str = this.device;
        if (str != null) {
            map.put(EasyDriveProp.DEVICE, CoreTelemetryEventUtilsKt.toValue(str));
        }
        map.put("sdkVersion", CoreTelemetryEventUtilsKt.toValue(this.sdkVersion));
        map.put("created", CoreTelemetryEventUtilsKt.toValue(this.created));
        map.put("volumeLevel", CoreTelemetryEventUtilsKt.toValue(this.volumeLevel));
        map.put("batteryLevel", CoreTelemetryEventUtilsKt.toValue(this.batteryLevel));
        map.put("screenBrightness", CoreTelemetryEventUtilsKt.toValue(this.screenBrightness));
        map.put("batteryPluggedIn", CoreTelemetryEventUtilsKt.toValue(this.batteryPluggedIn));
        map.put("connectivity", CoreTelemetryEventUtilsKt.toValue(this.connectivity));
        map.put("audioType", CoreTelemetryEventUtilsKt.toValue(this.audioType));
        map.put("applicationState", CoreTelemetryEventUtilsKt.toValue(this.applicationState));
        map.put(NotificationCompat.CATEGORY_EVENT, CoreTelemetryEventUtilsKt.toValue(this.event));
        String str2 = this.sdkIdentifier;
        if (str2 != null) {
            map.put("sdkIdentifier", CoreTelemetryEventUtilsKt.toValue(str2));
        }
        String str3 = this.navigatorSessionIdentifier;
        if (str3 != null) {
            map.put("navigatorSessionIdentifier", CoreTelemetryEventUtilsKt.toValue(str3));
        }
        String str4 = this.startTimestamp;
        if (str4 != null) {
            map.put("startTimestamp", CoreTelemetryEventUtilsKt.toValue(str4));
        }
        String str5 = this.driverMode;
        if (str5 != null) {
            map.put("driverMode", CoreTelemetryEventUtilsKt.toValue(str5));
        }
        String str6 = this.sessionIdentifier;
        if (str6 != null) {
            map.put("sessionIdentifier", CoreTelemetryEventUtilsKt.toValue(str6));
        }
        String str7 = this.geometry;
        if (str7 != null) {
            map.put("geometry", CoreTelemetryEventUtilsKt.toValue(str7));
        }
        String str8 = this.profile;
        if (str8 != null) {
            map.put(Scopes.PROFILE, CoreTelemetryEventUtilsKt.toValue(str8));
        }
        String str9 = this.originalRequestIdentifier;
        if (str9 != null) {
            map.put("originalRequestIdentifier", CoreTelemetryEventUtilsKt.toValue(str9));
        }
        String str10 = this.requestIdentifier;
        if (str10 != null) {
            map.put("requestIdentifier", CoreTelemetryEventUtilsKt.toValue(str10));
        }
        String str11 = this.originalGeometry;
        if (str11 != null) {
            map.put("originalGeometry", CoreTelemetryEventUtilsKt.toValue(str11));
        }
        String str12 = this.locationEngine;
        if (str12 != null) {
            map.put("locationEngine", CoreTelemetryEventUtilsKt.toValue(str12));
        }
        String str13 = this.tripIdentifier;
        if (str13 != null) {
            map.put("tripIdentifier", CoreTelemetryEventUtilsKt.toValue(str13));
        }
        map.put(f.C, CoreTelemetryEventUtilsKt.toValue(this.lat));
        map.put(f.D, CoreTelemetryEventUtilsKt.toValue(this.lng));
        map.put("simulation", CoreTelemetryEventUtilsKt.toValue(this.simulation));
        map.put("absoluteDistanceToDestination", CoreTelemetryEventUtilsKt.toValue(this.absoluteDistanceToDestination));
        map.put("percentTimeInPortrait", CoreTelemetryEventUtilsKt.toValue(this.percentTimeInPortrait));
        map.put("percentTimeInForeground", CoreTelemetryEventUtilsKt.toValue(this.percentTimeInForeground));
        map.put("distanceCompleted", CoreTelemetryEventUtilsKt.toValue(this.distanceCompleted));
        map.put("distanceRemaining", CoreTelemetryEventUtilsKt.toValue(this.distanceRemaining));
        map.put("durationRemaining", CoreTelemetryEventUtilsKt.toValue(this.durationRemaining));
        map.put("eventVersion", CoreTelemetryEventUtilsKt.toValue(this.eventVersion));
        map.put("estimatedDistance", CoreTelemetryEventUtilsKt.toValue(this.estimatedDistance));
        map.put("estimatedDuration", CoreTelemetryEventUtilsKt.toValue(this.estimatedDuration));
        map.put("rerouteCount", CoreTelemetryEventUtilsKt.toValue(this.rerouteCount));
        map.put("originalEstimatedDistance", CoreTelemetryEventUtilsKt.toValue(this.originalEstimatedDistance));
        map.put("originalEstimatedDuration", CoreTelemetryEventUtilsKt.toValue(this.originalEstimatedDuration));
        map.put("stepCount", CoreTelemetryEventUtilsKt.toValue(this.stepCount));
        map.put("originalStepCount", CoreTelemetryEventUtilsKt.toValue(this.originalStepCount));
        map.put("legIndex", CoreTelemetryEventUtilsKt.toValue(this.legIndex));
        map.put("legCount", CoreTelemetryEventUtilsKt.toValue(this.legCount));
        map.put("stepIndex", CoreTelemetryEventUtilsKt.toValue(this.stepIndex));
        map.put("voiceIndex", CoreTelemetryEventUtilsKt.toValue(this.voiceIndex));
        map.put("bannerIndex", CoreTelemetryEventUtilsKt.toValue(this.bannerIndex));
        map.put("totalStepCount", CoreTelemetryEventUtilsKt.toValue(this.totalStepCount));
        AppMetadata appMetadata = this.appMetadata;
        if (appMetadata != null) {
            map.put("appMetadata", CoreTelemetryEventUtilsKt.toValue(appMetadata));
        }
        Map<String, Value> mapCustomFields = customFields();
        if (mapCustomFields == null) {
            mapCustomFields = t.i();
        }
        map.putAll(mapCustomFields);
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) map);
        Intrinsics.i(valueValueOf, "valueOf(fields)");
        return valueValueOf;
    }
}
