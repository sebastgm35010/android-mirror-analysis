package com.mapbox.navigation.core.trip;

import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.replay.history.ReplayHistorySessionOptions;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "options", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.mapbox.navigation.core.trip.MapboxTripStarter$observeStateFlow$1$3", f = "MapboxTripStarter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxTripStarter$observeStateFlow$1$3 extends SuspendLambda implements Function2<ReplayHistorySessionOptions, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapboxNavigation $mapboxNavigation;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MapboxTripStarter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxTripStarter$observeStateFlow$1$3(MapboxTripStarter mapboxTripStarter, MapboxNavigation mapboxNavigation, Continuation<? super MapboxTripStarter$observeStateFlow$1$3> continuation) {
        super(2, continuation);
        this.this$0 = mapboxTripStarter;
        this.$mapboxNavigation = mapboxNavigation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MapboxTripStarter$observeStateFlow$1$3 mapboxTripStarter$observeStateFlow$1$3 = new MapboxTripStarter$observeStateFlow$1$3(this.this$0, this.$mapboxNavigation, continuation);
        mapboxTripStarter$observeStateFlow$1$3.L$0 = obj;
        return mapboxTripStarter$observeStateFlow$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ReplayHistorySessionOptions replayHistorySessionOptions, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxTripStarter$observeStateFlow$1$3) create(replayHistorySessionOptions, continuation)).invokeSuspend(Unit.f48771a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        this.this$0.onReplayHistoryEnabled(this.$mapboxNavigation, (ReplayHistorySessionOptions) this.L$0);
        return Unit.f48771a;
    }
}
