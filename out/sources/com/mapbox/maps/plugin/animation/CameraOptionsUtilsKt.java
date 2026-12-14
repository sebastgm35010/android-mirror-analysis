package com.mapbox.maps.plugin.animation;

import com.mapbox.maps.CameraOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isEmpty", "", "Lcom/mapbox/maps/CameraOptions;", "(Lcom/mapbox/maps/CameraOptions;)Z", "plugin-animation_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CameraOptionsUtilsKt {
    public static final boolean isEmpty(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "<this>");
        return cameraOptions.getCenter() == null && cameraOptions.getPadding() == null && cameraOptions.getAnchor() == null && cameraOptions.getZoom() == null && cameraOptions.getBearing() == null && cameraOptions.getPitch() == null;
    }
}
