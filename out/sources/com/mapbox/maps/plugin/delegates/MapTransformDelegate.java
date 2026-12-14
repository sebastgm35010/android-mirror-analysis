package com.mapbox.maps.plugin.delegates;

import com.mapbox.maps.ConstrainMode;
import com.mapbox.maps.MapOptions;
import com.mapbox.maps.NorthOrientation;
import com.mapbox.maps.Size;
import com.mapbox.maps.ViewportMode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0007H&J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0007H&J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H&¨\u0006\u0016"}, d2 = {"Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "", "getMapOptions", "Lcom/mapbox/maps/MapOptions;", "getSize", "Lcom/mapbox/maps/Size;", "isGestureInProgress", "", "isUserAnimationInProgress", "setConstrainMode", "", "constrainMode", "Lcom/mapbox/maps/ConstrainMode;", "setGestureInProgress", "inProgress", "setNorthOrientation", "northOrientation", "Lcom/mapbox/maps/NorthOrientation;", "setUserAnimationInProgress", "setViewportMode", "viewportMode", "Lcom/mapbox/maps/ViewportMode;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapTransformDelegate {
    @NotNull
    MapOptions getMapOptions();

    @NotNull
    Size getSize();

    boolean isGestureInProgress();

    boolean isUserAnimationInProgress();

    void setConstrainMode(@NotNull ConstrainMode constrainMode);

    void setGestureInProgress(boolean inProgress);

    void setNorthOrientation(@NotNull NorthOrientation northOrientation);

    void setUserAnimationInProgress(boolean inProgress);

    void setViewportMode(@NotNull ViewportMode viewportMode);
}
