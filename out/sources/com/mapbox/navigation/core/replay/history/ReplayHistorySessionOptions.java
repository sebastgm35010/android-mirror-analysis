package com.mapbox.navigation.core.replay.history;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.history.model.HistoryEvent;
import com.mapbox.navigation.core.history.model.SetRouteHistoryEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B!\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;", "", "filePath", "", "replayHistoryMapper", "Lcom/mapbox/navigation/core/replay/history/ReplayHistoryMapper;", "enableSetRoute", "", "(Ljava/lang/String;Lcom/mapbox/navigation/core/replay/history/ReplayHistoryMapper;Z)V", "getEnableSetRoute", "()Z", "getFilePath", "()Ljava/lang/String;", "getReplayHistoryMapper", "()Lcom/mapbox/navigation/core/replay/history/ReplayHistoryMapper;", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions$Builder;", "toString", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class ReplayHistorySessionOptions {
    private final boolean enableSetRoute;

    @Nullable
    private final String filePath;

    @NotNull
    private final ReplayHistoryMapper replayHistoryMapper;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions$Builder;", "", "()V", "enableSetRoute", "", "filePath", "", "replayHistoryMapper", "Lcom/mapbox/navigation/core/replay/history/ReplayHistoryMapper;", "build", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @ExperimentalPreviewMapboxNavigationAPI
    public static final class Builder {

        @Nullable
        private String filePath;

        @NotNull
        private ReplayHistoryMapper replayHistoryMapper = new ReplayHistoryMapper.Builder().setRouteMapper(new ReplayHistoryEventMapper() { // from class: com.mapbox.navigation.core.replay.history.f
            @Override // com.mapbox.navigation.core.replay.history.ReplayHistoryEventMapper
            public final ReplayEventBase map(HistoryEvent historyEvent) {
                return ReplayHistorySessionOptions.Builder.m2023replayHistoryMapper$lambda0((SetRouteHistoryEvent) historyEvent);
            }
        }).build();
        private boolean enableSetRoute = true;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: replayHistoryMapper$lambda-0, reason: not valid java name */
        public static final ReplayEventBase m2023replayHistoryMapper$lambda0(SetRouteHistoryEvent it) {
            Intrinsics.j(it, "it");
            return new ReplaySetNavigationRoute.Builder(it.getEventTimestamp()).route(it.getNavigationRoute()).build();
        }

        @NotNull
        public final ReplayHistorySessionOptions build() {
            return new ReplayHistorySessionOptions(this.filePath, this.replayHistoryMapper, this.enableSetRoute, null);
        }

        @NotNull
        public final Builder enableSetRoute(boolean enableSetRoute) {
            this.enableSetRoute = enableSetRoute;
            return this;
        }

        @NotNull
        public final Builder filePath(@Nullable String filePath) {
            this.filePath = filePath;
            return this;
        }

        @NotNull
        public final Builder replayHistoryMapper(@NotNull ReplayHistoryMapper replayHistoryMapper) {
            Intrinsics.j(replayHistoryMapper, "replayHistoryMapper");
            this.replayHistoryMapper = replayHistoryMapper;
            return this;
        }
    }

    public /* synthetic */ ReplayHistorySessionOptions(String str, ReplayHistoryMapper replayHistoryMapper, boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, replayHistoryMapper, z6);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ReplayHistorySessionOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.replay.history.ReplayHistorySessionOptions");
        }
        ReplayHistorySessionOptions replayHistorySessionOptions = (ReplayHistorySessionOptions) other;
        return Intrinsics.e(this.filePath, replayHistorySessionOptions.filePath) && Intrinsics.e(this.replayHistoryMapper, replayHistorySessionOptions.replayHistoryMapper) && this.enableSetRoute == replayHistorySessionOptions.enableSetRoute;
    }

    public final boolean getEnableSetRoute() {
        return this.enableSetRoute;
    }

    @Nullable
    public final String getFilePath() {
        return this.filePath;
    }

    @NotNull
    public final ReplayHistoryMapper getReplayHistoryMapper() {
        return this.replayHistoryMapper;
    }

    public int hashCode() {
        String str = this.filePath;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.replayHistoryMapper.hashCode()) * 31) + Boolean.hashCode(this.enableSetRoute);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.filePath(getFilePath());
        builder.replayHistoryMapper(getReplayHistoryMapper());
        builder.enableSetRoute(getEnableSetRoute());
        return builder;
    }

    @NotNull
    public String toString() {
        return "ReplayHistorySessionOptions(filePath=" + ((Object) this.filePath) + ", replayHistoryMapper=" + this.replayHistoryMapper + ", enableSetRoute=" + this.enableSetRoute + ')';
    }

    private ReplayHistorySessionOptions(String str, ReplayHistoryMapper replayHistoryMapper, boolean z6) {
        this.filePath = str;
        this.replayHistoryMapper = replayHistoryMapper;
        this.enableSetRoute = z6;
    }
}
