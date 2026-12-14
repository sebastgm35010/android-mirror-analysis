package com.mapbox.navigation.core.trip;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.core.MapboxNavigation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/f;", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.core.trip.MapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1", f = "MapboxTripStarter.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
public final class MapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<f, MapboxTripStarterType, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapboxNavigation $mapboxNavigation$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ MapboxTripStarter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1(Continuation continuation, MapboxTripStarter mapboxTripStarter, MapboxNavigation mapboxNavigation) {
        super(3, continuation);
        this.this$0 = mapboxTripStarter;
        this.$mapboxNavigation$inlined = mapboxNavigation;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((f) obj, (MapboxTripStarterType) obj2, (Continuation<? super Unit>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        e eVarA;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            f fVar = (f) this.L$0;
            MapboxTripStarterType mapboxTripStarterType = (MapboxTripStarterType) this.L$1;
            if (Intrinsics.e(mapboxTripStarterType, MapboxTripStarterType.MapMatching.INSTANCE)) {
                eVarA = g.A(this.this$0.isLocationPermissionGranted, new MapboxTripStarter$observeStateFlow$1$1(this.this$0, this.$mapboxNavigation$inlined, null));
            } else if (Intrinsics.e(mapboxTripStarterType, MapboxTripStarterType.ReplayRoute.INSTANCE)) {
                eVarA = g.A(this.this$0.replayRouteSessionOptions, new MapboxTripStarter$observeStateFlow$1$2(this.this$0, this.$mapboxNavigation$inlined, null));
            } else {
                if (!Intrinsics.e(mapboxTripStarterType, MapboxTripStarterType.ReplayHistory.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                eVarA = g.A(this.this$0.replayHistorySession.getOptions(), new MapboxTripStarter$observeStateFlow$1$3(this.this$0, this.$mapboxNavigation$inlined, null));
            }
            this.label = 1;
            if (g.o(fVar, eVarA, this) == objC) {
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

    @Nullable
    public final Object invoke(@NotNull f fVar, MapboxTripStarterType mapboxTripStarterType, @Nullable Continuation<? super Unit> continuation) {
        MapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1 mapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1 = new MapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1(continuation, this.this$0, this.$mapboxNavigation$inlined);
        mapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1.L$0 = fVar;
        mapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1.L$1 = mapboxTripStarterType;
        return mapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1.invokeSuspend(Unit.f48771a);
    }
}
