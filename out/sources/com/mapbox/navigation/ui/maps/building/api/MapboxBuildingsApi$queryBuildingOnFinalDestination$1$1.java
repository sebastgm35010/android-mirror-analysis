package com.mapbox.navigation.ui.maps.building.api;

import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.building.BuildingAction;
import com.mapbox.navigation.ui.maps.building.BuildingProcessor;
import com.mapbox.navigation.ui.maps.building.BuildingResult;
import com.mapbox.navigation.ui.maps.building.model.BuildingError;
import com.mapbox.navigation.ui.maps.building.model.BuildingValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.building.api.MapboxBuildingsApi$queryBuildingOnFinalDestination$1$1", f = "MapboxBuildingsApi.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
final class MapboxBuildingsApi$queryBuildingOnFinalDestination$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapboxNavigationConsumer<Expected<BuildingError, BuildingValue>> $callback;
    final /* synthetic */ Point $point;
    int label;
    final /* synthetic */ MapboxBuildingsApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxBuildingsApi$queryBuildingOnFinalDestination$1$1(Point point, MapboxBuildingsApi mapboxBuildingsApi, MapboxNavigationConsumer<Expected<BuildingError, BuildingValue>> mapboxNavigationConsumer, Continuation<? super MapboxBuildingsApi$queryBuildingOnFinalDestination$1$1> continuation) {
        super(2, continuation);
        this.$point = point;
        this.this$0 = mapboxBuildingsApi;
        this.$callback = mapboxNavigationConsumer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxBuildingsApi$queryBuildingOnFinalDestination$1$1(this.$point, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            BuildingAction.QueryBuilding queryBuilding = new BuildingAction.QueryBuilding(this.$point, this.this$0.mapboxMap);
            BuildingProcessor buildingProcessor = this.this$0.processor;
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
        return ((MapboxBuildingsApi$queryBuildingOnFinalDestination$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
