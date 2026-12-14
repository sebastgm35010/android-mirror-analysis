package com.mapbox.navigation.ui.maps.internal.ui;

import c1.r;
import c1.t;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.observable.eventdata.MapLoadedEventData;
import com.mapbox.maps.plugin.delegates.listeners.OnMapLoadedListener;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\"\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/MapboxRoadNameComponentContract;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RoadNameComponentContract;", "Lcom/mapbox/maps/MapboxMap;", "Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/maps/Style;", "onMapStyleLoaded", "(Lcom/mapbox/maps/MapboxMap;)Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "map", "Lcom/mapbox/maps/MapboxMap;", "Lkotlinx/coroutines/flow/v;", "Lcom/mapbox/navigation/base/road/model/Road;", "_roadInfo", "Lkotlinx/coroutines/flow/v;", "Lkotlinx/coroutines/flow/i0;", "roadInfo", "Lkotlinx/coroutines/flow/i0;", "getRoadInfo", "()Lkotlinx/coroutines/flow/i0;", "_mapStyle", "mapStyle", "getMapStyle", "<init>", "(Lcom/mapbox/maps/MapboxMap;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxRoadNameComponentContract extends UIComponent implements RoadNameComponentContract {

    @NotNull
    private v _mapStyle;

    @NotNull
    private v _roadInfo;

    @NotNull
    private final MapboxMap map;

    @NotNull
    private final i0 mapStyle;

    @NotNull
    private final i0 roadInfo;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.MapboxRoadNameComponentContract$onMapStyleLoaded$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/maps/Style;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.MapboxRoadNameComponentContract$onMapStyleLoaded$1", f = "RoadNameComponent.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxMap $this_onMapStyleLoaded;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MapboxMap mapboxMap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_onMapStyleLoaded = mapboxMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-1, reason: not valid java name */
        public static final void m2140invokeSuspend$lambda1(MapboxMap mapboxMap, t tVar, MapLoadedEventData mapLoadedEventData) {
            Style style = mapboxMap.getStyle();
            if (style == null) {
                return;
            }
            tVar.m(style);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onMapStyleLoaded, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final MapboxMap mapboxMap = this.$this_onMapStyleLoaded;
                final OnMapLoadedListener onMapLoadedListener = new OnMapLoadedListener() { // from class: com.mapbox.navigation.ui.maps.internal.ui.d
                    @Override // com.mapbox.maps.plugin.delegates.listeners.OnMapLoadedListener
                    public final void onMapLoaded(MapLoadedEventData mapLoadedEventData) {
                        MapboxRoadNameComponentContract.AnonymousClass1.m2140invokeSuspend$lambda1(mapboxMap, tVar, mapLoadedEventData);
                    }
                };
                this.$this_onMapStyleLoaded.addOnMapLoadedListener(onMapLoadedListener);
                final MapboxMap mapboxMap2 = this.$this_onMapStyleLoaded;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.ui.MapboxRoadNameComponentContract.onMapStyleLoaded.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2141invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2141invoke() {
                        mapboxMap2.removeOnMapLoadedListener(onMapLoadedListener);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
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
    }

    public MapboxRoadNameComponentContract(@NotNull MapboxMap map) {
        Intrinsics.j(map, "map");
        this.map = map;
        v vVarA = k0.a(null);
        this._roadInfo = vVarA;
        this.roadInfo = kotlinx.coroutines.flow.g.a(vVarA);
        v vVarA2 = k0.a(null);
        this._mapStyle = vVarA2;
        this.mapStyle = kotlinx.coroutines.flow.g.a(vVarA2);
    }

    private final kotlinx.coroutines.flow.e onMapStyleLoaded(MapboxMap mapboxMap) {
        return kotlinx.coroutines.flow.g.d(new AnonymousClass1(mapboxMap, null));
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponentContract
    @NotNull
    public i0 getMapStyle() {
        return this.mapStyle;
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.RoadNameComponentContract
    @NotNull
    public i0 getRoadInfo() {
        return this.roadInfo;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        kotlinx.coroutines.flow.e eVarFlowLocationMatcherResult = MapboxNavigationExtensions.flowLocationMatcherResult(mapboxNavigation);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f48964b;
        kotlinx.coroutines.l.d(getCoroutineScope(), emptyCoroutineContext, null, new MapboxRoadNameComponentContract$onAttached$$inlined$observe$default$1(eVarFlowLocationMatcherResult, null, this), 2, null);
        kotlinx.coroutines.l.d(getCoroutineScope(), emptyCoroutineContext, null, new MapboxRoadNameComponentContract$onAttached$$inlined$observe$default$2(onMapStyleLoaded(this.map), null, this), 2, null);
    }
}
