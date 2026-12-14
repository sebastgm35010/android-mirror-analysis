package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.route.arrow.api.MapboxRouteArrowApi;
import com.mapbox.navigation.ui.maps.route.arrow.api.MapboxRouteArrowView;
import com.mapbox.navigation.ui.maps.route.arrow.model.InvalidPointError;
import com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions;
import com.mapbox.navigation.ui.maps.route.arrow.model.UpdateManeuverArrowValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RouteArrowComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "routeArrowOptions", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;", "routeArrowApi", "Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowApi;", "routeArrowView", "Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowView;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowApi;Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowView;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteArrowComponent extends UIComponent {

    @NotNull
    private final MapboxMap mapboxMap;

    @NotNull
    private final MapboxRouteArrowApi routeArrowApi;

    @NotNull
    private final RouteArrowOptions routeArrowOptions;

    @NotNull
    private final MapboxRouteArrowView routeArrowView;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$1", f = "RouteArrowComponent.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ RouteArrowComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MapboxNavigation mapboxNavigation, RouteArrowComponent routeArrowComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = routeArrowComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$mapboxNavigation, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                kotlinx.coroutines.flow.e eVarFlowRouteProgress = MapboxNavigationExtensions.flowRouteProgress(this.$mapboxNavigation);
                final RouteArrowComponent routeArrowComponent = this.this$0;
                kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$1$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(RouteProgress routeProgress, @NotNull Continuation<? super Unit> continuation) {
                        Unit unit;
                        Expected<InvalidPointError, UpdateManeuverArrowValue> expectedAddUpcomingManeuverArrow = routeArrowComponent.routeArrowApi.addUpcomingManeuverArrow(routeProgress);
                        Style style = routeArrowComponent.mapboxMap.getStyle();
                        if (style == null) {
                            unit = null;
                        } else {
                            routeArrowComponent.routeArrowView.renderManeuverUpdate(style, expectedAddUpcomingManeuverArrow);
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
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$2", f = "RouteArrowComponent.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ RouteArrowComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MapboxNavigation mapboxNavigation, RouteArrowComponent routeArrowComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = routeArrowComponent;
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
                final kotlinx.coroutines.flow.e eVarFlowRoutesUpdated = MapboxNavigationExtensions.flowRoutesUpdated(this.$mapboxNavigation);
                kotlinx.coroutines.flow.e eVar = new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$2$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
                    public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                        final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                        /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                        @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$2$invokeSuspend$$inlined$filter$1$2", f = "RouteArrowComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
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
                                if (((RoutesUpdatedResult) obj).getNavigationRoutes().isEmpty()) {
                                    anonymousClass1.label = 1;
                                    if (fVar.emit(obj, anonymousClass1) == objC) {
                                        return objC;
                                    }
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
                        Object objCollect = eVarFlowRoutesUpdated.collect(new AnonymousClass2(fVar), continuation);
                        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
                    }
                };
                final RouteArrowComponent routeArrowComponent = this.this$0;
                kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteArrowComponent$onAttached$2$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(RoutesUpdatedResult routesUpdatedResult, @NotNull Continuation<? super Unit> continuation) {
                        Unit unit;
                        Style style = routeArrowComponent.mapboxMap.getStyle();
                        if (style == null) {
                            unit = null;
                        } else {
                            routeArrowComponent.routeArrowView.render(style, routeArrowComponent.routeArrowApi.clearArrows());
                            unit = Unit.f48771a;
                        }
                        return unit == kotlin.coroutines.intrinsics.a.c() ? unit : Unit.f48771a;
                    }
                };
                this.label = 1;
                if (eVar.collect(fVar, this) == objC) {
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

    public /* synthetic */ RouteArrowComponent(MapboxMap mapboxMap, RouteArrowOptions routeArrowOptions, MapboxRouteArrowApi mapboxRouteArrowApi, MapboxRouteArrowView mapboxRouteArrowView, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxMap, routeArrowOptions, (i7 & 4) != 0 ? new MapboxRouteArrowApi() : mapboxRouteArrowApi, (i7 & 8) != 0 ? new MapboxRouteArrowView(routeArrowOptions) : mapboxRouteArrowView);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        kotlinx.coroutines.l.d(getCoroutineScope(), null, null, new AnonymousClass1(mapboxNavigation, this, null), 3, null);
        kotlinx.coroutines.l.d(getCoroutineScope(), null, null, new AnonymousClass2(mapboxNavigation, this, null), 3, null);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        Style style = this.mapboxMap.getStyle();
        if (style == null) {
            return;
        }
        this.routeArrowView.render(style, this.routeArrowApi.clearArrows());
    }

    public RouteArrowComponent(@NotNull MapboxMap mapboxMap, @NotNull RouteArrowOptions routeArrowOptions, @NotNull MapboxRouteArrowApi routeArrowApi, @NotNull MapboxRouteArrowView routeArrowView) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(routeArrowOptions, "routeArrowOptions");
        Intrinsics.j(routeArrowApi, "routeArrowApi");
        Intrinsics.j(routeArrowView, "routeArrowView");
        this.mapboxMap = mapboxMap;
        this.routeArrowOptions = routeArrowOptions;
        this.routeArrowApi = routeArrowApi;
        this.routeArrowView = routeArrowView;
    }
}
