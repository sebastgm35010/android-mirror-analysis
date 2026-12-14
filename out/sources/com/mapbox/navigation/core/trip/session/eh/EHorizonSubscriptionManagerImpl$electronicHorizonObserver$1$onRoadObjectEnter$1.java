package com.mapbox.navigation.core.trip.session.eh;

import com.mapbox.navigation.base.internal.factory.EHorizonFactory;
import com.mapbox.navigator.RoadObjectEnterExitInfo;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1", f = "EHorizonSubscriptionManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1 extends SuspendLambda implements Function2<EHorizonObserver, Continuation<? super Unit>, Object> {
    final /* synthetic */ RoadObjectEnterExitInfo $roadObjectInfo;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1(RoadObjectEnterExitInfo roadObjectEnterExitInfo, Continuation<? super EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1> continuation) {
        super(2, continuation);
        this.$roadObjectInfo = roadObjectEnterExitInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1 eHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1 = new EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1(this.$roadObjectInfo, continuation);
        eHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1.L$0 = obj;
        return eHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull EHorizonObserver eHorizonObserver, @Nullable Continuation<? super Unit> continuation) {
        return ((EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1) create(eHorizonObserver, continuation)).invokeSuspend(Unit.f48771a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        ((EHorizonObserver) this.L$0).onRoadObjectEnter(EHorizonFactory.INSTANCE.buildRoadObjectEnterExitInfo(this.$roadObjectInfo));
        return Unit.f48771a;
    }
}
