package com.mapbox.navigation.ui.maps.camera.lifecycle;

import android.content.Context;
import com.mapbox.android.gestures.AndroidGesturesManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationCameraLifecycleProvider;", "", "()V", "getCustomGesturesManager", "Lcom/mapbox/android/gestures/AndroidGesturesManager;", "context", "Landroid/content/Context;", "onUpEventCallback", "Lkotlin/Function1;", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationCameraLifecycleProvider {

    @NotNull
    public static final NavigationCameraLifecycleProvider INSTANCE = new NavigationCameraLifecycleProvider();

    private NavigationCameraLifecycleProvider() {
    }

    @NotNull
    public final AndroidGesturesManager getCustomGesturesManager(@NotNull Context context, @NotNull Function1<? super AndroidGesturesManager, Unit> onUpEventCallback) {
        Intrinsics.j(context, "context");
        Intrinsics.j(onUpEventCallback, "onUpEventCallback");
        return new LocationGesturesManager(context, onUpEventCallback);
    }
}
