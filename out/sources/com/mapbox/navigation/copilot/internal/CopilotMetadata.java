package com.mapbox.navigation.copilot.internal;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.mapbox.navigation.copilot.HistoryAttachmentsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jm\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006*"}, d2 = {"Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "", "appMode", "", "driveMode", "driveId", "startedAt", "endedAt", "navSdkVersion", "navNativeSdkVersion", "appVersion", "appUserId", "appSessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppMode", "()Ljava/lang/String;", "getAppSessionId", "getAppUserId", "getAppVersion", "getDriveId", "getDriveMode", "getEndedAt", "getNavNativeSdkVersion", "getNavSdkVersion", "getStartedAt", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class CopilotMetadata {

    @NotNull
    private final String appMode;

    @NotNull
    private final String appSessionId;

    @NotNull
    private final String appUserId;

    @NotNull
    private final String appVersion;

    @NotNull
    private final String driveId;

    @NotNull
    private final String driveMode;

    @NotNull
    private final String endedAt;

    @NotNull
    private final String navNativeSdkVersion;

    @NotNull
    private final String navSdkVersion;

    @NotNull
    private final String startedAt;

    public CopilotMetadata() {
        this(null, null, null, null, null, null, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppMode() {
        return this.appMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDriveMode() {
        return this.driveMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDriveId() {
        return this.driveId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStartedAt() {
        return this.startedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEndedAt() {
        return this.endedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNavSdkVersion() {
        return this.navSdkVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNavNativeSdkVersion() {
        return this.navNativeSdkVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAppUserId() {
        return this.appUserId;
    }

    @NotNull
    public final CopilotMetadata copy(@NotNull String appMode, @NotNull String driveMode, @NotNull String driveId, @NotNull String startedAt, @NotNull String endedAt, @NotNull String navSdkVersion, @NotNull String navNativeSdkVersion, @NotNull String appVersion, @NotNull String appUserId, @NotNull String appSessionId) {
        Intrinsics.j(appMode, "appMode");
        Intrinsics.j(driveMode, "driveMode");
        Intrinsics.j(driveId, "driveId");
        Intrinsics.j(startedAt, "startedAt");
        Intrinsics.j(endedAt, "endedAt");
        Intrinsics.j(navSdkVersion, "navSdkVersion");
        Intrinsics.j(navNativeSdkVersion, "navNativeSdkVersion");
        Intrinsics.j(appVersion, "appVersion");
        Intrinsics.j(appUserId, "appUserId");
        Intrinsics.j(appSessionId, "appSessionId");
        return new CopilotMetadata(appMode, driveMode, driveId, startedAt, endedAt, navSdkVersion, navNativeSdkVersion, appVersion, appUserId, appSessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CopilotMetadata)) {
            return false;
        }
        CopilotMetadata copilotMetadata = (CopilotMetadata) other;
        return Intrinsics.e(this.appMode, copilotMetadata.appMode) && Intrinsics.e(this.driveMode, copilotMetadata.driveMode) && Intrinsics.e(this.driveId, copilotMetadata.driveId) && Intrinsics.e(this.startedAt, copilotMetadata.startedAt) && Intrinsics.e(this.endedAt, copilotMetadata.endedAt) && Intrinsics.e(this.navSdkVersion, copilotMetadata.navSdkVersion) && Intrinsics.e(this.navNativeSdkVersion, copilotMetadata.navNativeSdkVersion) && Intrinsics.e(this.appVersion, copilotMetadata.appVersion) && Intrinsics.e(this.appUserId, copilotMetadata.appUserId) && Intrinsics.e(this.appSessionId, copilotMetadata.appSessionId);
    }

    @NotNull
    public final String getAppMode() {
        return this.appMode;
    }

    @NotNull
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    public final String getAppUserId() {
        return this.appUserId;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getDriveId() {
        return this.driveId;
    }

    @NotNull
    public final String getDriveMode() {
        return this.driveMode;
    }

    @NotNull
    public final String getEndedAt() {
        return this.endedAt;
    }

    @NotNull
    public final String getNavNativeSdkVersion() {
        return this.navNativeSdkVersion;
    }

    @NotNull
    public final String getNavSdkVersion() {
        return this.navSdkVersion;
    }

    @NotNull
    public final String getStartedAt() {
        return this.startedAt;
    }

    public int hashCode() {
        return (((((((((((((((((this.appMode.hashCode() * 31) + this.driveMode.hashCode()) * 31) + this.driveId.hashCode()) * 31) + this.startedAt.hashCode()) * 31) + this.endedAt.hashCode()) * 31) + this.navSdkVersion.hashCode()) * 31) + this.navNativeSdkVersion.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.appUserId.hashCode()) * 31) + this.appSessionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CopilotMetadata(appMode=" + this.appMode + ", driveMode=" + this.driveMode + ", driveId=" + this.driveId + ", startedAt=" + this.startedAt + ", endedAt=" + this.endedAt + ", navSdkVersion=" + this.navSdkVersion + ", navNativeSdkVersion=" + this.navNativeSdkVersion + ", appVersion=" + this.appVersion + ", appUserId=" + this.appUserId + ", appSessionId=" + this.appSessionId + ')';
    }

    public CopilotMetadata(@NotNull String appMode, @NotNull String driveMode, @NotNull String driveId, @NotNull String startedAt, @NotNull String endedAt, @NotNull String navSdkVersion, @NotNull String navNativeSdkVersion, @NotNull String appVersion, @NotNull String appUserId, @NotNull String appSessionId) {
        Intrinsics.j(appMode, "appMode");
        Intrinsics.j(driveMode, "driveMode");
        Intrinsics.j(driveId, "driveId");
        Intrinsics.j(startedAt, "startedAt");
        Intrinsics.j(endedAt, "endedAt");
        Intrinsics.j(navSdkVersion, "navSdkVersion");
        Intrinsics.j(navNativeSdkVersion, "navNativeSdkVersion");
        Intrinsics.j(appVersion, "appVersion");
        Intrinsics.j(appUserId, "appUserId");
        Intrinsics.j(appSessionId, "appSessionId");
        this.appMode = appMode;
        this.driveMode = driveMode;
        this.driveId = driveId;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.navSdkVersion = navSdkVersion;
        this.navNativeSdkVersion = navNativeSdkVersion;
        this.appVersion = appVersion;
        this.appUserId = appUserId;
        this.appSessionId = appSessionId;
    }

    public /* synthetic */ CopilotMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "_" : str3, (i7 & 8) != 0 ? "" : str4, (i7 & 16) != 0 ? "" : str5, (i7 & 32) != 0 ? HistoryAttachmentsUtils.INSTANCE.retrieveNavSdkVersion() : str6, (i7 & 64) != 0 ? HistoryAttachmentsUtils.INSTANCE.retrieveNavNativeSdkVersion() : str7, (i7 & 128) == 0 ? str8 : "", (i7 & 256) != 0 ? "_" : str9, (i7 & 512) == 0 ? str10 : "_");
    }
}
