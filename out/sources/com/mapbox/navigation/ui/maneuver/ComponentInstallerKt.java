package com.mapbox.navigation.ui.maneuver;

import android.content.Context;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.base.installer.ComponentInstaller;
import com.mapbox.navigation.ui.base.installer.Installation;
import com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¨\u0006\n"}, d2 = {"maneuver", "Lcom/mapbox/navigation/ui/base/installer/Installation;", "Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;", "maneuverView", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverView;", "config", "Lkotlin/Function1;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverConfig;", "", "Lkotlin/ExtensionFunctionType;", "libnavui-maneuver_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ComponentInstallerKt {
    @ExperimentalPreviewMapboxNavigationAPI
    @NotNull
    public static final Installation maneuver(@NotNull ComponentInstaller componentInstaller, @NotNull MapboxManeuverView maneuverView, @NotNull Function1<? super ManeuverConfig, Unit> config) {
        Intrinsics.j(componentInstaller, "<this>");
        Intrinsics.j(maneuverView, "maneuverView");
        Intrinsics.j(config, "config");
        Context context = maneuverView.getContext();
        Intrinsics.i(context, "maneuverView.context");
        ManeuverConfig maneuverConfig = new ManeuverConfig(context);
        config.invoke(maneuverConfig);
        return componentInstaller.component(new ManeuverComponent(maneuverView, maneuverConfig.getUserId(), maneuverConfig.getStyleId(), maneuverConfig.getOptions(), maneuverConfig.getDistanceFormatterOptions(), null, null, 96, null));
    }

    public static /* synthetic */ Installation maneuver$default(ComponentInstaller componentInstaller, MapboxManeuverView mapboxManeuverView, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = new Function1<ManeuverConfig, Unit>() { // from class: com.mapbox.navigation.ui.maneuver.ComponentInstallerKt.maneuver.1
                public final void invoke(@NotNull ManeuverConfig maneuverConfig) {
                    Intrinsics.j(maneuverConfig, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((ManeuverConfig) obj2);
                    return Unit.f48771a;
                }
            };
        }
        return maneuver(componentInstaller, mapboxManeuverView, function1);
    }
}
