package com.mapbox.navigation.ui.maps.camera.state;

import androidx.annotation.UiThread;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraStateChangedObserver;", "", "onNavigationCameraStateChanged", "", "navigationCameraState", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface NavigationCameraStateChangedObserver {
    @UiThread
    void onNavigationCameraStateChanged(@NotNull NavigationCameraState navigationCameraState);
}
