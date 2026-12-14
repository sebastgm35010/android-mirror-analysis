package com.carbit.map.sdk.business;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.business.NavigationPresenter$arrivalObserver$1$onFinalDestinationArrival$1", f = "NavigationPresenter.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
final class NavigationPresenter$arrivalObserver$1$onFinalDestinationArrival$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    NavigationPresenter$arrivalObserver$1$onFinalDestinationArrival$1(Continuation<? super NavigationPresenter$arrivalObserver$1$onFinalDestinationArrival$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NavigationPresenter$arrivalObserver$1$onFinalDestinationArrival$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            this.label = 1;
            if (x0.a(5000L, this) == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        NavigationPresenter.stopNavi$default(NavigationPresenter.INSTANCE, false, 1, null);
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((NavigationPresenter$arrivalObserver$1$onFinalDestinationArrival$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
