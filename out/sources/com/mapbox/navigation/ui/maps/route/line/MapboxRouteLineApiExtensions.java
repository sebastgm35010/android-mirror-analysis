package com.mapbox.navigation.ui.maps.route.line;

import androidx.annotation.ColorInt;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.routealternatives.AlternativeRouteMetadata;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi;
import com.mapbox.navigation.ui.maps.route.line.model.ClosestRouteValue;
import com.mapbox.navigation.ui.maps.route.line.model.NavigationRouteLine;
import com.mapbox.navigation.ui.maps.route.line.model.NavigationRouteLineEx;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLine;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineClearValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineDynamicData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineError;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineUpdateValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteNotFound;
import com.mapbox.navigation.ui.maps.route.line.model.RouteSetValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t*\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ9\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\t*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J!\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ*\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u0006\u001a\u00020\u0007J,\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t2\b\b\u0001\u0010\u001b\u001a\u00020\u001cJ/\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!J7\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020\u001cH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010#JE\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J=\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010'J/\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020)0\u001fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!J7\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020)0\u001f2\u0006\u0010\"\u001a\u00020\u001cH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010#JE\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020)0\u001f2\u0006\u0010\"\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J=\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020)0\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010'J*\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u0006\u001a\u00020\u0007J,\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t2\b\b\u0001\u0010\u001b\u001a\u00020\u001cJ/\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\t*\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020,0\u001fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010!J)\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020.0\t*\u00020\f2\u0006\u0010/\u001a\u00020\u001cH\u0086@ø\u0001\u0000¢\u0006\u0002\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/MapboxRouteLineApiExtensions;", "", "()V", "replaceColorExpression", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineData;", "routeLineData", "expression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "clearRouteLine", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineError;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineClearValue;", "Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;", "(Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findClosestRoute", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteNotFound;", "Lcom/mapbox/navigation/ui/maps/route/line/model/ClosestRouteValue;", "target", "Lcom/mapbox/geojson/Point;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "padding", "", "(Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;Lcom/mapbox/geojson/Point;Lcom/mapbox/maps/MapboxMap;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRouteDrawData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteSetValue;", "setAlternativeTrafficColor", "color", "", "setNavigationRouteLines", "newRoutes", "", "Lcom/mapbox/navigation/ui/maps/route/line/model/NavigationRouteLine;", "(Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activeLegIndex", "(Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "alternativeRoutesMetadata", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "(Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;Ljava/util/List;ILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setNavigationRoutes", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "setPrimaryTrafficColor", "setRoutes", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLine;", "showRouteWithLegIndexHighlighted", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineUpdateValue;", "legIndex", "(Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRouteLineApiExtensions {

    @NotNull
    public static final MapboxRouteLineApiExtensions INSTANCE = new MapboxRouteLineApiExtensions();

    private MapboxRouteLineApiExtensions() {
    }

    private final RouteLineData replaceColorExpression(RouteLineData routeLineData, final Expression expression) {
        RouteLineDynamicData.MutableRouteLineDynamicData mutableValue = routeLineData.getDynamicData().toMutableValue();
        mutableValue.setTrafficExpressionProvider(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.g
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineApiExtensions.m2154replaceColorExpression$lambda19$lambda18(expression);
            }
        });
        RouteLineDynamicData immutableValue = mutableValue.toImmutableValue();
        RouteLineData.MutableRouteLineData mutableValue2 = routeLineData.toMutableValue();
        mutableValue2.setDynamicData(immutableValue);
        return mutableValue2.toImmutableValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: replaceColorExpression$lambda-19$lambda-18, reason: not valid java name */
    public static final Expression m2154replaceColorExpression$lambda19$lambda18(Expression expression) {
        Intrinsics.j(expression, "$expression");
        return expression;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setAlternativeTrafficColor$lambda-12, reason: not valid java name */
    public static final Expected m2155setAlternativeTrafficColor$lambda12(Expected this_setAlternativeTrafficColor, RouteLineError it) {
        Intrinsics.j(this_setAlternativeTrafficColor, "$this_setAlternativeTrafficColor");
        Intrinsics.j(it, "it");
        return this_setAlternativeTrafficColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setAlternativeTrafficColor$lambda-13, reason: not valid java name */
    public static final Expected m2156setAlternativeTrafficColor$lambda13(int i7, Expected this_setAlternativeTrafficColor, RouteSetValue it) {
        Intrinsics.j(this_setAlternativeTrafficColor, "$this_setAlternativeTrafficColor");
        Intrinsics.j(it, "it");
        return INSTANCE.setAlternativeTrafficColor((Expected<RouteLineError, RouteSetValue>) this_setAlternativeTrafficColor, MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(0.0d, i7, i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setAlternativeTrafficColor$lambda-14, reason: not valid java name */
    public static final Expected m2157setAlternativeTrafficColor$lambda14(Expected this_setAlternativeTrafficColor, RouteLineError it) {
        Intrinsics.j(this_setAlternativeTrafficColor, "$this_setAlternativeTrafficColor");
        Intrinsics.j(it, "it");
        return this_setAlternativeTrafficColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setAlternativeTrafficColor$lambda-17, reason: not valid java name */
    public static final Expected m2158setAlternativeTrafficColor$lambda17(Expression expression, RouteSetValue routeSetValue) {
        Intrinsics.j(expression, "$expression");
        Intrinsics.j(routeSetValue, "routeSetValue");
        RouteSetValue.MutableRouteSetValue mutableValue = routeSetValue.toMutableValue();
        List<RouteLineData> alternativeRouteLinesData = mutableValue.getAlternativeRouteLinesData();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(alternativeRouteLinesData, 10));
        Iterator<T> it = alternativeRouteLinesData.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.replaceColorExpression((RouteLineData) it.next(), expression));
        }
        mutableValue.setAlternativeRouteLinesData(arrayList);
        return ExpectedFactory.createValue(mutableValue.toImmutableValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPrimaryTrafficColor$lambda-11, reason: not valid java name */
    public static final Expected m2159setPrimaryTrafficColor$lambda11(Expression expression, RouteSetValue routeSetValue) {
        Intrinsics.j(expression, "$expression");
        Intrinsics.j(routeSetValue, "routeSetValue");
        RouteSetValue.MutableRouteSetValue mutableValue = routeSetValue.toMutableValue();
        mutableValue.setPrimaryRouteLineData(INSTANCE.replaceColorExpression(routeSetValue.getPrimaryRouteLineData(), expression));
        return ExpectedFactory.createValue(mutableValue.toImmutableValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPrimaryTrafficColor$lambda-7, reason: not valid java name */
    public static final Expected m2160setPrimaryTrafficColor$lambda7(Expected this_setPrimaryTrafficColor, RouteLineError it) {
        Intrinsics.j(this_setPrimaryTrafficColor, "$this_setPrimaryTrafficColor");
        Intrinsics.j(it, "it");
        return this_setPrimaryTrafficColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPrimaryTrafficColor$lambda-8, reason: not valid java name */
    public static final Expected m2161setPrimaryTrafficColor$lambda8(int i7, Expected this_setPrimaryTrafficColor, RouteSetValue it) {
        Intrinsics.j(this_setPrimaryTrafficColor, "$this_setPrimaryTrafficColor");
        Intrinsics.j(it, "it");
        return INSTANCE.setPrimaryTrafficColor((Expected<RouteLineError, RouteSetValue>) this_setPrimaryTrafficColor, MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(0.0d, i7, i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPrimaryTrafficColor$lambda-9, reason: not valid java name */
    public static final Expected m2162setPrimaryTrafficColor$lambda9(Expected this_setPrimaryTrafficColor, RouteLineError it) {
        Intrinsics.j(this_setPrimaryTrafficColor, "$this_setPrimaryTrafficColor");
        Intrinsics.j(it, "it");
        return this_setPrimaryTrafficColor;
    }

    @Nullable
    public final Object clearRouteLine(@NotNull final MapboxRouteLineApi mapboxRouteLineApi, @NotNull Continuation<? super Expected<RouteLineError, RouteLineClearValue>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteLineApi.clearRouteLine(new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$clearRouteLine$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<RouteLineError, RouteLineClearValue> value) {
                Intrinsics.j(value, "value");
                qVar.resumeWith(Result.b(value));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$clearRouteLine$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteLineApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Nullable
    public final Object findClosestRoute(@NotNull final MapboxRouteLineApi mapboxRouteLineApi, @NotNull Point point, @NotNull MapboxMap mapboxMap, float f7, @NotNull Continuation<? super Expected<RouteNotFound, ClosestRouteValue>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteLineApi.findClosestRoute(point, mapboxMap, f7, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$findClosestRoute$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<RouteNotFound, ClosestRouteValue> value) {
                Intrinsics.j(value, "value");
                qVar.resumeWith(Result.b(value));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$findClosestRoute$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteLineApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Nullable
    public final Object getRouteDrawData(@NotNull final MapboxRouteLineApi mapboxRouteLineApi, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteLineApi.getRouteDrawData(new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$getRouteDrawData$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<RouteLineError, RouteSetValue> value) {
                Intrinsics.j(value, "value");
                qVar.resumeWith(Result.b(value));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$getRouteDrawData$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteLineApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @NotNull
    public final Expected<RouteLineError, RouteSetValue> setAlternativeTrafficColor(@NotNull final Expected<RouteLineError, RouteSetValue> expected, @ColorInt final int i7) {
        Intrinsics.j(expected, "<this>");
        Object objFold = expected.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.c
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2155setAlternativeTrafficColor$lambda12(expected, (RouteLineError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.d
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2156setAlternativeTrafficColor$lambda13(i7, expected, (RouteSetValue) obj);
            }
        });
        Intrinsics.i(objFold, "this.fold({\n            …or(expression)\n        })");
        return (Expected) objFold;
    }

    @Nullable
    public final Object setNavigationRouteLines(@NotNull MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRouteLine> list, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        return setNavigationRouteLines(mapboxRouteLineApi, list, kotlin.collections.f.k(), continuation);
    }

    @Nullable
    public final Object setNavigationRoutes(@NotNull MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRoute> list, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        return setNavigationRoutes(mapboxRouteLineApi, list, kotlin.collections.f.k(), continuation);
    }

    @NotNull
    public final Expected<RouteLineError, RouteSetValue> setPrimaryTrafficColor(@NotNull final Expected<RouteLineError, RouteSetValue> expected, @ColorInt final int i7) {
        Intrinsics.j(expected, "<this>");
        Object objFold = expected.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.a
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2160setPrimaryTrafficColor$lambda7(expected, (RouteLineError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.b
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2161setPrimaryTrafficColor$lambda8(i7, expected, (RouteSetValue) obj);
            }
        });
        Intrinsics.i(objFold, "this.fold({\n            …or(expression)\n        })");
        return (Expected) objFold;
    }

    @Deprecated(message = "use #setNavigationRouteLines(List<NavigationRouteLine>) instead", replaceWith = @ReplaceWith(expression = "setNavigationRouteLines(newRoutes.toNavigationRouteLines(), consumer)", imports = {"com.mapbox.navigation.ui.maps.route.line.model.toNavigationRouteLines"}))
    @Nullable
    public final Object setRoutes(@NotNull final MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<RouteLine> list, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteLineApi.setNavigationRouteLines(NavigationRouteLineEx.toNavigationRouteLines(list), new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$setRoutes$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<RouteLineError, RouteSetValue> value) {
                Intrinsics.j(value, "value");
                qVar.resumeWith(Result.b(value));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$setRoutes$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteLineApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Nullable
    public final Object showRouteWithLegIndexHighlighted(@NotNull final MapboxRouteLineApi mapboxRouteLineApi, int i7, @NotNull Continuation<? super Expected<RouteLineError, RouteLineUpdateValue>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteLineApi.showRouteWithLegIndexHighlighted(i7, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$showRouteWithLegIndexHighlighted$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<RouteLineError, RouteLineUpdateValue> value) {
                Intrinsics.j(value, "value");
                qVar.resumeWith(Result.b(value));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$showRouteWithLegIndexHighlighted$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteLineApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @NotNull
    public final Expected<RouteLineError, RouteSetValue> setAlternativeTrafficColor(@NotNull final Expected<RouteLineError, RouteSetValue> expected, @NotNull final Expression expression) {
        Intrinsics.j(expected, "<this>");
        Intrinsics.j(expression, "expression");
        Object objFold = expected.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.h
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2157setAlternativeTrafficColor$lambda14(expected, (RouteLineError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.i
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2158setAlternativeTrafficColor$lambda17(expression, (RouteSetValue) obj);
            }
        });
        Intrinsics.i(objFold, "this.fold({\n            …(updatedValue)\n        })");
        return (Expected) objFold;
    }

    @Nullable
    public final Object setNavigationRoutes(@NotNull MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRoute> list, int i7, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        return setNavigationRoutes(mapboxRouteLineApi, list, i7, kotlin.collections.f.k(), continuation);
    }

    @NotNull
    public final Expected<RouteLineError, RouteSetValue> setPrimaryTrafficColor(@NotNull final Expected<RouteLineError, RouteSetValue> expected, @NotNull final Expression expression) {
        Intrinsics.j(expected, "<this>");
        Intrinsics.j(expression, "expression");
        Object objFold = expected.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.e
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2162setPrimaryTrafficColor$lambda9(expected, (RouteLineError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.f
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApiExtensions.m2159setPrimaryTrafficColor$lambda11(expression, (RouteSetValue) obj);
            }
        });
        Intrinsics.i(objFold, "this.fold({\n            …(updatedValue)\n        })");
        return (Expected) objFold;
    }

    @Nullable
    public final Object setNavigationRouteLines(@NotNull MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRouteLine> list, int i7, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        return setNavigationRouteLines(mapboxRouteLineApi, list, i7, kotlin.collections.f.k(), continuation);
    }

    @Nullable
    public final Object setNavigationRoutes(@NotNull MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRoute> list, @NotNull List<AlternativeRouteMetadata> list2, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        return setNavigationRoutes(mapboxRouteLineApi, list, 0, list2, continuation);
    }

    @Nullable
    public final Object setNavigationRouteLines(@NotNull MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRouteLine> list, @NotNull List<AlternativeRouteMetadata> list2, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        return setNavigationRouteLines(mapboxRouteLineApi, list, 0, list2, continuation);
    }

    @Nullable
    public final Object setNavigationRoutes(@NotNull final MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRoute> list, int i7, @NotNull List<AlternativeRouteMetadata> list2, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteLineApi.setNavigationRoutes(list, i7, list2, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$setNavigationRoutes$5$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<RouteLineError, RouteSetValue> value) {
                Intrinsics.j(value, "value");
                qVar.resumeWith(Result.b(value));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$setNavigationRoutes$5$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteLineApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Nullable
    public final Object setNavigationRouteLines(@NotNull final MapboxRouteLineApi mapboxRouteLineApi, @NotNull List<NavigationRouteLine> list, int i7, @NotNull List<AlternativeRouteMetadata> list2, @NotNull Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteLineApi.setNavigationRouteLines(list, i7, list2, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$setNavigationRouteLines$5$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<RouteLineError, RouteSetValue> value) {
                Intrinsics.j(value, "value");
                qVar.resumeWith(Result.b(value));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions$setNavigationRouteLines$5$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteLineApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
