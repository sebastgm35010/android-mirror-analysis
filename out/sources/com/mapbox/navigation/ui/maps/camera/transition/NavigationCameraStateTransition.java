package com.mapbox.navigation.ui.maps.camera.transition;

import android.animation.AnimatorSet;
import androidx.annotation.UiThread;
import com.mapbox.maps.CameraOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraStateTransition;", "", "transitionToFollowing", "Landroid/animation/AnimatorSet;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "transitionOptions", "Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraTransitionOptions;", "transitionToOverview", "updateFrameForFollowing", "updateFrameForOverview", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public interface NavigationCameraStateTransition {
    @NotNull
    AnimatorSet transitionToFollowing(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions);

    @NotNull
    AnimatorSet transitionToOverview(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions);

    @NotNull
    AnimatorSet updateFrameForFollowing(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions);

    @NotNull
    AnimatorSet updateFrameForOverview(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions);
}
