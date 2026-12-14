package com.mapbox.navigation.core.trip.session.eh;

import com.mapbox.navigation.base.internal.factory.EHorizonFactory;
import com.mapbox.navigation.base.trip.model.eh.EHorizonPosition;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo;
import com.mapbox.navigator.ElectronicHorizonPosition;
import com.mapbox.navigator.RoadObjectDistance;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
@DebugMetadata(c = "com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1", f = "EHorizonSubscriptionManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<RoadObjectDistance> $distances;
    final /* synthetic */ ElectronicHorizonPosition $position;
    int label;
    final /* synthetic */ EHorizonSubscriptionManagerImpl this$0;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1$2", f = "EHorizonSubscriptionManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<EHorizonObserver, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<RoadObjectDistanceInfo> $eHorizonDistances;
        final /* synthetic */ EHorizonPosition $eHorizonPosition;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(EHorizonPosition eHorizonPosition, List<RoadObjectDistanceInfo> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$eHorizonPosition = eHorizonPosition;
            this.$eHorizonDistances = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$eHorizonPosition, this.$eHorizonDistances, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull EHorizonObserver eHorizonObserver, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(eHorizonObserver, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ((EHorizonObserver) this.L$0).onPositionUpdated(this.$eHorizonPosition, this.$eHorizonDistances);
            return Unit.f48771a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1(ElectronicHorizonPosition electronicHorizonPosition, List<RoadObjectDistance> list, EHorizonSubscriptionManagerImpl eHorizonSubscriptionManagerImpl, Continuation<? super EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1> continuation) {
        super(2, continuation);
        this.$position = electronicHorizonPosition;
        this.$distances = list;
        this.this$0 = eHorizonSubscriptionManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1(this.$position, this.$distances, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        EHorizonPosition eHorizonPositionBuildEHorizonPosition = EHorizonFactory.INSTANCE.buildEHorizonPosition(this.$position);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.$distances.iterator();
        while (it.hasNext()) {
            arrayList.add(EHorizonFactory.INSTANCE.buildRoadObjectDistance((RoadObjectDistance) it.next()));
        }
        this.this$0.currentPosition = eHorizonPositionBuildEHorizonPosition;
        this.this$0.currentDistances = arrayList;
        this.this$0.notifyAllObservers(new AnonymousClass2(eHorizonPositionBuildEHorizonPosition, arrayList, null));
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
