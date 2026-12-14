package com.carbit.map.sdk.ui.view.group;

import com.carbit.map.sdk.business.GroupObserver;
import com.carbit.map.sdk.utils.GroupUtil;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.ui.view.group.GroupFloatingView$initView$10$onResponse$1$2", f = "GroupFloatingView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class GroupFloatingView$initView$10$onResponse$1$2 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
    int label;

    GroupFloatingView$initView$10$onResponse$1$2(Continuation<? super GroupFloatingView$initView$10$onResponse$1$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GroupFloatingView$initView$10$onResponse$1$2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        Iterator<T> it = GroupUtil.INSTANCE.getGroupObservers().iterator();
        while (it.hasNext()) {
            ((GroupObserver) it.next()).onMembersChanged(null, false);
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((GroupFloatingView$initView$10$onResponse$1$2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
