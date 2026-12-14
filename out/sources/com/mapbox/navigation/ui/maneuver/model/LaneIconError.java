package com.mapbox.navigation.ui.maneuver.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LaneIconError;", "", "errorMessage", "", "laneIndicator", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "activeDirection", "(Ljava/lang/String;Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;Ljava/lang/String;)V", "getActiveDirection", "()Ljava/lang/String;", "getErrorMessage", "getLaneIndicator", "()Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaneIconError {

    @Nullable
    private final String activeDirection;

    @NotNull
    private final String errorMessage;

    @NotNull
    private final LaneIndicator laneIndicator;

    public LaneIconError(@NotNull String errorMessage, @NotNull LaneIndicator laneIndicator, @Nullable String str) {
        Intrinsics.j(errorMessage, "errorMessage");
        Intrinsics.j(laneIndicator, "laneIndicator");
        this.errorMessage = errorMessage;
        this.laneIndicator = laneIndicator;
        this.activeDirection = str;
    }

    @Nullable
    public final String getActiveDirection() {
        return this.activeDirection;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final LaneIndicator getLaneIndicator() {
        return this.laneIndicator;
    }
}
