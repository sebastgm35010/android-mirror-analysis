package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.utils.internal.Provider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RouteAlternativeComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", com.umeng.analytics.pro.f.M, "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RouteAlternativeContract;", "(Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "contractProvider", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteAlternativeComponent extends UIComponent {

    @NotNull
    private final Provider<RouteAlternativeContract> contractProvider;

    @Nullable
    private final Provider<RouteAlternativeContract> provider;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RouteAlternativeComponent$onAttached$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteAlternativeComponent$onAttached$1", f = "RouteAlternativeComponent.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ RouteAlternativeComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MapboxNavigation mapboxNavigation, RouteAlternativeComponent routeAlternativeComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = routeAlternativeComponent;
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
                kotlinx.coroutines.flow.e eVarFlowRouteAlternativeObserver = MapboxNavigationExtensions.flowRouteAlternativeObserver(this.$mapboxNavigation);
                final MapboxNavigation mapboxNavigation = this.$mapboxNavigation;
                final RouteAlternativeComponent routeAlternativeComponent = this.this$0;
                kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RouteAlternativeComponent$onAttached$1$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(Pair<? extends RouteProgress, ? extends List<? extends NavigationRoute>> pair, @NotNull Continuation<? super Unit> continuation) {
                        Unit unit;
                        Pair<? extends RouteProgress, ? extends List<? extends NavigationRoute>> pair2 = pair;
                        RouteProgress routeProgress = (RouteProgress) pair2.h();
                        List list = (List) pair2.i();
                        NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0(mapboxNavigation.getNavigationRoutes());
                        if (navigationRoute != null) {
                            boolean zE = Intrinsics.e(navigationRoute.getOrigin(), RouterOrigin.Offboard.INSTANCE);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                if (Intrinsics.e(((NavigationRoute) obj2).getOrigin(), RouterOrigin.Offboard.INSTANCE)) {
                                    arrayList.add(obj2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            if (zE || (!arrayList.isEmpty())) {
                                arrayList2.add(navigationRoute);
                                arrayList2.addAll(arrayList);
                            } else {
                                arrayList2.add(navigationRoute);
                                arrayList2.addAll(list);
                            }
                            RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
                            ((RouteAlternativeContract) routeAlternativeComponent.contractProvider.get()).onAlternativeRoutesUpdated(currentLegProgress == null ? 0 : currentLegProgress.getLegIndex(), mapboxNavigation, arrayList2);
                            unit = Unit.f48771a;
                        } else {
                            unit = null;
                        }
                        return unit == kotlin.coroutines.intrinsics.a.c() ? unit : Unit.f48771a;
                    }
                };
                this.label = 1;
                if (eVarFlowRouteAlternativeObserver.collect(fVar, this) == objC) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public RouteAlternativeComponent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: contractProvider$lambda-0, reason: not valid java name */
    public static final RouteAlternativeContract m2142contractProvider$lambda0() {
        return new MapboxRouteAlternativeComponentContract();
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        kotlinx.coroutines.l.d(getCoroutineScope(), null, null, new AnonymousClass1(mapboxNavigation, this, null), 3, null);
    }

    public /* synthetic */ RouteAlternativeComponent(Provider provider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : provider);
    }

    public RouteAlternativeComponent(@Nullable Provider<RouteAlternativeContract> provider) {
        this.provider = provider;
        this.contractProvider = provider == null ? new Provider() { // from class: com.mapbox.navigation.ui.maps.internal.ui.f
            @Override // com.mapbox.navigation.ui.utils.internal.Provider
            public final Object get() {
                return RouteAlternativeComponent.m2142contractProvider$lambda0();
            }
        } : provider;
    }
}
