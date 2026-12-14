package com.mapbox.navigation.ui.maps.internal.ui;

import android.util.Log;
import com.mapbox.android.gestures.Utils;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import com.mapbox.maps.plugin.gestures.GesturesUtils;
import com.mapbox.maps.plugin.gestures.OnMapClickListener;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentUtils;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener;
import com.mapbox.navigation.base.internal.extensions.RouteProgressExKt;
import com.mapbox.navigation.base.internal.trip.model.RouteIndices;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.internal.RouteProgressData;
import com.mapbox.navigation.core.internal.RoutesProgressData;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.routealternatives.AlternativeRouteMetadata;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.route.line.MapboxRouteLineApiExtensions;
import com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi;
import com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView;
import com.mapbox.navigation.ui.maps.route.line.model.ClosestRouteValue;
import com.mapbox.navigation.ui.maps.route.line.model.MapboxRouteLineOptions;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineError;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineUpdateValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteNotFound;
import com.mapbox.navigation.ui.maps.route.line.model.RouteSetValue;
import com.mapbox.navigation.ui.utils.internal.Provider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.n0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.apache.ftpserver.ftplet.FtpReply;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RouteLineComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "mapPlugins", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "options", "Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "routeLineApi", "Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;", "routeLineView", "Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineView;", "contractProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RouteLineComponentContract;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineView;Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "currentRoutesProgressData", "Lcom/mapbox/navigation/core/internal/RoutesProgressData;", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onMapClickListener", "Lcom/mapbox/maps/plugin/gestures/OnMapClickListener;", "onPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "routeClickPadding", "", "onAttached", "", "onDetached", "selectRoute", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineComponent extends UIComponent {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String TAG = RouteLineComponent.class.getSimpleName();

    @NotNull
    private final Provider<RouteLineComponentContract> contractProvider;

    @Nullable
    private RoutesProgressData currentRoutesProgressData;

    @NotNull
    private final MapPluginProviderDelegate mapPlugins;

    @NotNull
    private final MapboxMap mapboxMap;

    @Nullable
    private MapboxNavigation mapboxNavigation;

    @NotNull
    private final OnMapClickListener onMapClickListener;

    @NotNull
    private final OnIndicatorPositionChangedListener onPositionChangedListener;

    @NotNull
    private final MapboxRouteLineOptions options;
    private final float routeClickPadding;

    @NotNull
    private final MapboxRouteLineApi routeLineApi;

    @NotNull
    private final MapboxRouteLineView routeLineView;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RouteLineComponent$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$2", f = "RouteLineComponent.kt", i = {}, l = {FtpReply.REPLY_221_CLOSING_CONTROL_CONNECTION}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ RouteLineComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MapboxNavigation mapboxNavigation, RouteLineComponent routeLineComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = routeLineComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$mapboxNavigation, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                kotlinx.coroutines.flow.e eVarFlowRouteProgress = MapboxNavigationExtensions.flowRouteProgress(this.$mapboxNavigation);
                final RouteLineComponent routeLineComponent = this.this$0;
                kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$2$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(RouteProgress routeProgress, @NotNull Continuation<? super Unit> continuation) {
                        RoutesProgressData routesProgressData;
                        RouteProgress routeProgress2 = routeProgress;
                        Unit unit = null;
                        if (routeProgress2.getCurrentState() == RouteProgressState.TRACKING) {
                            RouteLineComponent routeLineComponent2 = routeLineComponent;
                            RouteLegProgress currentLegProgress = routeProgress2.getCurrentLegProgress();
                            if (currentLegProgress == null) {
                                routesProgressData = null;
                            } else {
                                RouteProgressData routeProgressData = new RouteProgressData(currentLegProgress.getLegIndex(), routeProgress2.getCurrentRouteGeometryIndex(), Boxing.d(currentLegProgress.getGeometryIndex()));
                                Map<String, RouteIndices> mapInternalAlternativeRouteIndices = RouteProgressExKt.internalAlternativeRouteIndices(routeProgress2);
                                LinkedHashMap linkedHashMap = new LinkedHashMap(s.e(mapInternalAlternativeRouteIndices.size()));
                                Iterator<T> it = mapInternalAlternativeRouteIndices.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    linkedHashMap.put(entry.getKey(), new RouteProgressData(((RouteIndices) entry.getValue()).getLegIndex(), ((RouteIndices) entry.getValue()).getRouteGeometryIndex(), Boxing.d(((RouteIndices) entry.getValue()).getLegGeometryIndex())));
                                }
                                routesProgressData = new RoutesProgressData(routeProgressData, linkedHashMap);
                            }
                            routeLineComponent2.currentRoutesProgressData = routesProgressData;
                        }
                        final Style style = routeLineComponent.mapboxMap.getStyle();
                        if (style != null) {
                            MapboxRouteLineApi mapboxRouteLineApi = routeLineComponent.routeLineApi;
                            final RouteLineComponent routeLineComponent3 = routeLineComponent;
                            mapboxRouteLineApi.updateWithRouteProgress(routeProgress2, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$2$1$2$1
                                @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
                                public final void accept(@NotNull Expected<RouteLineError, RouteLineUpdateValue> result) {
                                    Intrinsics.j(result, "result");
                                    routeLineComponent3.routeLineView.renderRouteLineUpdate(style, result);
                                    Unit unit2 = Unit.f48771a;
                                    RouteLineError error = result.getError();
                                    if (error == null) {
                                        return;
                                    }
                                    Log.e(RouteLineComponent.TAG, error.getErrorMessage(), error.getThrowable());
                                }
                            });
                            unit = Unit.f48771a;
                        }
                        return unit == kotlin.coroutines.intrinsics.a.c() ? unit : Unit.f48771a;
                    }
                };
                this.label = 1;
                if (eVarFlowRouteProgress.collect(fVar, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3", f = "RouteLineComponent.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RouteLineComponent this$0;

        /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u00012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u00012\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "", "navigationRoutesPair", "previewRoutesPair"}, k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$1", f = "RouteLineComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<Pair<? extends List<? extends NavigationRoute>, ? extends Integer>, Pair<? extends List<? extends NavigationRoute>, ? extends Integer>, Continuation<? super Pair<? extends List<? extends NavigationRoute>, ? extends Integer>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.c();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Pair pair = (Pair) this.L$0;
                Pair pair2 = (Pair) this.L$1;
                if (!((Collection) pair.h()).isEmpty()) {
                    return pair;
                }
                Collection collection = (Collection) pair2.h();
                return (collection == null || collection.isEmpty()) ? TuplesKt.a(kotlin.collections.f.k(), Boxing.d(0)) : pair2;
            }

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull Pair<? extends List<NavigationRoute>, Integer> pair, @NotNull Pair<? extends List<NavigationRoute>, Integer> pair2, @Nullable Continuation<? super Pair<? extends List<NavigationRoute>, Integer>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = pair;
                anonymousClass1.L$1 = pair2;
                return anonymousClass1.invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(MapboxNavigation mapboxNavigation, RouteLineComponent routeLineComponent, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = routeLineComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$mapboxNavigation, this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                n0 n0Var = (n0) this.L$0;
                final kotlinx.coroutines.flow.e eVarA = kotlinx.coroutines.flow.g.A(MapboxNavigationExtensions.flowRoutesUpdated(this.$mapboxNavigation), new RouteLineComponent$onAttached$3$routesFlow$1(this.this$0, null));
                final MapboxNavigation mapboxNavigation = this.$mapboxNavigation;
                i0 i0VarB = kotlinx.coroutines.flow.g.B(new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
                    public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                        final /* synthetic */ MapboxNavigation $mapboxNavigation$inlined;
                        final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                        /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                        @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$1$2", f = "RouteLineComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(kotlinx.coroutines.flow.f fVar, MapboxNavigation mapboxNavigation) {
                            this.$this_unsafeFlow$inlined = fVar;
                            this.$mapboxNavigation$inlined = mapboxNavigation;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.f
                        @Nullable
                        public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i7 = anonymousClass1.label;
                                if ((i7 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i7 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object objC = kotlin.coroutines.intrinsics.a.c();
                            int i8 = anonymousClass1.label;
                            if (i8 == 0) {
                                ResultKt.b(obj2);
                                kotlinx.coroutines.flow.f fVar = this.$this_unsafeFlow$inlined;
                                Pair pairA = TuplesKt.a(((RoutesUpdatedResult) obj).getNavigationRoutes(), Boxing.d(this.$mapboxNavigation$inlined.currentLegIndex()));
                                anonymousClass1.label = 1;
                                if (fVar.emit(pairA, anonymousClass1) == objC) {
                                    return objC;
                                }
                            } else {
                                if (i8 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.f48771a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.e
                    @Nullable
                    public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
                        Object objCollect = eVarA.collect(new AnonymousClass2(fVar, mapboxNavigation), continuation);
                        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
                    }
                }, n0Var, e0.a.b(e0.f52868a, 0L, 0L, 3, null), TuplesKt.a(this.$mapboxNavigation.getNavigationRoutes(), Boxing.d(this.$mapboxNavigation.currentLegIndex())));
                final kotlinx.coroutines.flow.e routeInPreview = ((RouteLineComponentContract) this.this$0.contractProvider.get()).getRouteInPreview();
                kotlinx.coroutines.flow.e eVarJ = kotlinx.coroutines.flow.g.j(i0VarB, new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$2

                    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$2$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
                    public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                        final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                        /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$2$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                        @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$map$2$2", f = "RouteLineComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(kotlinx.coroutines.flow.f fVar) {
                            this.$this_unsafeFlow$inlined = fVar;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.f
                        @Nullable
                        public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i7 = anonymousClass1.label;
                                if ((i7 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i7 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object objC = kotlin.coroutines.intrinsics.a.c();
                            int i8 = anonymousClass1.label;
                            if (i8 == 0) {
                                ResultKt.b(obj2);
                                kotlinx.coroutines.flow.f fVar = this.$this_unsafeFlow$inlined;
                                Pair pairA = TuplesKt.a((List) obj, Boxing.d(0));
                                anonymousClass1.label = 1;
                                if (fVar.emit(pairA, anonymousClass1) == objC) {
                                    return objC;
                                }
                            } else {
                                if (i8 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.f48771a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.e
                    @Nullable
                    public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
                        Object objCollect = routeInPreview.collect(new AnonymousClass2(fVar), continuation);
                        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
                    }
                }, new AnonymousClass1(null));
                final RouteLineComponent routeLineComponent = this.this$0;
                final MapboxNavigation mapboxNavigation2 = this.$mapboxNavigation;
                kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(Pair<? extends List<? extends NavigationRoute>, ? extends Integer> pair, @NotNull Continuation<? super Unit> continuation) {
                        Pair<? extends List<? extends NavigationRoute>, ? extends Integer> pair2 = pair;
                        Object objH = pair2.h();
                        Intrinsics.g(objH);
                        List<NavigationRoute> list = (List) objH;
                        MapboxRouteLineApi mapboxRouteLineApi = routeLineComponent.routeLineApi;
                        int iIntValue = ((Number) pair2.i()).intValue();
                        List<AlternativeRouteMetadata> alternativeMetadataFor = mapboxNavigation2.getAlternativeMetadataFor(list);
                        final RouteLineComponent routeLineComponent2 = routeLineComponent;
                        mapboxRouteLineApi.setNavigationRoutes(list, iIntValue, alternativeMetadataFor, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$2$1
                            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
                            public final void accept(@NotNull Expected<RouteLineError, RouteSetValue> value) {
                                Intrinsics.j(value, "value");
                                Style style = routeLineComponent2.mapboxMap.getStyle();
                                if (style == null) {
                                    return;
                                }
                                routeLineComponent2.routeLineView.renderRouteDrawData(style, value);
                            }
                        });
                        return Unit.f48771a;
                    }
                };
                this.label = 1;
                if (eVarJ.collect(fVar, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$selectRoute$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$selectRoute$1", f = "RouteLineComponent.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        final /* synthetic */ Point $point;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Point point, MapboxNavigation mapboxNavigation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$point = point;
            this.$mapboxNavigation = mapboxNavigation;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
        public static final Unit m2147invokeSuspend$lambda0(RouteLineComponent routeLineComponent, Point point, RouteNotFound routeNotFound) {
            ((RouteLineComponentContract) routeLineComponent.contractProvider.get()).onMapClicked(point);
            return Unit.f48771a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-2, reason: not valid java name */
        public static final Unit m2148invokeSuspend$lambda2(RouteLineComponent routeLineComponent, MapboxNavigation mapboxNavigation, Point point, ClosestRouteValue closestRouteValue) {
            Map<String, RouteProgressData> alternatives;
            RouteProgressData routeProgressData;
            if (Intrinsics.e(closestRouteValue.getNavigationRoute(), routeLineComponent.routeLineApi.getPrimaryRoute())) {
                ((RouteLineComponentContract) routeLineComponent.contractProvider.get()).onMapClicked(point);
            } else {
                ArrayList arrayListG = kotlin.collections.f.g(closestRouteValue.getNavigationRoute());
                RoutesProgressData routesProgressData = routeLineComponent.currentRoutesProgressData;
                Integer numValueOf = null;
                if (routesProgressData != null && (alternatives = routesProgressData.getAlternatives()) != null && (routeProgressData = alternatives.get(closestRouteValue.getNavigationRoute().getId())) != null) {
                    numValueOf = Integer.valueOf(routeProgressData.getLegIndex());
                }
                for (Object obj : routeLineComponent.routeLineApi.getNavigationRoutes()) {
                    if (!Intrinsics.e((NavigationRoute) obj, closestRouteValue.getNavigationRoute())) {
                        arrayListG.add(obj);
                    }
                }
                ((RouteLineComponentContract) routeLineComponent.contractProvider.get()).setRoutes(mapboxNavigation, arrayListG, numValueOf);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RouteLineComponent.this.new AnonymousClass1(this.$point, this.$mapboxNavigation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                MapboxRouteLineApiExtensions mapboxRouteLineApiExtensions = MapboxRouteLineApiExtensions.INSTANCE;
                MapboxRouteLineApi mapboxRouteLineApi = RouteLineComponent.this.routeLineApi;
                Point point = this.$point;
                MapboxMap mapboxMap = RouteLineComponent.this.mapboxMap;
                float f7 = RouteLineComponent.this.routeClickPadding;
                this.label = 1;
                obj = mapboxRouteLineApiExtensions.findClosestRoute(mapboxRouteLineApi, point, mapboxMap, f7, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            final RouteLineComponent routeLineComponent = RouteLineComponent.this;
            final Point point2 = this.$point;
            Expected.Transformer transformer = new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.internal.ui.k
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return RouteLineComponent.AnonymousClass1.m2147invokeSuspend$lambda0(routeLineComponent, point2, (RouteNotFound) obj2);
                }
            };
            final RouteLineComponent routeLineComponent2 = RouteLineComponent.this;
            final MapboxNavigation mapboxNavigation = this.$mapboxNavigation;
            final Point point3 = this.$point;
            ((Expected) obj).fold(transformer, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.internal.ui.l
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return RouteLineComponent.AnonymousClass1.m2148invokeSuspend$lambda2(routeLineComponent2, mapboxNavigation, point3, (ClosestRouteValue) obj2);
                }
            });
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public /* synthetic */ RouteLineComponent(MapboxMap mapboxMap, MapPluginProviderDelegate mapPluginProviderDelegate, MapboxRouteLineOptions mapboxRouteLineOptions, MapboxRouteLineApi mapboxRouteLineApi, MapboxRouteLineView mapboxRouteLineView, Provider provider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxMap, mapPluginProviderDelegate, mapboxRouteLineOptions, (i7 & 8) != 0 ? new MapboxRouteLineApi(mapboxRouteLineOptions) : mapboxRouteLineApi, (i7 & 16) != 0 ? new MapboxRouteLineView(mapboxRouteLineOptions) : mapboxRouteLineView, (i7 & 32) != 0 ? null : provider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final RouteLineComponentContract m2143_init_$lambda0() {
        return new MapboxRouteLineComponentContract();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onAttached$lambda-5, reason: not valid java name */
    public static final void m2144onAttached$lambda5(RouteLineComponent this$0, Style it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.routeLineView.initializeLayers(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMapClickListener$lambda-2, reason: not valid java name */
    public static final boolean m2145onMapClickListener$lambda2(RouteLineComponent this$0, Point point) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(point, "point");
        MapboxNavigation mapboxNavigation = this$0.mapboxNavigation;
        if (mapboxNavigation == null) {
            return false;
        }
        this$0.selectRoute(mapboxNavigation, point);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onPositionChangedListener$lambda-4, reason: not valid java name */
    public static final void m2146onPositionChangedListener$lambda4(RouteLineComponent this$0, Point point) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(point, "point");
        Expected<RouteLineError, RouteLineUpdateValue> expectedUpdateTraveledRouteLine = this$0.routeLineApi.updateTraveledRouteLine(point);
        Style style = this$0.mapboxMap.getStyle();
        if (style == null) {
            return;
        }
        this$0.routeLineView.renderRouteLineUpdate(style, expectedUpdateTraveledRouteLine);
    }

    private final void selectRoute(MapboxNavigation mapboxNavigation, Point point) {
        kotlinx.coroutines.l.d(getCoroutineScope(), null, null, new AnonymousClass1(point, mapboxNavigation, null), 3, null);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        this.mapboxNavigation = mapboxNavigation;
        GesturesUtils.getGestures(this.mapPlugins).addOnMapClickListener(this.onMapClickListener);
        LocationComponentUtils.getLocationComponent(this.mapPlugins).addOnIndicatorPositionChangedListener(this.onPositionChangedListener);
        this.mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.mapbox.navigation.ui.maps.internal.ui.g
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                RouteLineComponent.m2144onAttached$lambda5(this.f45373a, style);
            }
        });
        kotlinx.coroutines.l.d(getCoroutineScope(), null, null, new AnonymousClass2(mapboxNavigation, this, null), 3, null);
        kotlinx.coroutines.l.d(getCoroutineScope(), null, null, new AnonymousClass3(mapboxNavigation, this, null), 3, null);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        LocationComponentUtils.getLocationComponent(this.mapPlugins).removeOnIndicatorPositionChangedListener(this.onPositionChangedListener);
        this.routeLineApi.cancel();
        this.routeLineView.cancel();
        this.currentRoutesProgressData = null;
        this.mapboxNavigation = null;
    }

    public RouteLineComponent(@NotNull MapboxMap mapboxMap, @NotNull MapPluginProviderDelegate mapPlugins, @NotNull MapboxRouteLineOptions options, @NotNull MapboxRouteLineApi routeLineApi, @NotNull MapboxRouteLineView routeLineView, @Nullable Provider<RouteLineComponentContract> provider) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(mapPlugins, "mapPlugins");
        Intrinsics.j(options, "options");
        Intrinsics.j(routeLineApi, "routeLineApi");
        Intrinsics.j(routeLineView, "routeLineView");
        this.mapboxMap = mapboxMap;
        this.mapPlugins = mapPlugins;
        this.options = options;
        this.routeLineApi = routeLineApi;
        this.routeLineView = routeLineView;
        this.contractProvider = provider == null ? new Provider() { // from class: com.mapbox.navigation.ui.maps.internal.ui.h
            @Override // com.mapbox.navigation.ui.utils.internal.Provider
            public final Object get() {
                return RouteLineComponent.m2143_init_$lambda0();
            }
        } : provider;
        this.routeClickPadding = Utils.dpToPx(30.0f);
        this.onMapClickListener = new OnMapClickListener() { // from class: com.mapbox.navigation.ui.maps.internal.ui.i
            @Override // com.mapbox.maps.plugin.gestures.OnMapClickListener
            public final boolean onMapClick(Point point) {
                return RouteLineComponent.m2145onMapClickListener$lambda2(this.f45374b, point);
            }
        };
        this.onPositionChangedListener = new OnIndicatorPositionChangedListener() { // from class: com.mapbox.navigation.ui.maps.internal.ui.j
            @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener
            public final void onIndicatorPositionChanged(Point point) {
                RouteLineComponent.m2146onPositionChangedListener$lambda4(this.f45375a, point);
            }
        };
    }
}
