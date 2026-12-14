package com.mapbox.navigation.ui.utils.internal.extensions;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0004\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/i0;", "Lkotlinx/coroutines/n0;", "scope", "Lkotlinx/coroutines/flow/e0;", "started", "Lkotlin/Function1;", "selector", "slice", "(Lkotlinx/coroutines/flow/i0;Lkotlinx/coroutines/n0;Lkotlinx/coroutines/flow/e0;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/i0;", "libnavui-util_release"}, k = 2, mv = {1, 5, 1})
public final class StateFlowExKt {
    @NotNull
    public static final <T, R> i0 slice(@NotNull i0 i0Var, @NotNull n0 scope, @NotNull e0 started, @NotNull Function1<? super T, ? extends R> selector) {
        Intrinsics.j(i0Var, "<this>");
        Intrinsics.j(scope, "scope");
        Intrinsics.j(started, "started");
        Intrinsics.j(selector, "selector");
        return g.B(new StateFlowExKt$slice$$inlined$map$1(i0Var, selector), scope, started, selector.invoke(i0Var.getValue()));
    }

    public static /* synthetic */ i0 slice$default(i0 i0Var, n0 scope, e0 started, Function1 selector, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            started = e0.a.b(e0.f52868a, 0L, 0L, 3, null);
        }
        Intrinsics.j(i0Var, "<this>");
        Intrinsics.j(scope, "scope");
        Intrinsics.j(started, "started");
        Intrinsics.j(selector, "selector");
        return g.B(new StateFlowExKt$slice$$inlined$map$1(i0Var, selector), scope, started, selector.invoke(i0Var.getValue()));
    }
}
