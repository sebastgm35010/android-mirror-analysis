package com.mapbox.search.ui.utils.extenstion;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mapbox.search.ui.utils.BottomSheetBehaviorCallbackAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a*\u0010\n\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u00022\u0014\b\u0004\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\rH\u0080\bø\u0001\u0000\u001a\u0010\u0010\u000e\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u0002H\u0000\u001a\u0010\u0010\u000f\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u0002H\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u0002H\u0000\"\u001c\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u001c\u0010\u0004\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u001c\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"isCollapsed", "", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z", "isExpanded", "isHidden", "bottomSheetBehaviorStateToString", "", "state", "", "addOnStateChangedCallback", "", "callback", "Lkotlin/Function1;", "collapse", "expand", "hide", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BottomSheetBehaviorKt {
    public static final void addOnStateChangedCallback(@NotNull BottomSheetBehavior<?> bottomSheetBehavior, @NotNull final Function1<? super Integer, Unit> callback) {
        Intrinsics.j(bottomSheetBehavior, "<this>");
        Intrinsics.j(callback, "callback");
        bottomSheetBehavior.addBottomSheetCallback(new BottomSheetBehaviorCallbackAdapter() { // from class: com.mapbox.search.ui.utils.extenstion.BottomSheetBehaviorKt.addOnStateChangedCallback.1
            @Override // com.mapbox.search.ui.utils.BottomSheetBehaviorCallbackAdapter, com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(@NotNull View bottomSheet, int newState) {
                Intrinsics.j(bottomSheet, "bottomSheet");
                callback.invoke(Integer.valueOf(newState));
            }
        });
    }

    @NotNull
    public static final String bottomSheetBehaviorStateToString(int i7) {
        switch (i7) {
            case 1:
                return "STATE_DRAGGING";
            case 2:
                return "STATE_SETTLING";
            case 3:
                return "STATE_EXPANDED";
            case 4:
                return "STATE_COLLAPSED";
            case 5:
                return "STATE_HIDDEN";
            case 6:
                return "STATE_HALF_EXPANDED";
            default:
                return Intrinsics.s("Unknown BottomSheetBehavior state: ", Integer.valueOf(i7));
        }
    }

    public static final void collapse(@NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        Intrinsics.j(bottomSheetBehavior, "<this>");
        bottomSheetBehavior.setState(4);
    }

    public static final void expand(@NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        Intrinsics.j(bottomSheetBehavior, "<this>");
        bottomSheetBehavior.setState(3);
    }

    public static final void hide(@NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        Intrinsics.j(bottomSheetBehavior, "<this>");
        bottomSheetBehavior.setState(5);
    }

    public static final boolean isCollapsed(@NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        Intrinsics.j(bottomSheetBehavior, "<this>");
        return bottomSheetBehavior.getState() == 4;
    }

    public static final boolean isExpanded(@NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        Intrinsics.j(bottomSheetBehavior, "<this>");
        return bottomSheetBehavior.getState() == 3;
    }

    public static final boolean isHidden(@NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        Intrinsics.j(bottomSheetBehavior, "<this>");
        return bottomSheetBehavior.getState() == 5;
    }
}
