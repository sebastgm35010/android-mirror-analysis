package com.mapbox.navigation.ui.base.lifecycle;

import androidx.annotation.CallSuper;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\u0006Jb\u0010\u0013\u001a\u00020\u0004\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\u000b\u001a\u00020\n23\b\u0004\u0010\u0012\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fH\u0084\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "onDetached", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/e;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", EasyDriveProp.VALUE, "Lkotlin/coroutines/Continuation;", "", "action", "observe", "(Lkotlinx/coroutines/flow/e;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "Lkotlinx/coroutines/n0;", "coroutineScope", "Lkotlinx/coroutines/n0;", "getCoroutineScope", "()Lkotlinx/coroutines/n0;", "setCoroutineScope", "(Lkotlinx/coroutines/n0;)V", "<init>", "()V", "libnavui-base_release"}, k = 1, mv = {1, 5, 1})
public class UIComponent implements MapboxNavigationObserver {
    public n0 coroutineScope;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.base.lifecycle.UIComponent$observe$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.base.lifecycle.UIComponent$observe$1", f = "UIComponent.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<T, Continuation<? super Unit>, Object> $action;
        final /* synthetic */ e $this_observe;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(e eVar, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_observe = eVar;
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_observe, this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                e eVar = this.$this_observe;
                UIComponent$observe$1$invokeSuspend$$inlined$collect$1 uIComponent$observe$1$invokeSuspend$$inlined$collect$1 = new UIComponent$observe$1$invokeSuspend$$inlined$collect$1(this.$action);
                this.label = 1;
                if (eVar.collect(uIComponent$observe$1$invokeSuspend$$inlined$collect$1, this) == objC) {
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
        public final Object invokeSuspend$$forInline(@NotNull Object obj) {
            e eVar = this.$this_observe;
            UIComponent$observe$1$invokeSuspend$$inlined$collect$1 uIComponent$observe$1$invokeSuspend$$inlined$collect$1 = new UIComponent$observe$1$invokeSuspend$$inlined$collect$1(this.$action);
            InlineMarker.c(0);
            eVar.collect(uIComponent$observe$1$invokeSuspend$$inlined$collect$1, this);
            InlineMarker.c(1);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static /* synthetic */ void observe$default(UIComponent uIComponent, e eVar, CoroutineContext coroutineContext, Function2 action, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observe");
        }
        if ((i7 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f48964b;
        }
        CoroutineContext context = coroutineContext;
        Intrinsics.j(eVar, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(action, "action");
        l.d(uIComponent.getCoroutineScope(), context, null, new AnonymousClass1(eVar, action, null), 2, null);
    }

    @NotNull
    public final n0 getCoroutineScope() {
        n0 n0Var = this.coroutineScope;
        if (n0Var != null) {
            return n0Var;
        }
        Intrinsics.B("coroutineScope");
        return null;
    }

    protected final <T> void observe(@NotNull e eVar, @NotNull CoroutineContext context, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.j(eVar, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(action, "action");
        l.d(getCoroutineScope(), context, null, new AnonymousClass1(eVar, action, null), 2, null);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    @CallSuper
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        setCoroutineScope(o0.a(x2.b(null, 1, null).plus(d1.c().p())));
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    @CallSuper
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        o0.d(getCoroutineScope(), null, 1, null);
    }

    public final void setCoroutineScope(@NotNull n0 n0Var) {
        Intrinsics.j(n0Var, "<set-?>");
        this.coroutineScope = n0Var;
    }
}
