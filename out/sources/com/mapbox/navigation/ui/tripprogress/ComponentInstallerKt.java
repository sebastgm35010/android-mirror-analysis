package com.mapbox.navigation.ui.tripprogress;

import android.content.Context;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.base.installer.ComponentInstaller;
import com.mapbox.navigation.ui.base.installer.Installation;
import com.mapbox.navigation.ui.tripprogress.internal.ui.MapboxTripProgressComponentContract;
import com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponent;
import com.mapbox.navigation.ui.tripprogress.internal.ui.TripProgressComponentContract;
import com.mapbox.navigation.ui.tripprogress.view.MapboxTripProgressView;
import com.mapbox.navigation.ui.utils.internal.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¨\u0006\n"}, d2 = {"tripProgress", "Lcom/mapbox/navigation/ui/base/installer/Installation;", "Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;", "tripProgressView", "Lcom/mapbox/navigation/ui/tripprogress/view/MapboxTripProgressView;", "config", "Lkotlin/Function1;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressConfig;", "", "Lkotlin/ExtensionFunctionType;", "libnavui-tripprogress_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ComponentInstallerKt {
    @ExperimentalPreviewMapboxNavigationAPI
    @NotNull
    public static final Installation tripProgress(@NotNull ComponentInstaller componentInstaller, @NotNull MapboxTripProgressView tripProgressView, @NotNull Function1<? super TripProgressConfig, Unit> config) {
        Intrinsics.j(componentInstaller, "<this>");
        Intrinsics.j(tripProgressView, "tripProgressView");
        Intrinsics.j(config, "config");
        Context context = tripProgressView.getContext();
        Intrinsics.i(context, "tripProgressView.context");
        TripProgressConfig tripProgressConfig = new TripProgressConfig(context);
        config.invoke(tripProgressConfig);
        final MapboxTripProgressComponentContract mapboxTripProgressComponentContract = new MapboxTripProgressComponentContract(tripProgressConfig.getTripOverviewRoutes());
        return componentInstaller.component(new TripProgressComponent(tripProgressView, new Provider() { // from class: com.mapbox.navigation.ui.tripprogress.a
            @Override // com.mapbox.navigation.ui.utils.internal.Provider
            public final Object get() {
                return ComponentInstallerKt.m2270tripProgress$lambda0(mapboxTripProgressComponentContract);
            }
        }, tripProgressConfig.getTripProgressFormatter(), null, 8, null));
    }

    public static /* synthetic */ Installation tripProgress$default(ComponentInstaller componentInstaller, MapboxTripProgressView mapboxTripProgressView, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = new Function1<TripProgressConfig, Unit>() { // from class: com.mapbox.navigation.ui.tripprogress.ComponentInstallerKt.tripProgress.1
                public final void invoke(@NotNull TripProgressConfig tripProgressConfig) {
                    Intrinsics.j(tripProgressConfig, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((TripProgressConfig) obj2);
                    return Unit.f48771a;
                }
            };
        }
        return tripProgress(componentInstaller, mapboxTripProgressView, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tripProgress$lambda-0, reason: not valid java name */
    public static final TripProgressComponentContract m2270tripProgress$lambda0(MapboxTripProgressComponentContract contract) {
        Intrinsics.j(contract, "$contract");
        return contract;
    }
}
