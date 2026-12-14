package com.mapbox.navigation.ui.base.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.flow.f;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"com/mapbox/navigation/ui/base/lifecycle/UIComponent$observe$1$invokeSuspend$$inlined$collect$1", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
public final class UIComponent$observe$1$invokeSuspend$$inlined$collect$1 implements f {
    final /* synthetic */ Function2 $action;

    public UIComponent$observe$1$invokeSuspend$$inlined$collect$1(Function2 function2) {
        this.$action = function2;
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object emit(T t6, @NotNull Continuation<? super Unit> continuation) {
        Object objInvoke = this.$action.invoke(t6, continuation);
        return objInvoke == kotlin.coroutines.intrinsics.a.c() ? objInvoke : Unit.f48771a;
    }

    @Nullable
    public Object emit$$forInline(Object obj, @NotNull Continuation continuation) {
        InlineMarker.c(4);
        new ContinuationImpl(continuation) { // from class: com.mapbox.navigation.ui.base.lifecycle.UIComponent$observe$1$invokeSuspend$$inlined$collect$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj2) {
                this.result = obj2;
                this.label |= Integer.MIN_VALUE;
                return UIComponent$observe$1$invokeSuspend$$inlined$collect$1.this.emit(null, this);
            }
        };
        InlineMarker.c(5);
        Function2 function2 = this.$action;
        InlineMarker.c(0);
        function2.invoke(obj, continuation);
        InlineMarker.c(1);
        return Unit.f48771a;
    }
}
