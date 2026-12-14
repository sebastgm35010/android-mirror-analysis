package com.mapbox.navigation.ui.maps.camera.lifecycle;

import android.animation.ValueAnimator;
import com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener;
import com.mapbox.maps.plugin.animation.CameraAnimatorType;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J4\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationBasicGesturesHandler;", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsLifecycleListener;", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "(Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;)V", "onAnimatorCancelling", "", "type", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "animator", "Landroid/animation/ValueAnimator;", "owner", "", "onAnimatorEnding", "onAnimatorInterrupting", "runningAnimator", "runningAnimatorOwner", "newAnimator", "newAnimatorOwner", "onAnimatorStarting", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationBasicGesturesHandler implements CameraAnimationsLifecycleListener {

    @NotNull
    private final NavigationCamera navigationCamera;

    public NavigationBasicGesturesHandler(@NotNull NavigationCamera navigationCamera) {
        Intrinsics.j(navigationCamera, "navigationCamera");
        this.navigationCamera = navigationCamera;
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorCancelling(@NotNull CameraAnimatorType type, @NotNull ValueAnimator animator, @Nullable String owner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(animator, "animator");
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorEnding(@NotNull CameraAnimatorType type, @NotNull ValueAnimator animator, @Nullable String owner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(animator, "animator");
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorInterrupting(@NotNull CameraAnimatorType type, @NotNull ValueAnimator runningAnimator, @Nullable String runningAnimatorOwner, @NotNull ValueAnimator newAnimator, @Nullable String newAnimatorOwner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(runningAnimator, "runningAnimator");
        Intrinsics.j(newAnimator, "newAnimator");
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorStarting(@NotNull CameraAnimatorType type, @NotNull ValueAnimator animator, @Nullable String owner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(animator, "animator");
        if (Intrinsics.e(owner, NavigationCamera.NAVIGATION_CAMERA_OWNER)) {
            return;
        }
        this.navigationCamera.requestNavigationCameraToIdle();
    }
}
