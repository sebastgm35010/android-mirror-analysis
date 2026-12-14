package com.mapbox.navigation.ui.maneuver.api;

import com.mapbox.navigation.ui.maneuver.LaneIconProcessor;
import com.mapbox.navigation.ui.maneuver.model.LaneIcon;
import com.mapbox.navigation.ui.maneuver.model.LaneIconResources;
import com.mapbox.navigation.ui.maneuver.model.LaneIndicator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/api/MapboxLaneIconsApi;", "", "laneIconResources", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources;", "(Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources;)V", "laneIconProcessor", "Lcom/mapbox/navigation/ui/maneuver/LaneIconProcessor;", "(Lcom/mapbox/navigation/ui/maneuver/LaneIconProcessor;)V", "getTurnLane", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIcon;", "laneIndicator", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxLaneIconsApi {

    @NotNull
    private final LaneIconProcessor laneIconProcessor;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MapboxLaneIconsApi() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final LaneIcon getTurnLane(@NotNull LaneIndicator laneIndicator) {
        Intrinsics.j(laneIndicator, "laneIndicator");
        return this.laneIconProcessor.getLaneIcon(laneIndicator);
    }

    private MapboxLaneIconsApi(LaneIconProcessor laneIconProcessor) {
        this.laneIconProcessor = laneIconProcessor;
    }

    public /* synthetic */ MapboxLaneIconsApi(LaneIconResources laneIconResources, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new LaneIconResources.Builder().build() : laneIconResources);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxLaneIconsApi(@NotNull LaneIconResources laneIconResources) {
        this(new LaneIconProcessor(laneIconResources));
        Intrinsics.j(laneIconResources, "laneIconResources");
    }
}
