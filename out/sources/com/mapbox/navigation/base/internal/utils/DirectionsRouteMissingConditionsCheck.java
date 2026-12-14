package com.mapbox.navigation.base.internal.utils;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.f;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0016\u0010\r\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fH\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/DirectionsRouteMissingConditionsCheck;", "", "()V", "ERROR_MESSAGE_TEMPLATE", "", "getERROR_MESSAGE_TEMPLATE$libnavigation_base_release$annotations", "getERROR_MESSAGE_TEMPLATE$libnavigation_base_release", "()Ljava/lang/String;", "checkDirectionsRoute", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "checkDirectionsRoute$libnavigation_base_release", "provideErrorMessage", "crossingQueries", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DirectionsRouteMissingConditionsCheck {

    @NotNull
    public static final DirectionsRouteMissingConditionsCheck INSTANCE = new DirectionsRouteMissingConditionsCheck();

    @NotNull
    private static final String ERROR_MESSAGE_TEMPLATE = "DirectionsRoute doesn't contain enough data for turn by turn navigation. \n                The SDK must consume directly (without mappers) NavigationRoute.\n                See `MapboxNavigation#requestRoutes(RouteOptions, NavigationRouterCallback)` \n                and `NavigationRoute#create`). Params cannot be processed with DirectionsRoute: ";

    private DirectionsRouteMissingConditionsCheck() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getERROR_MESSAGE_TEMPLATE$libnavigation_base_release$annotations() {
    }

    private final String provideErrorMessage(List<String> crossingQueries) {
        return f.f(ERROR_MESSAGE_TEMPLATE + ' ' + CollectionsKt___CollectionsKt.p0(crossingQueries, ";", "[", "]", 0, null, new Function1<String, CharSequence>() { // from class: com.mapbox.navigation.base.internal.utils.DirectionsRouteMissingConditionsCheck.provideErrorMessage.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull String str) {
                Intrinsics.j(str, "str");
                return '(' + str + ')';
            }
        }, 24, null) + "\n        ");
    }

    public final void checkDirectionsRoute$libnavigation_base_release(@NotNull DirectionsRoute route) {
        URL url;
        Intrinsics.j(route, "route");
        RouteOptions routeOptions = route.routeOptions();
        HttpUrl httpUrl = null;
        if (routeOptions != null && (url = routeOptions.toUrl("")) != null) {
            httpUrl = HttpUrl.INSTANCE.get(url);
        }
        if (httpUrl == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : httpUrl.queryParameterNames()) {
            String str2 = QueriesProvider.INSTANCE.getExclusiveQueries$libnavigation_base_release().get(str);
            if (str2 != null) {
                String str3 = (String) CollectionsKt___CollectionsKt.i0(httpUrl.queryParameterValues(str));
                if (Intrinsics.e(str3, str2)) {
                    arrayList.add(str + '=' + ((Object) str3));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            throw new IllegalStateException(provideErrorMessage(arrayList));
        }
    }

    @NotNull
    public final String getERROR_MESSAGE_TEMPLATE$libnavigation_base_release() {
        return ERROR_MESSAGE_TEMPLATE;
    }
}
