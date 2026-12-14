package com.mapbox.navigation.core.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "", "()V", "sessionId", "", "getSessionId", "()Ljava/lang/String;", "ActiveGuidance", "FreeDrive", "Idle", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState$Idle;", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState$FreeDrive;", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState$ActiveGuidance;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class HistoryRecordingSessionState {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState$ActiveGuidance;", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "sessionId", "", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class ActiveGuidance extends HistoryRecordingSessionState {

        @NotNull
        private final String sessionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActiveGuidance(@NotNull String sessionId) {
            super(null);
            Intrinsics.j(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        public static /* synthetic */ ActiveGuidance copy$default(ActiveGuidance activeGuidance, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = activeGuidance.getSessionId();
            }
            return activeGuidance.copy(str);
        }

        @NotNull
        public final String component1() {
            return getSessionId();
        }

        @NotNull
        public final ActiveGuidance copy(@NotNull String sessionId) {
            Intrinsics.j(sessionId, "sessionId");
            return new ActiveGuidance(sessionId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActiveGuidance) && Intrinsics.e(getSessionId(), ((ActiveGuidance) other).getSessionId());
        }

        @Override // com.mapbox.navigation.core.internal.HistoryRecordingSessionState
        @NotNull
        public String getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            return getSessionId().hashCode();
        }

        @NotNull
        public String toString() {
            return "ActiveGuidance(sessionId=" + getSessionId() + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState$FreeDrive;", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "sessionId", "", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class FreeDrive extends HistoryRecordingSessionState {

        @NotNull
        private final String sessionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FreeDrive(@NotNull String sessionId) {
            super(null);
            Intrinsics.j(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        public static /* synthetic */ FreeDrive copy$default(FreeDrive freeDrive, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = freeDrive.getSessionId();
            }
            return freeDrive.copy(str);
        }

        @NotNull
        public final String component1() {
            return getSessionId();
        }

        @NotNull
        public final FreeDrive copy(@NotNull String sessionId) {
            Intrinsics.j(sessionId, "sessionId");
            return new FreeDrive(sessionId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FreeDrive) && Intrinsics.e(getSessionId(), ((FreeDrive) other).getSessionId());
        }

        @Override // com.mapbox.navigation.core.internal.HistoryRecordingSessionState
        @NotNull
        public String getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            return getSessionId().hashCode();
        }

        @NotNull
        public String toString() {
            return "FreeDrive(sessionId=" + getSessionId() + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState$Idle;", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "()V", "sessionId", "", "getSessionId", "()Ljava/lang/String;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Idle extends HistoryRecordingSessionState {

        @NotNull
        public static final Idle INSTANCE = new Idle();

        @NotNull
        private static final String sessionId = "";

        private Idle() {
            super(null);
        }

        @Override // com.mapbox.navigation.core.internal.HistoryRecordingSessionState
        @NotNull
        public String getSessionId() {
            return sessionId;
        }
    }

    public /* synthetic */ HistoryRecordingSessionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getSessionId();

    private HistoryRecordingSessionState() {
    }
}
