package com.mapbox.navigation.ui.base.lifecycle;

import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n*\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/ui/base/lifecycle/UICoordinator;", "Landroid/view/ViewGroup;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "onDetached", "Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/ui/base/lifecycle/Binder;", "flowViewBinders", "(Lcom/mapbox/navigation/core/MapboxNavigation;)Lkotlinx/coroutines/flow/e;", "viewGroup", "Landroid/view/ViewGroup;", "attachedObserver", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lkotlinx/coroutines/n0;", "coroutineScope", "Lkotlinx/coroutines/n0;", "getCoroutineScope", "()Lkotlinx/coroutines/n0;", "setCoroutineScope", "(Lkotlinx/coroutines/n0;)V", "<init>", "(Landroid/view/ViewGroup;)V", "libnavui-base_release"}, k = 1, mv = {1, 5, 1})
public abstract class UICoordinator<T extends ViewGroup> implements MapboxNavigationObserver {

    @Nullable
    private MapboxNavigationObserver attachedObserver;
    public n0 coroutineScope;

    @NotNull
    private final T viewGroup;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.base.lifecycle.UICoordinator$onAttached$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/ViewGroup;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.base.lifecycle.UICoordinator$onAttached$1", f = "UICoordinator.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;
        final /* synthetic */ UICoordinator<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UICoordinator<T> uICoordinator, MapboxNavigation mapboxNavigation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = uICoordinator;
            this.$mapboxNavigation = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$mapboxNavigation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                e eVarFlowViewBinders = this.this$0.flowViewBinders(this.$mapboxNavigation);
                final UICoordinator<T> uICoordinator = this.this$0;
                final MapboxNavigation mapboxNavigation = this.$mapboxNavigation;
                f fVar = new f() { // from class: com.mapbox.navigation.ui.base.lifecycle.UICoordinator$onAttached$1$invokeSuspend$$inlined$collect$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(Binder<T> binder, @NotNull Continuation<? super Unit> continuation) {
                        Unit unit;
                        Binder<T> binder2 = binder;
                        MapboxNavigationObserver mapboxNavigationObserver = uICoordinator.attachedObserver;
                        if (mapboxNavigationObserver != null) {
                            mapboxNavigationObserver.onDetached(mapboxNavigation);
                        }
                        UICoordinator uICoordinator2 = uICoordinator;
                        uICoordinator2.attachedObserver = binder2.bind(uICoordinator2.viewGroup);
                        MapboxNavigationObserver mapboxNavigationObserver2 = uICoordinator.attachedObserver;
                        if (mapboxNavigationObserver2 == null) {
                            unit = null;
                        } else {
                            mapboxNavigationObserver2.onAttached(mapboxNavigation);
                            unit = Unit.f48771a;
                        }
                        return unit == kotlin.coroutines.intrinsics.a.c() ? unit : Unit.f48771a;
                    }
                };
                this.label = 1;
                if (eVarFlowViewBinders.collect(fVar, this) == objC) {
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

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public UICoordinator(@NotNull T viewGroup) {
        Intrinsics.j(viewGroup, "viewGroup");
        this.viewGroup = viewGroup;
    }

    @NotNull
    public abstract e flowViewBinders(@NotNull MapboxNavigation mapboxNavigation);

    @NotNull
    public final n0 getCoroutineScope() {
        n0 n0Var = this.coroutineScope;
        if (n0Var != null) {
            return n0Var;
        }
        Intrinsics.B("coroutineScope");
        return null;
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    @CallSuper
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        setCoroutineScope(o0.b());
        l.d(getCoroutineScope(), null, null, new AnonymousClass1(this, mapboxNavigation, null), 3, null);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    @CallSuper
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        o0.d(getCoroutineScope(), null, 1, null);
        MapboxNavigationObserver mapboxNavigationObserver = this.attachedObserver;
        if (mapboxNavigationObserver != null) {
            mapboxNavigationObserver.onDetached(mapboxNavigation);
        }
        this.attachedObserver = null;
    }

    public final void setCoroutineScope(@NotNull n0 n0Var) {
        Intrinsics.j(n0Var, "<set-?>");
        this.coroutineScope = n0Var;
    }
}
