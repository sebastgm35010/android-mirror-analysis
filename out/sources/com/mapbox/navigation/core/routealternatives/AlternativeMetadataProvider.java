package com.mapbox.navigation.core.routealternatives;

import com.mapbox.navigation.base.route.NavigationRoute;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/AlternativeMetadataProvider;", "", "getMetadataFor", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AlternativeMetadataProvider {
    @Nullable
    AlternativeRouteMetadata getMetadataFor(@NotNull NavigationRoute navigationRoute);
}
