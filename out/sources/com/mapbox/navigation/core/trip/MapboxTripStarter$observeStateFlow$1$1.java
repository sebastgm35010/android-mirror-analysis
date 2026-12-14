package com.mapbox.navigation.core.trip;

import com.mapbox.navigation.core.MapboxNavigation;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "granted", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.mapbox.navigation.core.trip.MapboxTripStarter$observeStateFlow$1$1", f = "MapboxTripStarter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxTripStarter$observeStateFlow$1$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapboxNavigation $mapboxNavigation;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ MapboxTripStarter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxTripStarter$observeStateFlow$1$1(MapboxTripStarter mapboxTripStarter, MapboxNavigation mapboxNavigation, Continuation<? super MapboxTripStarter$observeStateFlow$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mapboxTripStarter;
        this.$mapboxNavigation = mapboxNavigation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MapboxTripStarter$observeStateFlow$1$1 mapboxTripStarter$observeStateFlow$1$1 = new MapboxTripStarter$observeStateFlow$1$1(this.this$0, this.$mapboxNavigation, continuation);
        mapboxTripStarter$observeStateFlow$1$1.Z$0 = ((Boolean) obj).booleanValue();
        return mapboxTripStarter$observeStateFlow$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        this.this$0.onMapMatchingEnabled(this.$mapboxNavigation, this.Z$0);
        return Unit.f48771a;
    }

    @Nullable
    public final Object invoke(boolean z6, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxTripStarter$observeStateFlow$1$1) create(Boolean.valueOf(z6), continuation)).invokeSuspend(Unit.f48771a);
    }
}
