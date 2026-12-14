package com.mapbox.navigation.ui.maps.camera.data;

import com.mapbox.maps.CameraOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/ViewportData;", "", "cameraForFollowing", "Lcom/mapbox/maps/CameraOptions;", "cameraForOverview", "(Lcom/mapbox/maps/CameraOptions;Lcom/mapbox/maps/CameraOptions;)V", "getCameraForFollowing", "()Lcom/mapbox/maps/CameraOptions;", "getCameraForOverview", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ViewportData {

    @NotNull
    private final CameraOptions cameraForFollowing;

    @NotNull
    private final CameraOptions cameraForOverview;

    public ViewportData(@NotNull CameraOptions cameraForFollowing, @NotNull CameraOptions cameraForOverview) {
        Intrinsics.j(cameraForFollowing, "cameraForFollowing");
        Intrinsics.j(cameraForOverview, "cameraForOverview");
        this.cameraForFollowing = cameraForFollowing;
        this.cameraForOverview = cameraForOverview;
    }

    public static /* synthetic */ ViewportData copy$default(ViewportData viewportData, CameraOptions cameraOptions, CameraOptions cameraOptions2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            cameraOptions = viewportData.cameraForFollowing;
        }
        if ((i7 & 2) != 0) {
            cameraOptions2 = viewportData.cameraForOverview;
        }
        return viewportData.copy(cameraOptions, cameraOptions2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CameraOptions getCameraForFollowing() {
        return this.cameraForFollowing;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CameraOptions getCameraForOverview() {
        return this.cameraForOverview;
    }

    @NotNull
    public final ViewportData copy(@NotNull CameraOptions cameraForFollowing, @NotNull CameraOptions cameraForOverview) {
        Intrinsics.j(cameraForFollowing, "cameraForFollowing");
        Intrinsics.j(cameraForOverview, "cameraForOverview");
        return new ViewportData(cameraForFollowing, cameraForOverview);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewportData)) {
            return false;
        }
        ViewportData viewportData = (ViewportData) other;
        return Intrinsics.e(this.cameraForFollowing, viewportData.cameraForFollowing) && Intrinsics.e(this.cameraForOverview, viewportData.cameraForOverview);
    }

    @NotNull
    public final CameraOptions getCameraForFollowing() {
        return this.cameraForFollowing;
    }

    @NotNull
    public final CameraOptions getCameraForOverview() {
        return this.cameraForOverview;
    }

    public int hashCode() {
        return (this.cameraForFollowing.hashCode() * 31) + this.cameraForOverview.hashCode();
    }

    @NotNull
    public String toString() {
        return "ViewportData(cameraForFollowing=" + this.cameraForFollowing + ", cameraForOverview=" + this.cameraForOverview + ')';
    }
}
