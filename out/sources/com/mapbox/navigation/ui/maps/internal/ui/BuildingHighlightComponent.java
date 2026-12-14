package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.Style;
import com.mapbox.navigation.base.internal.extensions.NavigationRouteExKt;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.building.api.MapboxBuildingsApi;
import com.mapbox.navigation.ui.maps.building.model.BuildingArrivalOptions;
import com.mapbox.navigation.ui.maps.building.model.BuildingValue;
import com.mapbox.navigation.ui.maps.building.view.MapboxBuildingView;
import com.mapbox.navigation.ui.maps.internal.extensions.MapboxBuildingsApiExtensionsKt;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\fH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/BuildingHighlightComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "map", "Lcom/mapbox/maps/MapboxMap;", "options", "Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;", "buildingsApi", "Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;", "buildingView", "Lcom/mapbox/navigation/ui/maps/building/view/MapboxBuildingView;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;Lcom/mapbox/navigation/ui/maps/building/view/MapboxBuildingView;)V", "logApiError", "", "e", "", "logNoBuildingsWarning", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "Lcom/mapbox/geojson/Point;", "onAttached", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "removeBuildingHighlight", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BuildingHighlightComponent extends UIComponent {

    @NotNull
    private static final Companion Companion;

    @Deprecated
    @Nullable
    private static final String LOG_TAG;

    @NotNull
    private MapboxBuildingView buildingView;

    @NotNull
    private MapboxBuildingsApi buildingsApi;

    @NotNull
    private MapboxMap map;

    @NotNull
    private BuildingArrivalOptions options;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/BuildingHighlightComponent$Companion;", "", "()V", "LOG_TAG", "", "getLOG_TAG", "()Ljava/lang/String;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String getLOG_TAG() {
            return BuildingHighlightComponent.LOG_TAG;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/mapbox/geojson/Point;", "", "Lcom/mapbox/maps/QueriedFeature;", "it"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$2", f = "BuildingHighlightComponent.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Point, Continuation<? super Pair<? extends Point, ? extends List<? extends QueriedFeature>>>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BuildingHighlightComponent.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull Point point, @Nullable Continuation<? super Pair<Point, ? extends List<QueriedFeature>>> continuation) {
            return ((AnonymousClass2) create(point, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Point point;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                Point point2 = (Point) this.L$0;
                MapboxBuildingsApi mapboxBuildingsApi = BuildingHighlightComponent.this.buildingsApi;
                this.L$0 = point2;
                this.label = 1;
                Object objQueryBuildingToHighlight = MapboxBuildingsApiExtensionsKt.queryBuildingToHighlight(mapboxBuildingsApi, point2, this);
                if (objQueryBuildingToHighlight == objC) {
                    return objC;
                }
                point = point2;
                obj = objQueryBuildingToHighlight;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                point = (Point) this.L$0;
                ResultKt.b(obj);
            }
            return TuplesKt.a(point, ((BuildingValue) obj).getBuildings());
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/coroutines/flow/f;", "Lkotlin/Pair;", "Lcom/mapbox/geojson/Point;", "", "Lcom/mapbox/maps/QueriedFeature;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/f;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$3", f = "BuildingHighlightComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<kotlinx.coroutines.flow.f, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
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
            BuildingHighlightComponent.this.logApiError((Throwable) this.L$0);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = BuildingHighlightComponent.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.f48771a);
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        LOG_TAG = Reflection.b(companion.getClass()).u();
    }

    public /* synthetic */ BuildingHighlightComponent(MapboxMap mapboxMap, BuildingArrivalOptions buildingArrivalOptions, MapboxBuildingsApi mapboxBuildingsApi, MapboxBuildingView mapboxBuildingView, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxMap, buildingArrivalOptions, (i7 & 4) != 0 ? new MapboxBuildingsApi(mapboxMap) : mapboxBuildingsApi, (i7 & 8) != 0 ? new MapboxBuildingView() : mapboxBuildingView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logApiError(Throwable e7) {
        LoggerProviderKt.logE(Intrinsics.s("Error querying MapboxBuildingsApi: ", e7.getLocalizedMessage()), LOG_TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logNoBuildingsWarning(Point destination) {
        LoggerProviderKt.logW(Intrinsics.s("No buildings found to highlight at destination: ", destination), LOG_TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeBuildingHighlight() {
        Style style = this.map.getStyle();
        if (style == null) {
            return;
        }
        this.buildingView.removeBuildingHighlight(style, this.options);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        final kotlinx.coroutines.flow.e eVarFlowOnFinalDestinationArrival = MapboxNavigationExtensions.flowOnFinalDestinationArrival(mapboxNavigation);
        kotlinx.coroutines.flow.e eVarE = kotlinx.coroutines.flow.g.e(kotlinx.coroutines.flow.g.x(new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$mapNotNull$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$mapNotNull$1$2", f = "BuildingHighlightComponent.kt", i = {}, l = {138}, m = "emit", n = {}, s = {})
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
                        Point destination = NavigationRouteExKt.getDestination(((RouteProgress) obj).getNavigationRoute());
                        if (destination != null) {
                            anonymousClass1.label = 1;
                            if (fVar.emit(destination, anonymousClass1) == objC) {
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
                Object objCollect = eVarFlowOnFinalDestinationArrival.collect(new AnonymousClass2(fVar), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
            }
        }, new AnonymousClass2(null)), new AnonymousClass3(null));
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f48964b;
        kotlinx.coroutines.l.d(getCoroutineScope(), emptyCoroutineContext, null, new BuildingHighlightComponent$onAttached$$inlined$observe$default$1(eVarE, null, this), 2, null);
        kotlinx.coroutines.l.d(getCoroutineScope(), emptyCoroutineContext, null, new BuildingHighlightComponent$onAttached$$inlined$observe$default$2(MapboxNavigationExtensions.flowOnNextRouteLegStart(mapboxNavigation), null, this), 2, null);
        final kotlinx.coroutines.flow.e eVarFlowRoutesUpdated = MapboxNavigationExtensions.flowRoutesUpdated(mapboxNavigation);
        kotlinx.coroutines.l.d(getCoroutineScope(), emptyCoroutineContext, null, new BuildingHighlightComponent$onAttached$$inlined$observe$default$3(new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$filter$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$filter$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.BuildingHighlightComponent$onAttached$$inlined$filter$1$2", f = "BuildingHighlightComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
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
        }, null, this), 2, null);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        this.buildingsApi.cancel();
        removeBuildingHighlight();
        Style style = this.map.getStyle();
        if (style == null) {
            return;
        }
        this.buildingView.clear(style);
    }

    public BuildingHighlightComponent(@NotNull MapboxMap map, @NotNull BuildingArrivalOptions options, @NotNull MapboxBuildingsApi buildingsApi, @NotNull MapboxBuildingView buildingView) {
        Intrinsics.j(map, "map");
        Intrinsics.j(options, "options");
        Intrinsics.j(buildingsApi, "buildingsApi");
        Intrinsics.j(buildingView, "buildingView");
        this.map = map;
        this.options = options;
        this.buildingsApi = buildingsApi;
        this.buildingView = buildingView;
    }
}
