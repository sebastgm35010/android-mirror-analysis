package com.mapbox.navigation.utils.internal.android;

import android.view.View;
import android.view.ViewGroup;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\t\u001a\u00020\n*\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0002\b\u000eH\u0086\bø\u0001\u0000\"(\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006\"(\u0010\u0007\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\u0004\"\u0004\b\b\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {EasyDriveProp.VALUE, "", "isInvisible", "Landroid/view/View;", "(Landroid/view/View;)Z", "setInvisible", "(Landroid/view/View;Z)V", "isVisible", "setVisible", "updateLayoutParams", "", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Landroid/view/ViewGroup$LayoutParams;", "Lkotlin/ExtensionFunctionType;", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewExKt {
    public static final boolean isInvisible(@NotNull View view) {
        Intrinsics.j(view, "<this>");
        return view.getVisibility() == 4;
    }

    public static final boolean isVisible(@NotNull View view) {
        Intrinsics.j(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final void setInvisible(@NotNull View view, boolean z6) {
        Intrinsics.j(view, "<this>");
        view.setVisibility(z6 ? 4 : 0);
    }

    public static final void setVisible(@NotNull View view, boolean z6) {
        Intrinsics.j(view, "<this>");
        view.setVisibility(z6 ? 0 : 8);
    }

    public static final void updateLayoutParams(@NotNull View view, @NotNull Function1<? super ViewGroup.LayoutParams, Unit> block) {
        Intrinsics.j(view, "<this>");
        Intrinsics.j(block, "block");
        ViewGroup.LayoutParams params = view.getLayoutParams();
        Intrinsics.i(params, "params");
        block.invoke(params);
        view.setLayoutParams(params);
    }
}
