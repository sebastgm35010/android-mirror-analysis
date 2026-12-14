package com.mapbox.navigation.base.internal;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.base.utils.DecodeUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0018\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"clearCache", "", "Lcom/mapbox/navigation/base/utils/DecodeUtils;", "clearCacheExceptFor", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class DecodeUtilsExKt {
    public static final void clearCache(@NotNull DecodeUtils decodeUtils) {
        Intrinsics.j(decodeUtils, "<this>");
        DecodeUtils.clearCacheInternal$libnavigation_base_release();
    }

    public static final void clearCacheExceptFor(@NotNull DecodeUtils decodeUtils, @NotNull List<? extends DirectionsRoute> routes) {
        Intrinsics.j(decodeUtils, "<this>");
        Intrinsics.j(routes, "routes");
        DecodeUtils.clearCacheInternalExceptFor$libnavigation_base_release(routes);
    }
}
