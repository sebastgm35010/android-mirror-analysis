package com.mapbox.navigation.core.preview;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigator.RoutesData;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/preview/RoutesDataParser;", "", "parse", "Lcom/mapbox/navigator/RoutesData;", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RoutesDataParser {
    @Nullable
    Object parse(@NotNull List<NavigationRoute> list, @NotNull Continuation<? super RoutesData> continuation);
}
