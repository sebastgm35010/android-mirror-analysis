package com.mapbox.maps.plugin.animation;

import com.blankj.utilcode.constant.PermissionConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/plugin/animation/MapAnimationOwnerRegistry;", "", "()V", "COMPASS", "", "GESTURES", "INTERNAL", PermissionConstants.LOCATION, "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapAnimationOwnerRegistry {

    @NotNull
    public static final String COMPASS = "Maps-Compass";

    @NotNull
    public static final String GESTURES = "Maps-Gestures";

    @NotNull
    public static final MapAnimationOwnerRegistry INSTANCE = new MapAnimationOwnerRegistry();

    @NotNull
    public static final String INTERNAL = "Maps-CameraInternal";

    @NotNull
    public static final String LOCATION = "Maps-Location";

    private MapAnimationOwnerRegistry() {
    }
}
