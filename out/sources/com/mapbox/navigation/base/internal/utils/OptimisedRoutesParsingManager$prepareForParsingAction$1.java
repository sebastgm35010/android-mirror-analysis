package com.mapbox.navigation.base.internal.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.mapbox.navigation.base.internal.utils.OptimisedRoutesParsingManager$prepareForParsingAction$1", f = "RoutesParsingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OptimisedRoutesParsingManager$prepareForParsingAction$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;

    OptimisedRoutesParsingManager$prepareForParsingAction$1(Continuation<? super OptimisedRoutesParsingManager$prepareForParsingAction$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new OptimisedRoutesParsingManager$prepareForParsingAction$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
        return ((OptimisedRoutesParsingManager$prepareForParsingAction$1) create(continuation)).invokeSuspend(Unit.f48771a);
    }
}
