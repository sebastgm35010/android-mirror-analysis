package com.mapbox.navigation.core.telemetry.events;

import android.content.Context;
import com.mapbox.common.TelemetrySystemUtils;
import com.mapbox.navigation.core.telemetry.NavTelemetryUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\b\u0080\b\u0018\u0000 +2\u00020\u0001:\u0001+BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\u0013\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\tHÖ\u0001R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006,"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "", "volumeLevel", "", "batteryLevel", "screenBrightness", "isBatteryPluggedIn", "", "connectivity", "", "audioType", "applicationState", "created", "feedbackId", "userId", "(IIIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApplicationState", "()Ljava/lang/String;", "getAudioType", "getBatteryLevel", "()I", "getConnectivity", "getCreated", "getFeedbackId", "()Z", "getScreenBrightness", "getUserId", "getVolumeLevel", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class PhoneState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String applicationState;

    @NotNull
    private final String audioType;
    private final int batteryLevel;

    @NotNull
    private final String connectivity;

    @NotNull
    private final String created;

    @NotNull
    private final String feedbackId;
    private final boolean isBatteryPluggedIn;
    private final int screenBrightness;

    @NotNull
    private final String userId;
    private final int volumeLevel;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/PhoneState$Companion;", "", "()V", "newInstance", "Lcom/mapbox/navigation/core/telemetry/events/PhoneState;", "context", "Landroid/content/Context;", "newInstance$libnavigation_core_release", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhoneState newInstance$libnavigation_core_release(@NotNull Context context) {
            Intrinsics.j(context, "context");
            int iObtainVolumeLevel = NavTelemetryUtilsKt.obtainVolumeLevel(context);
            int iObtainBatteryLevel = TelemetrySystemUtils.obtainBatteryLevel(context);
            int iObtainScreenBrightness = NavTelemetryUtilsKt.obtainScreenBrightness(context);
            boolean zIsPluggedIn = TelemetrySystemUtils.isPluggedIn(context);
            String strObtainCellularNetworkType = TelemetrySystemUtils.obtainCellularNetworkType(context);
            Intrinsics.i(strObtainCellularNetworkType, "obtainCellularNetworkType(context)");
            String strObtainAudioType = NavTelemetryUtilsKt.obtainAudioType(context);
            String strObtainApplicationState = TelemetrySystemUtils.obtainApplicationState(context);
            Intrinsics.i(strObtainApplicationState, "obtainApplicationState(context)");
            String strObtainCurrentDate = TelemetrySystemUtils.obtainCurrentDate();
            Intrinsics.i(strObtainCurrentDate, "obtainCurrentDate()");
            String strObtainUniversalUniqueIdentifier = TelemetrySystemUtils.obtainUniversalUniqueIdentifier();
            Intrinsics.i(strObtainUniversalUniqueIdentifier, "obtainUniversalUniqueIdentifier()");
            return new PhoneState(iObtainVolumeLevel, iObtainBatteryLevel, iObtainScreenBrightness, zIsPluggedIn, strObtainCellularNetworkType, strObtainAudioType, strObtainApplicationState, strObtainCurrentDate, strObtainUniversalUniqueIdentifier, "-");
        }

        private Companion() {
        }
    }

    public PhoneState(int i7, int i8, int i9, boolean z6, @NotNull String connectivity, @NotNull String audioType, @NotNull String applicationState, @NotNull String created, @NotNull String feedbackId, @NotNull String userId) {
        Intrinsics.j(connectivity, "connectivity");
        Intrinsics.j(audioType, "audioType");
        Intrinsics.j(applicationState, "applicationState");
        Intrinsics.j(created, "created");
        Intrinsics.j(feedbackId, "feedbackId");
        Intrinsics.j(userId, "userId");
        this.volumeLevel = i7;
        this.batteryLevel = i8;
        this.screenBrightness = i9;
        this.isBatteryPluggedIn = z6;
        this.connectivity = connectivity;
        this.audioType = audioType;
        this.applicationState = applicationState;
        this.created = created;
        this.feedbackId = feedbackId;
        this.userId = userId;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVolumeLevel() {
        return this.volumeLevel;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScreenBrightness() {
        return this.screenBrightness;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsBatteryPluggedIn() {
        return this.isBatteryPluggedIn;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConnectivity() {
        return this.connectivity;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAudioType() {
        return this.audioType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getApplicationState() {
        return this.applicationState;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCreated() {
        return this.created;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @NotNull
    public final PhoneState copy(int volumeLevel, int batteryLevel, int screenBrightness, boolean isBatteryPluggedIn, @NotNull String connectivity, @NotNull String audioType, @NotNull String applicationState, @NotNull String created, @NotNull String feedbackId, @NotNull String userId) {
        Intrinsics.j(connectivity, "connectivity");
        Intrinsics.j(audioType, "audioType");
        Intrinsics.j(applicationState, "applicationState");
        Intrinsics.j(created, "created");
        Intrinsics.j(feedbackId, "feedbackId");
        Intrinsics.j(userId, "userId");
        return new PhoneState(volumeLevel, batteryLevel, screenBrightness, isBatteryPluggedIn, connectivity, audioType, applicationState, created, feedbackId, userId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneState)) {
            return false;
        }
        PhoneState phoneState = (PhoneState) other;
        return this.volumeLevel == phoneState.volumeLevel && this.batteryLevel == phoneState.batteryLevel && this.screenBrightness == phoneState.screenBrightness && this.isBatteryPluggedIn == phoneState.isBatteryPluggedIn && Intrinsics.e(this.connectivity, phoneState.connectivity) && Intrinsics.e(this.audioType, phoneState.audioType) && Intrinsics.e(this.applicationState, phoneState.applicationState) && Intrinsics.e(this.created, phoneState.created) && Intrinsics.e(this.feedbackId, phoneState.feedbackId) && Intrinsics.e(this.userId, phoneState.userId);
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

    @NotNull
    public final String getConnectivity() {
        return this.connectivity;
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    @NotNull
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    public final int getScreenBrightness() {
        return this.screenBrightness;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public final int getVolumeLevel() {
        return this.volumeLevel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.volumeLevel) * 31) + Integer.hashCode(this.batteryLevel)) * 31) + Integer.hashCode(this.screenBrightness)) * 31;
        boolean z6 = this.isBatteryPluggedIn;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return ((((((((((((iHashCode + r6) * 31) + this.connectivity.hashCode()) * 31) + this.audioType.hashCode()) * 31) + this.applicationState.hashCode()) * 31) + this.created.hashCode()) * 31) + this.feedbackId.hashCode()) * 31) + this.userId.hashCode();
    }

    public final boolean isBatteryPluggedIn() {
        return this.isBatteryPluggedIn;
    }

    @NotNull
    public String toString() {
        return "PhoneState(volumeLevel=" + this.volumeLevel + ", batteryLevel=" + this.batteryLevel + ", screenBrightness=" + this.screenBrightness + ", isBatteryPluggedIn=" + this.isBatteryPluggedIn + ", connectivity=" + this.connectivity + ", audioType=" + this.audioType + ", applicationState=" + this.applicationState + ", created=" + this.created + ", feedbackId=" + this.feedbackId + ", userId=" + this.userId + ')';
    }
}
