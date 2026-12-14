package com.carbit.map.sdk.ui.view;

import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"onBackPressed", "", "Landroid/widget/FrameLayout;", "keep", "", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CustomViewKt {
    public static final boolean onBackPressed(@NotNull FrameLayout frameLayout, int i7) {
        Intrinsics.j(frameLayout, "<this>");
        if (frameLayout.getChildCount() <= i7) {
            return true;
        }
        View view = (View) CollectionsKt___CollectionsKt.r0(SequencesKt___SequencesKt.I(ViewGroupKt.getChildren(frameLayout)));
        if (!(view instanceof CustomView)) {
            return true;
        }
        ((CustomView) view).onBackPressed();
        return false;
    }

    public static /* synthetic */ boolean onBackPressed$default(FrameLayout frameLayout, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = 0;
        }
        return onBackPressed(frameLayout, i7);
    }
}
