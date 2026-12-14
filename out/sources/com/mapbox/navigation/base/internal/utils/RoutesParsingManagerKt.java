package com.mapbox.navigation.base.internal.utils;

import com.mapbox.navigation.base.options.LongRoutesOptimisationOptions;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\u001a\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000*6\u0010\u0006\"\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¨\u0006\u000b"}, d2 = {"LOG_TAG", "", "createRouteParsingManager", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "longRoutesOptimisationOptions", "Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions;", "PrepareForParsingAction", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RoutesParsingManagerKt {

    @NotNull
    private static final String LOG_TAG = "RouteParsingManager";

    @NotNull
    public static final RouteParsingManager createRouteParsingManager(@NotNull LongRoutesOptimisationOptions longRoutesOptimisationOptions) {
        Intrinsics.j(longRoutesOptimisationOptions, "longRoutesOptimisationOptions");
        if (Intrinsics.e(longRoutesOptimisationOptions, LongRoutesOptimisationOptions.NoOptimisations.INSTANCE)) {
            return new NotOptimisedRoutesParsingManager();
        }
        if (longRoutesOptimisationOptions instanceof LongRoutesOptimisationOptions.OptimiseNavigationForLongRoutes) {
            return new OptimisedRoutesParsingManager((LongRoutesOptimisationOptions.OptimiseNavigationForLongRoutes) longRoutesOptimisationOptions);
        }
        throw new NoWhenBranchMatchedException();
    }
}
