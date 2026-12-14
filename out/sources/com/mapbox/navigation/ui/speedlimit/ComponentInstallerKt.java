package com.mapbox.navigation.ui.speedlimit;

import android.content.Context;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.base.installer.ComponentInstaller;
import com.mapbox.navigation.ui.base.installer.Installation;
import com.mapbox.navigation.ui.speedlimit.internal.SpeedInfoComponent;
import com.mapbox.navigation.ui.speedlimit.internal.SpeedLimitComponent;
import com.mapbox.navigation.ui.speedlimit.view.MapboxSpeedInfoView;
import com.mapbox.navigation.ui.speedlimit.view.MapboxSpeedLimitView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007\u001a/\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¨\u0006\u000e"}, d2 = {"speedInfo", "Lcom/mapbox/navigation/ui/base/installer/Installation;", "Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;", "speedInfoView", "Lcom/mapbox/navigation/ui/speedlimit/view/MapboxSpeedInfoView;", "config", "Lkotlin/Function1;", "Lcom/mapbox/navigation/ui/speedlimit/SpeedInfoConfig;", "", "Lkotlin/ExtensionFunctionType;", "speedLimit", "speedLimitView", "Lcom/mapbox/navigation/ui/speedlimit/view/MapboxSpeedLimitView;", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitConfig;", "libnavui-speedlimit_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ComponentInstallerKt {
    @ExperimentalPreviewMapboxNavigationAPI
    @NotNull
    public static final Installation speedInfo(@NotNull ComponentInstaller componentInstaller, @NotNull MapboxSpeedInfoView speedInfoView, @NotNull Function1<? super SpeedInfoConfig, Unit> config) {
        Intrinsics.j(componentInstaller, "<this>");
        Intrinsics.j(speedInfoView, "speedInfoView");
        Intrinsics.j(config, "config");
        Context context = speedInfoView.getContext();
        Intrinsics.i(context, "speedInfoView.context");
        SpeedInfoConfig speedInfoConfig = new SpeedInfoConfig(context);
        config.invoke(speedInfoConfig);
        return componentInstaller.component(new SpeedInfoComponent(speedInfoView, speedInfoConfig.getSpeedInfoOptions(), speedInfoConfig.getDistanceFormatterOptions(), null, null, 24, null));
    }

    public static /* synthetic */ Installation speedInfo$default(ComponentInstaller componentInstaller, MapboxSpeedInfoView mapboxSpeedInfoView, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = new Function1<SpeedInfoConfig, Unit>() { // from class: com.mapbox.navigation.ui.speedlimit.ComponentInstallerKt.speedInfo.1
                public final void invoke(@NotNull SpeedInfoConfig speedInfoConfig) {
                    Intrinsics.j(speedInfoConfig, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((SpeedInfoConfig) obj2);
                    return Unit.f48771a;
                }
            };
        }
        return speedInfo(componentInstaller, mapboxSpeedInfoView, function1);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    @NotNull
    public static final Installation speedLimit(@NotNull ComponentInstaller componentInstaller, @NotNull MapboxSpeedLimitView speedLimitView, @NotNull Function1<? super SpeedLimitConfig, Unit> config) {
        Intrinsics.j(componentInstaller, "<this>");
        Intrinsics.j(speedLimitView, "speedLimitView");
        Intrinsics.j(config, "config");
        SpeedLimitConfig speedLimitConfig = new SpeedLimitConfig();
        config.invoke(speedLimitConfig);
        return componentInstaller.component(new SpeedLimitComponent(speedLimitConfig.getStyle(), speedLimitConfig.getTextAppearance(), speedLimitView, null, 8, null));
    }

    public static /* synthetic */ Installation speedLimit$default(ComponentInstaller componentInstaller, MapboxSpeedLimitView mapboxSpeedLimitView, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = new Function1<SpeedLimitConfig, Unit>() { // from class: com.mapbox.navigation.ui.speedlimit.ComponentInstallerKt.speedLimit.1
                public final void invoke(@NotNull SpeedLimitConfig speedLimitConfig) {
                    Intrinsics.j(speedLimitConfig, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((SpeedLimitConfig) obj2);
                    return Unit.f48771a;
                }
            };
        }
        return speedLimit(componentInstaller, mapboxSpeedLimitView, function1);
    }
}
