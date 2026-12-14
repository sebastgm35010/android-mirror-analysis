package com.carbit.base.utils;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\u0007\u001a\u00020\b*\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f¢\u0006\u0002\u0010\r\"\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u000e"}, d2 = {"globalScale", "", "getGlobalScale", "()Ljava/lang/Float;", "setGlobalScale", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "autoSizeScale", "", "Landroid/view/View;", "customScale", "doNext", "Lkotlin/Function0;", "(Landroid/view/View;Ljava/lang/Float;Lkotlin/jvm/functions/Function0;)V", "mapbase_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewExtsKt {

    @Nullable
    private static Float globalScale;

    public static final void autoSizeScale(@NotNull final View view, @Nullable final Float f7, @Nullable final Function0<Unit> function0) {
        Intrinsics.j(view, "<this>");
        view.post(new Runnable() { // from class: com.carbit.base.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                ViewExtsKt.m29autoSizeScale$lambda0(f7, view, function0);
            }
        });
    }

    public static /* synthetic */ void autoSizeScale$default(View view, Float f7, Function0 function0, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = Float.valueOf(1.0f);
        }
        if ((i7 & 2) != 0) {
            function0 = null;
        }
        autoSizeScale(view, f7, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: autoSizeScale$lambda-0, reason: not valid java name */
    public static final void m29autoSizeScale$lambda0(Float f7, View this_autoSizeScale, Function0 function0) {
        Intrinsics.j(this_autoSizeScale, "$this_autoSizeScale");
        float fFloatValue = (f7 == null && (f7 = getGlobalScale()) == null) ? 1.0f : f7.floatValue();
        if (fFloatValue != 1.0f) {
            ViewGroup.LayoutParams layoutParams = this_autoSizeScale.getLayoutParams();
            layoutParams.width = ((int) (this_autoSizeScale.getWidth() * fFloatValue)) + 4;
            layoutParams.height = ((int) (this_autoSizeScale.getHeight() * fFloatValue)) + 4;
            this_autoSizeScale.setLayoutParams(layoutParams);
            float f8 = 1 / fFloatValue;
            this_autoSizeScale.setScaleX(f8);
            this_autoSizeScale.setScaleY(f8);
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Nullable
    public static final Float getGlobalScale() {
        return globalScale;
    }

    public static final void setGlobalScale(@Nullable Float f7) {
        globalScale = f7;
    }
}
