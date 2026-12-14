package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.Style;
import com.mapbox.navigation.base.road.model.Road;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.roadname.view.MapboxRoadNameView;
import com.mapbox.navigation.ui.shield.api.MapboxRouteShieldApi;
import com.mapbox.navigation.ui.shield.model.RouteShieldCallback;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import com.mapbox.navigation.ui.utils.internal.Provider;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016JM\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u000f*\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\f\u0010\u001a\u001a\u00020\u001b*\u00020\u0014H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RoadNameComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "roadNameView", "Lcom/mapbox/navigation/ui/maps/roadname/view/MapboxRoadNameView;", "contractProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RoadNameComponentContract;", "routeShieldApi", "Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;", "(Lcom/mapbox/navigation/ui/maps/roadname/view/MapboxRoadNameView;Lcom/mapbox/navigation/ui/utils/internal/Provider;Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "getRouteShields", "", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "road", "Lcom/mapbox/navigation/base/road/model/Road;", "userId", "", "styleId", "accessToken", "(Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;Lcom/mapbox/navigation/base/road/model/Road;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isRoadNameAvailable", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadNameComponent extends UIComponent {

    @NotNull
    private final Provider<RoadNameComponentContract> contractProvider;

    @NotNull
    private final MapboxRoadNameView roadNameView;

    @NotNull
    private final MapboxRouteShieldApi routeShieldApi;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$onAttached$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/mapbox/maps/Style;", "Lcom/mapbox/navigation/base/road/model/Road;", "mapStyle", "roadInfo"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$onAttached$1", f = "RoadNameComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<Style, Road, Continuation<? super Pair<? extends Style, ? extends Road>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@Nullable Style style, @Nullable Road road, @Nullable Continuation<? super Pair<Style, Road>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = style;
            anonymousClass1.L$1 = road;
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
            return TuplesKt.a((Style) this.L$0, (Road) this.L$1);
        }
    }

    public /* synthetic */ RoadNameComponent(MapboxRoadNameView mapboxRoadNameView, Provider provider, MapboxRouteShieldApi mapboxRouteShieldApi, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxRoadNameView, provider, (i7 & 4) != 0 ? new MapboxRouteShieldApi() : mapboxRouteShieldApi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getRouteShields(final MapboxRouteShieldApi mapboxRouteShieldApi, Road road, String str, String str2, String str3, Continuation<? super List<? extends Expected<RouteShieldError, RouteShieldResult>>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxRouteShieldApi.getRouteShields(road, str, str2, str3, new RouteShieldCallback() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$getRouteShields$2$1
            @Override // com.mapbox.navigation.ui.shield.model.RouteShieldCallback
            public final void onRoadShields(@NotNull List<? extends Expected<RouteShieldError, RouteShieldResult>> result) {
                Intrinsics.j(result, "result");
                qVar.resumeWith(Result.b(result));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponent$getRouteShields$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxRouteShieldApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRoadNameAvailable(Road road) {
        return !road.getComponents().isEmpty();
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        RoadNameComponentContract roadNameComponentContract = this.contractProvider.get();
        kotlinx.coroutines.flow.e eVarJ = kotlinx.coroutines.flow.g.j(roadNameComponentContract.getMapStyle(), roadNameComponentContract.getRoadInfo(), new AnonymousClass1(null));
        kotlinx.coroutines.l.d(getCoroutineScope(), EmptyCoroutineContext.f48964b, null, new RoadNameComponent$onAttached$$inlined$observe$default$1(eVarJ, null, this, mapboxNavigation), 2, null);
    }

    public RoadNameComponent(@NotNull MapboxRoadNameView roadNameView, @NotNull Provider<RoadNameComponentContract> contractProvider, @NotNull MapboxRouteShieldApi routeShieldApi) {
        Intrinsics.j(roadNameView, "roadNameView");
        Intrinsics.j(contractProvider, "contractProvider");
        Intrinsics.j(routeShieldApi, "routeShieldApi");
        this.roadNameView = roadNameView;
        this.contractProvider = contractProvider;
        this.routeShieldApi = routeShieldApi;
    }
}
