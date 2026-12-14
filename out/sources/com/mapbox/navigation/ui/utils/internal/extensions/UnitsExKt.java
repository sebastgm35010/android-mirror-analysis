package com.mapbox.navigation.ui.utils.internal.extensions;

import android.content.Context;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0001¨\u0006\u0006"}, d2 = {"dipToPixel", "", "Landroid/content/Context;", "dip", "spToPixel", "sp", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class UnitsExKt {
    public static final float dipToPixel(@NotNull Context context, float f7) {
        Intrinsics.j(context, "<this>");
        return TypedValue.applyDimension(1, f7, context.getResources().getDisplayMetrics());
    }

    public static final float spToPixel(@NotNull Context context, float f7) {
        Intrinsics.j(context, "<this>");
        return TypedValue.applyDimension(2, f7, context.getResources().getDisplayMetrics());
    }
}
