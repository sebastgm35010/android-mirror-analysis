package com.mapbox.navigation.core.internal.utils;

import com.mapbox.navigation.base.internal.route.InternalRouter;
import com.mapbox.navigation.base.route.Router;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"isInternalImplementation", "", "Lcom/mapbox/navigation/base/route/Router;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouterExKt {
    public static final boolean isInternalImplementation(@NotNull Router router) {
        Intrinsics.j(router, "<this>");
        return router instanceof InternalRouter;
    }
}
