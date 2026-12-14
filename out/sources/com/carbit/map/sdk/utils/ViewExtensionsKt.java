package com.carbit.map.sdk.utils;

import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"constrainPercentWidth", "", "Landroid/view/View;", "percent", "", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewExtensionsKt {
    public static final void constrainPercentWidth(@NotNull View view, float f7) {
        Intrinsics.j(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent instanceof ConstraintLayout) {
            ConstraintSet constraintSet = new ConstraintSet();
            ConstraintLayout constraintLayout = (ConstraintLayout) parent;
            constraintSet.clone(constraintLayout);
            constraintSet.constrainPercentWidth(view.getId(), f7);
            constraintSet.applyTo(constraintLayout);
        }
    }
}
