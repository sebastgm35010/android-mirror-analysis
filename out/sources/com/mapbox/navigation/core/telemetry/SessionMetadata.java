package com.mapbox.navigation.core.telemetry;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/SessionMetadata;", "", "navigatorSessionIdentifier", "", "driverModeId", "driverModeStartTime", "Ljava/util/Date;", "telemetryNavSessionState", "Lcom/mapbox/navigation/core/telemetry/TelemetryNavSessionState;", "dynamicValues", "Lcom/mapbox/navigation/core/telemetry/DynamicSessionValues;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Lcom/mapbox/navigation/core/telemetry/TelemetryNavSessionState;Lcom/mapbox/navigation/core/telemetry/DynamicSessionValues;)V", "getDriverModeId", "()Ljava/lang/String;", "setDriverModeId", "(Ljava/lang/String;)V", "getDriverModeStartTime", "()Ljava/util/Date;", "getDynamicValues", "()Lcom/mapbox/navigation/core/telemetry/DynamicSessionValues;", "getNavigatorSessionIdentifier", "getTelemetryNavSessionState", "()Lcom/mapbox/navigation/core/telemetry/TelemetryNavSessionState;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final /* data */ class SessionMetadata {

    @NotNull
    private String driverModeId;

    @NotNull
    private final Date driverModeStartTime;

    @NotNull
    private final DynamicSessionValues dynamicValues;

    @NotNull
    private final String navigatorSessionIdentifier;

    @NotNull
    private final TelemetryNavSessionState telemetryNavSessionState;

    public SessionMetadata(@NotNull String navigatorSessionIdentifier, @NotNull String driverModeId, @NotNull Date driverModeStartTime, @NotNull TelemetryNavSessionState telemetryNavSessionState, @NotNull DynamicSessionValues dynamicValues) {
        Intrinsics.j(navigatorSessionIdentifier, "navigatorSessionIdentifier");
        Intrinsics.j(driverModeId, "driverModeId");
        Intrinsics.j(driverModeStartTime, "driverModeStartTime");
        Intrinsics.j(telemetryNavSessionState, "telemetryNavSessionState");
        Intrinsics.j(dynamicValues, "dynamicValues");
        this.navigatorSessionIdentifier = navigatorSessionIdentifier;
        this.driverModeId = driverModeId;
        this.driverModeStartTime = driverModeStartTime;
        this.telemetryNavSessionState = telemetryNavSessionState;
        this.dynamicValues = dynamicValues;
    }

    public static /* synthetic */ SessionMetadata copy$default(SessionMetadata sessionMetadata, String str, String str2, Date date, TelemetryNavSessionState telemetryNavSessionState, DynamicSessionValues dynamicSessionValues, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = sessionMetadata.navigatorSessionIdentifier;
        }
        if ((i7 & 2) != 0) {
            str2 = sessionMetadata.driverModeId;
        }
        String str3 = str2;
        if ((i7 & 4) != 0) {
            date = sessionMetadata.driverModeStartTime;
        }
        Date date2 = date;
        if ((i7 & 8) != 0) {
            telemetryNavSessionState = sessionMetadata.telemetryNavSessionState;
        }
        TelemetryNavSessionState telemetryNavSessionState2 = telemetryNavSessionState;
        if ((i7 & 16) != 0) {
            dynamicSessionValues = sessionMetadata.dynamicValues;
        }
        return sessionMetadata.copy(str, str3, date2, telemetryNavSessionState2, dynamicSessionValues);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNavigatorSessionIdentifier() {
        return this.navigatorSessionIdentifier;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDriverModeId() {
        return this.driverModeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getDriverModeStartTime() {
        return this.driverModeStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TelemetryNavSessionState getTelemetryNavSessionState() {
        return this.telemetryNavSessionState;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DynamicSessionValues getDynamicValues() {
        return this.dynamicValues;
    }

    @NotNull
    public final SessionMetadata copy(@NotNull String navigatorSessionIdentifier, @NotNull String driverModeId, @NotNull Date driverModeStartTime, @NotNull TelemetryNavSessionState telemetryNavSessionState, @NotNull DynamicSessionValues dynamicValues) {
        Intrinsics.j(navigatorSessionIdentifier, "navigatorSessionIdentifier");
        Intrinsics.j(driverModeId, "driverModeId");
        Intrinsics.j(driverModeStartTime, "driverModeStartTime");
        Intrinsics.j(telemetryNavSessionState, "telemetryNavSessionState");
        Intrinsics.j(dynamicValues, "dynamicValues");
        return new SessionMetadata(navigatorSessionIdentifier, driverModeId, driverModeStartTime, telemetryNavSessionState, dynamicValues);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionMetadata)) {
            return false;
        }
        SessionMetadata sessionMetadata = (SessionMetadata) other;
        return Intrinsics.e(this.navigatorSessionIdentifier, sessionMetadata.navigatorSessionIdentifier) && Intrinsics.e(this.driverModeId, sessionMetadata.driverModeId) && Intrinsics.e(this.driverModeStartTime, sessionMetadata.driverModeStartTime) && this.telemetryNavSessionState == sessionMetadata.telemetryNavSessionState && Intrinsics.e(this.dynamicValues, sessionMetadata.dynamicValues);
    }

    @NotNull
    public final String getDriverModeId() {
        return this.driverModeId;
    }

    @NotNull
    public final Date getDriverModeStartTime() {
        return this.driverModeStartTime;
    }

    @NotNull
    public final DynamicSessionValues getDynamicValues() {
        return this.dynamicValues;
    }

    @NotNull
    public final String getNavigatorSessionIdentifier() {
        return this.navigatorSessionIdentifier;
    }

    @NotNull
    public final TelemetryNavSessionState getTelemetryNavSessionState() {
        return this.telemetryNavSessionState;
    }

    public int hashCode() {
        return (((((((this.navigatorSessionIdentifier.hashCode() * 31) + this.driverModeId.hashCode()) * 31) + this.driverModeStartTime.hashCode()) * 31) + this.telemetryNavSessionState.hashCode()) * 31) + this.dynamicValues.hashCode();
    }

    public final void setDriverModeId(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.driverModeId = str;
    }

    @NotNull
    public String toString() {
        return "SessionMetadata(navigatorSessionIdentifier=" + this.navigatorSessionIdentifier + ", driverModeId=" + this.driverModeId + ", driverModeStartTime=" + this.driverModeStartTime + ", telemetryNavSessionState=" + this.telemetryNavSessionState + ", dynamicValues=" + this.dynamicValues + ')';
    }

    public /* synthetic */ SessionMetadata(String str, String str2, Date date, TelemetryNavSessionState telemetryNavSessionState, DynamicSessionValues dynamicSessionValues, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i7 & 4) != 0 ? new Date() : date, telemetryNavSessionState, (i7 & 16) != 0 ? new DynamicSessionValues(0, 0L, 0, null, 0, 0, 63, null) : dynamicSessionValues);
    }
}
