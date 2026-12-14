package com.mapbox.navigation.ui.maps.building.api;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.building.BuildingAction;
import com.mapbox.navigation.ui.maps.building.BuildingProcessor;
import com.mapbox.navigation.ui.maps.building.BuildingResult;
import com.mapbox.navigation.ui.maps.building.model.BuildingError;
import com.mapbox.navigation.ui.maps.building.model.BuildingValue;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u0014J(\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u0014J(\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u0014R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;", "", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "(Lcom/mapbox/maps/MapboxMap;)V", "processor", "Lcom/mapbox/navigation/ui/maps/building/BuildingProcessor;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/navigation/ui/maps/building/BuildingProcessor;)V", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainJobController", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController$delegate", "Lkotlin/Lazy;", "cancel", "", "queryBuildingOnFinalDestination", "progress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "callback", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/building/model/BuildingError;", "Lcom/mapbox/navigation/ui/maps/building/model/BuildingValue;", "queryBuildingOnWaypoint", "queryBuildingToHighlight", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxBuildingsApi {

    /* JADX INFO: renamed from: mainJobController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobController;

    @NotNull
    private final MapboxMap mapboxMap;

    @NotNull
    private final BuildingProcessor processor;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.building.api.MapboxBuildingsApi$queryBuildingToHighlight$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.building.api.MapboxBuildingsApi$queryBuildingToHighlight$1", f = "MapboxBuildingsApi.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BuildingAction.QueryBuilding $action;
        final /* synthetic */ MapboxNavigationConsumer<Expected<BuildingError, BuildingValue>> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BuildingAction.QueryBuilding queryBuilding, MapboxNavigationConsumer<Expected<BuildingError, BuildingValue>> mapboxNavigationConsumer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$action = queryBuilding;
            this.$callback = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxBuildingsApi.this.new AnonymousClass1(this.$action, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                BuildingProcessor buildingProcessor = MapboxBuildingsApi.this.processor;
                BuildingAction.QueryBuilding queryBuilding = this.$action;
                this.label = 1;
                obj = buildingProcessor.queryBuilding(queryBuilding, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            this.$callback.accept(((BuildingResult.QueriedBuildings) obj).getQueriedBuildings());
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public MapboxBuildingsApi(@NotNull MapboxMap mapboxMap, @NotNull BuildingProcessor processor) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(processor, "processor");
        this.mapboxMap = mapboxMap;
        this.processor = processor;
        this.mainJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.ui.maps.building.api.MapboxBuildingsApi$mainJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
            }
        });
    }

    private final JobControl getMainJobController() {
        return (JobControl) this.mainJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public final void cancel() {
        f2.f(getMainJobController().getJob(), null, 1, null);
    }

    public final void queryBuildingOnFinalDestination(@NotNull RouteProgress progress, @NotNull MapboxNavigationConsumer<Expected<BuildingError, BuildingValue>> callback) {
        Intrinsics.j(progress, "progress");
        Intrinsics.j(callback, "callback");
        Point point = this.processor.queryBuildingOnFinalDestination(new BuildingAction.QueryBuildingOnFinalDestination(progress)).getPoint();
        if ((point != null ? l.d(getMainJobController().getScope(), null, null, new MapboxBuildingsApi$queryBuildingOnFinalDestination$1$1(point, this, callback, null), 3, null) : null) == null) {
            Expected<BuildingError, BuildingValue> expectedCreateError = ExpectedFactory.createError(new BuildingError("final destination point inside " + progress + " is null"));
            Intrinsics.i(expectedCreateError, "createError(\n           …s is null\")\n            )");
            callback.accept(expectedCreateError);
        }
    }

    public final void queryBuildingOnWaypoint(@NotNull RouteProgress progress, @NotNull MapboxNavigationConsumer<Expected<BuildingError, BuildingValue>> callback) {
        Intrinsics.j(progress, "progress");
        Intrinsics.j(callback, "callback");
        Point point = this.processor.queryBuildingOnWaypoint(new BuildingAction.QueryBuildingOnWaypoint(progress)).getPoint();
        if ((point != null ? l.d(getMainJobController().getScope(), null, null, new MapboxBuildingsApi$queryBuildingOnWaypoint$1$1(point, this, callback, null), 3, null) : null) == null) {
            Expected<BuildingError, BuildingValue> expectedCreateError = ExpectedFactory.createError(new BuildingError("waypoint inside " + progress + " is null"));
            Intrinsics.i(expectedCreateError, "createError(\n           …s is null\")\n            )");
            callback.accept(expectedCreateError);
        }
    }

    public final void queryBuildingToHighlight(@NotNull Point point, @NotNull MapboxNavigationConsumer<Expected<BuildingError, BuildingValue>> callback) {
        Intrinsics.j(point, "point");
        Intrinsics.j(callback, "callback");
        l.d(getMainJobController().getScope(), null, null, new AnonymousClass1(new BuildingAction.QueryBuilding(point, this.mapboxMap), callback, null), 3, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxBuildingsApi(@NotNull MapboxMap mapboxMap) {
        this(mapboxMap, BuildingProcessor.INSTANCE);
        Intrinsics.j(mapboxMap, "mapboxMap");
    }
}
