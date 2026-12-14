package com.mapbox.navigation.core.trip.session;

import com.mapbox.navigator.FallbackVersionsObserver;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.core.trip.session.MapboxTripSession$nativeFallbackVersionsObserver$1$onFallbackVersionsFound$1", f = "MapboxTripSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxTripSession$nativeFallbackVersionsObserver$1$onFallbackVersionsFound$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $versions;
    int label;
    final /* synthetic */ MapboxTripSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxTripSession$nativeFallbackVersionsObserver$1$onFallbackVersionsFound$1(MapboxTripSession mapboxTripSession, List<String> list, Continuation<? super MapboxTripSession$nativeFallbackVersionsObserver$1$onFallbackVersionsFound$1> continuation) {
        super(2, continuation);
        this.this$0 = mapboxTripSession;
        this.$versions = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxTripSession$nativeFallbackVersionsObserver$1$onFallbackVersionsFound$1(this.this$0, this.$versions, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        CopyOnWriteArraySet copyOnWriteArraySet = this.this$0.fallbackVersionsObservers;
        List<String> list = this.$versions;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((FallbackVersionsObserver) it.next()).onFallbackVersionsFound(list);
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxTripSession$nativeFallbackVersionsObserver$1$onFallbackVersionsFound$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
