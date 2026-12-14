package com.mapbox.navigation.navigator.internal;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.RefreshRouteResult;
import com.mapbox.navigator.RouteAlternative;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00040\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004H\n"}, d2 = {"<anonymous>", "", "continuation", "Lkotlin/coroutines/Continuation;", "Lcom/mapbox/bindgen/Expected;", "", "", "Lcom/mapbox/navigator/RouteAlternative;", "expected", "Lcom/mapbox/navigator/RefreshRouteResult;"}, k = 3, mv = {1, 5, 1}, xi = 48)
final class MapboxNativeNavigatorImpl$refreshRoute$callback$1 extends Lambda implements Function2<Continuation<? super Expected<String, List<? extends RouteAlternative>>>, Expected<String, RefreshRouteResult>, Unit> {
    final /* synthetic */ NavigationRoute $route;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxNativeNavigatorImpl$refreshRoute$callback$1(NavigationRoute navigationRoute) {
        super(2);
        this.$route = navigationRoute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final Unit m2061invoke$lambda0(NavigationRoute route, Continuation continuation, String error) {
        Intrinsics.j(route, "$route");
        Intrinsics.j(continuation, "$continuation");
        Intrinsics.j(error, "error");
        LoggerProviderKt.logE("Annotations update failed for route with ID '" + route.getId() + "'. Reason: " + error, MapboxNativeNavigatorImpl.LOG_CATEGORY);
        continuation.resumeWith(Result.b(ExpectedFactory.createError(error)));
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-2, reason: not valid java name */
    public static final Unit m2062invoke$lambda2(Continuation continuation, RefreshRouteResult refreshRouteResult) {
        Intrinsics.j(continuation, "$continuation");
        Intrinsics.j(refreshRouteResult, "refreshRouteResult");
        StringBuilder sb = new StringBuilder();
        sb.append("Annotations updated successfully for route with ID: '");
        sb.append(refreshRouteResult.getRoute().getRouteId());
        sb.append("'. Alternatives IDs: ");
        List<RouteAlternative> alternatives = refreshRouteResult.getAlternatives();
        Intrinsics.i(alternatives, "refreshRouteResult.alternatives");
        String strP0 = CollectionsKt___CollectionsKt.p0(alternatives, null, null, null, 0, null, new Function1<RouteAlternative, CharSequence>() { // from class: com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl$refreshRoute$callback$1$2$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(RouteAlternative routeAlternative) {
                return String.valueOf(routeAlternative.getId());
            }
        }, 31, null);
        if (StringsKt__StringsKt.c0(strP0)) {
            strP0 = "[no alternatives]";
        }
        sb.append(strP0);
        LoggerProviderKt.logD(sb.toString(), MapboxNativeNavigatorImpl.LOG_CATEGORY);
        continuation.resumeWith(Result.b(ExpectedFactory.createValue(refreshRouteResult.getAlternatives())));
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Continuation<? super Expected<String, List<RouteAlternative>>>) obj, (Expected<String, RefreshRouteResult>) obj2);
        return Unit.f48771a;
    }

    public final void invoke(@NotNull final Continuation<? super Expected<String, List<RouteAlternative>>> continuation, @NotNull Expected<String, RefreshRouteResult> expected) {
        Intrinsics.j(continuation, "continuation");
        Intrinsics.j(expected, "expected");
        final NavigationRoute navigationRoute = this.$route;
        expected.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.navigator.internal.a
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxNativeNavigatorImpl$refreshRoute$callback$1.m2061invoke$lambda0(navigationRoute, continuation, (String) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.navigator.internal.b
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxNativeNavigatorImpl$refreshRoute$callback$1.m2062invoke$lambda2(continuation, (RefreshRouteResult) obj);
            }
        });
    }
}
