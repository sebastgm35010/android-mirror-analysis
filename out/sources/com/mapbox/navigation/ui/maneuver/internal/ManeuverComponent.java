package com.mapbox.navigation.ui.maneuver.internal;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.formatter.MapboxDistanceFormatter;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.trip.session.TripSessionState;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi;
import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.ManeuverError;
import com.mapbox.navigation.ui.maneuver.model.ManeuverViewOptions;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverView;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverViewState;
import com.mapbox.navigation.ui.shield.model.RouteShieldCallback;
import com.mapbox.navigation.ui.utils.internal.Provider;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/internal/ManeuverComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "maneuverView", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverView;", "userId", "", "styleId", "options", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;", "formatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "contract", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/maneuver/internal/ManeuverComponentContract;", "maneuverApi", "Lcom/mapbox/navigation/ui/maneuver/api/MapboxManeuverApi;", "(Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverView;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;Lcom/mapbox/navigation/ui/utils/internal/Provider;Lcom/mapbox/navigation/ui/maneuver/api/MapboxManeuverApi;)V", "getContract", "()Lcom/mapbox/navigation/ui/utils/internal/Provider;", "getManeuverApi", "()Lcom/mapbox/navigation/ui/maneuver/api/MapboxManeuverApi;", "getManeuverView", "()Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverView;", "getOptions", "()Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;", "getStyleId", "()Ljava/lang/String;", "getUserId", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverComponent extends UIComponent {

    @Nullable
    private final Provider<ManeuverComponentContract> contract;

    @NotNull
    private final DistanceFormatterOptions formatterOptions;

    @NotNull
    private final MapboxManeuverApi maneuverApi;

    @NotNull
    private final MapboxManeuverView maneuverView;

    @NotNull
    private final ManeuverViewOptions options;

    @Nullable
    private final String styleId;

    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent$onAttached$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent$onAttached$1", f = "ManeuverComponent.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ManeuverComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                i0 maneuverViewState = ManeuverComponent.this.getManeuverView().getManeuverViewState();
                final ManeuverComponent maneuverComponent = ManeuverComponent.this;
                f fVar = new f() { // from class: com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent$onAttached$1$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(MapboxManeuverViewState mapboxManeuverViewState, @NotNull Continuation<? super Unit> continuation) {
                        ManeuverComponentContract maneuverComponentContract;
                        MapboxManeuverViewState mapboxManeuverViewState2 = mapboxManeuverViewState;
                        Provider<ManeuverComponentContract> contract = maneuverComponent.getContract();
                        Unit unit = null;
                        if (contract != null && (maneuverComponentContract = contract.get()) != null) {
                            maneuverComponentContract.onManeuverViewStateChanged(mapboxManeuverViewState2);
                            unit = Unit.f48771a;
                        }
                        return unit == kotlin.coroutines.intrinsics.a.c() ? unit : Unit.f48771a;
                    }
                };
                this.label = 1;
                if (maneuverViewState.collect(fVar, this) == objC) {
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

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent$onAttached$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent$onAttached$2", f = "ManeuverComponent.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ ManeuverComponent this$0;

        /* JADX INFO: renamed from: com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent$onAttached$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", MapExtensionsKt.ROUTES_SOURCE, "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "tripSessionState", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;"}, k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.mapbox.navigation.ui.maneuver.internal.ManeuverComponent$onAttached$2$1", f = "ManeuverComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function4<RoutesUpdatedResult, RouteProgress, TripSessionState, Continuation<? super Unit>, Object> {
            final /* synthetic */ MapboxNavigation $mapboxNavigation;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ Object L$2;
            int label;
            final /* synthetic */ ManeuverComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ManeuverComponent maneuverComponent, MapboxNavigation mapboxNavigation, Continuation<? super AnonymousClass1> continuation) {
                super(4, continuation);
                this.this$0 = maneuverComponent;
                this.$mapboxNavigation = mapboxNavigation;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: invokeSuspend$lambda-1, reason: not valid java name */
            public static final void m2086invokeSuspend$lambda1(final ManeuverComponent maneuverComponent, MapboxNavigation mapboxNavigation, List maneuvers) {
                MapboxManeuverApi maneuverApi = maneuverComponent.getManeuverApi();
                String userId = maneuverComponent.getUserId();
                String styleId = maneuverComponent.getStyleId();
                String accessToken = mapboxNavigation.getNavigationOptions().getAccessToken();
                Intrinsics.i(maneuvers, "maneuvers");
                maneuverApi.getRoadShields(userId, styleId, accessToken, maneuvers, new RouteShieldCallback() { // from class: com.mapbox.navigation.ui.maneuver.internal.a
                    @Override // com.mapbox.navigation.ui.shield.model.RouteShieldCallback
                    public final void onRoadShields(List list) {
                        ManeuverComponent.AnonymousClass2.AnonymousClass1.m2087invokeSuspend$lambda1$lambda0(maneuverComponent, list);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: invokeSuspend$lambda-1$lambda-0, reason: not valid java name */
            public static final void m2087invokeSuspend$lambda1$lambda0(ManeuverComponent maneuverComponent, List list) {
                maneuverComponent.getManeuverView().renderManeuverWith(list);
            }

            @Override // kotlin.jvm.functions.Function4
            @Nullable
            public final Object invoke(@NotNull RoutesUpdatedResult routesUpdatedResult, @NotNull RouteProgress routeProgress, @NotNull TripSessionState tripSessionState, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$mapboxNavigation, continuation);
                anonymousClass1.L$0 = routesUpdatedResult;
                anonymousClass1.L$1 = routeProgress;
                anonymousClass1.L$2 = tripSessionState;
                return anonymousClass1.invokeSuspend(Unit.f48771a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.c();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                RoutesUpdatedResult routesUpdatedResult = (RoutesUpdatedResult) this.L$0;
                RouteProgress routeProgress = (RouteProgress) this.L$1;
                TripSessionState tripSessionState = (TripSessionState) this.L$2;
                if ((!routesUpdatedResult.getNavigationRoutes().isEmpty()) && tripSessionState == TripSessionState.STARTED) {
                    Expected<ManeuverError, List<Maneuver>> maneuvers = this.this$0.getManeuverApi().getManeuvers(routeProgress);
                    this.this$0.getManeuverView().renderManeuvers(maneuvers);
                    final ManeuverComponent maneuverComponent = this.this$0;
                    final MapboxNavigation mapboxNavigation = this.$mapboxNavigation;
                    maneuvers.onValue(new Expected.Action() { // from class: com.mapbox.navigation.ui.maneuver.internal.b
                        @Override // com.mapbox.bindgen.Expected.Action
                        public final void run(Object obj2) {
                            ManeuverComponent.AnonymousClass2.AnonymousClass1.m2086invokeSuspend$lambda1(maneuverComponent, mapboxNavigation, (List) obj2);
                        }
                    });
                }
                return Unit.f48771a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MapboxNavigation mapboxNavigation, ManeuverComponent maneuverComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = maneuverComponent;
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
                e eVarK = g.k(MapboxNavigationExtensions.flowRoutesUpdated(this.$mapboxNavigation), MapboxNavigationExtensions.flowRouteProgress(this.$mapboxNavigation), MapboxNavigationExtensions.flowTripSessionState(this.$mapboxNavigation), new AnonymousClass1(this.this$0, this.$mapboxNavigation, null));
                this.label = 1;
                if (g.h(eVarK, this) == objC) {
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

    public /* synthetic */ ManeuverComponent(MapboxManeuverView mapboxManeuverView, String str, String str2, ManeuverViewOptions maneuverViewOptions, DistanceFormatterOptions distanceFormatterOptions, Provider provider, MapboxManeuverApi mapboxManeuverApi, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxManeuverView, str, str2, maneuverViewOptions, distanceFormatterOptions, (i7 & 32) != 0 ? null : provider, (i7 & 64) != 0 ? new MapboxManeuverApi(new MapboxDistanceFormatter(distanceFormatterOptions), null, null, 6, null) : mapboxManeuverApi);
    }

    @Nullable
    public final Provider<ManeuverComponentContract> getContract() {
        return this.contract;
    }

    @NotNull
    public final MapboxManeuverApi getManeuverApi() {
        return this.maneuverApi;
    }

    @NotNull
    public final MapboxManeuverView getManeuverView() {
        return this.maneuverView;
    }

    @NotNull
    public final ManeuverViewOptions getOptions() {
        return this.options;
    }

    @Nullable
    public final String getStyleId() {
        return this.styleId;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        ManeuverComponentContract maneuverComponentContract;
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        this.maneuverView.updateManeuverViewOptions(this.options);
        l.d(getCoroutineScope(), null, null, new AnonymousClass1(null), 3, null);
        Provider<ManeuverComponentContract> provider = this.contract;
        if (provider != null && (maneuverComponentContract = provider.get()) != null) {
            maneuverComponentContract.onManeuverViewVisibilityChanged(true);
        }
        l.d(getCoroutineScope(), null, null, new AnonymousClass2(mapboxNavigation, this, null), 3, null);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        ManeuverComponentContract maneuverComponentContract;
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        Provider<ManeuverComponentContract> provider = this.contract;
        if (provider == null || (maneuverComponentContract = provider.get()) == null) {
            return;
        }
        maneuverComponentContract.onManeuverViewVisibilityChanged(false);
    }

    public ManeuverComponent(@NotNull MapboxManeuverView maneuverView, @Nullable String str, @Nullable String str2, @NotNull ManeuverViewOptions options, @NotNull DistanceFormatterOptions formatterOptions, @Nullable Provider<ManeuverComponentContract> provider, @NotNull MapboxManeuverApi maneuverApi) {
        Intrinsics.j(maneuverView, "maneuverView");
        Intrinsics.j(options, "options");
        Intrinsics.j(formatterOptions, "formatterOptions");
        Intrinsics.j(maneuverApi, "maneuverApi");
        this.maneuverView = maneuverView;
        this.userId = str;
        this.styleId = str2;
        this.options = options;
        this.formatterOptions = formatterOptions;
        this.contract = provider;
        this.maneuverApi = maneuverApi;
    }
}
