package com.mapbox.navigation.ui.maps.camera.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSourceOptions;", "", "()V", "followingFrameOptions", "Lcom/mapbox/navigation/ui/maps/camera/data/FollowingFrameOptions;", "getFollowingFrameOptions", "()Lcom/mapbox/navigation/ui/maps/camera/data/FollowingFrameOptions;", "setFollowingFrameOptions", "(Lcom/mapbox/navigation/ui/maps/camera/data/FollowingFrameOptions;)V", "overviewFrameOptions", "Lcom/mapbox/navigation/ui/maps/camera/data/OverviewFrameOptions;", "getOverviewFrameOptions", "()Lcom/mapbox/navigation/ui/maps/camera/data/OverviewFrameOptions;", "setOverviewFrameOptions", "(Lcom/mapbox/navigation/ui/maps/camera/data/OverviewFrameOptions;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationViewportDataSourceOptions {

    @NotNull
    private FollowingFrameOptions followingFrameOptions = new FollowingFrameOptions();

    @NotNull
    private OverviewFrameOptions overviewFrameOptions = new OverviewFrameOptions();

    @NotNull
    public final FollowingFrameOptions getFollowingFrameOptions() {
        return this.followingFrameOptions;
    }

    @NotNull
    public final OverviewFrameOptions getOverviewFrameOptions() {
        return this.overviewFrameOptions;
    }

    public final void setFollowingFrameOptions(@NotNull FollowingFrameOptions followingFrameOptions) {
        Intrinsics.j(followingFrameOptions, "<set-?>");
        this.followingFrameOptions = followingFrameOptions;
    }

    public final void setOverviewFrameOptions(@NotNull OverviewFrameOptions overviewFrameOptions) {
        Intrinsics.j(overviewFrameOptions, "<set-?>");
        this.overviewFrameOptions = overviewFrameOptions;
    }
}
