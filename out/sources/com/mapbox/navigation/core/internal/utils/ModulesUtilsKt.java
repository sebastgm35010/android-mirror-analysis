package com.mapbox.navigation.core.internal.utils;

import com.mapbox.common.module.provider.ModuleProviderArgument;
import com.mapbox.navigation.base.formatter.DistanceFormatter;
import com.mapbox.navigation.base.internal.trip.notification.TripNotificationInterceptorOwner;
import com.mapbox.navigation.base.internal.utils.RouteParsingManager;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.core.formatter.MapboxDistanceFormatter;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.RouterInterface;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"paramsProvider", "", "Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "moduleParams", "Lcom/mapbox/navigation/core/internal/utils/ModuleParams;", "(Lcom/mapbox/navigation/core/internal/utils/ModuleParams;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ModulesUtilsKt {
    @NotNull
    public static final ModuleProviderArgument[] paramsProvider(@NotNull ModuleParams moduleParams) {
        Intrinsics.j(moduleParams, "moduleParams");
        if (moduleParams instanceof ModuleParams.NavigationRouter) {
            ModuleParams.NavigationRouter navigationRouter = (ModuleParams.NavigationRouter) moduleParams;
            return new ModuleProviderArgument[]{new ModuleProviderArgument(String.class, navigationRouter.getAccessToken()), new ModuleProviderArgument(RouterInterface.class, navigationRouter.getNativeRouter()), new ModuleProviderArgument(ThreadController.class, navigationRouter.getThreadController()), new ModuleProviderArgument(RouteParsingManager.class, navigationRouter.getRouteParsingManager())};
        }
        if (!(moduleParams instanceof ModuleParams.NavigationTripNotification)) {
            throw new NoWhenBranchMatchedException();
        }
        ModuleParams.NavigationTripNotification navigationTripNotification = (ModuleParams.NavigationTripNotification) moduleParams;
        return new ModuleProviderArgument[]{new ModuleProviderArgument(NavigationOptions.class, navigationTripNotification.getNavigationOptions()), new ModuleProviderArgument(TripNotificationInterceptorOwner.class, navigationTripNotification.getTripNotificationInterceptorOwner()), new ModuleProviderArgument(DistanceFormatter.class, new MapboxDistanceFormatter(navigationTripNotification.getDistanceFormatterOptions()))};
    }
}
