package com.mapbox.search.ui.utils.extenstion;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Px;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a \u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0080\bø\u0001\u0000\u001a\f\u0010\t\u001a\u00020\u0006*\u00020\u0002H\u0000\u001a\u0016\u0010\n\u001a\u00020\u0006*\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u0001H\u0000\u001a\f\u0010\f\u001a\u00020\u0006*\u00020\u0002H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"verticalPaddings", "", "Landroid/view/View;", "getVerticalPaddings", "(Landroid/view/View;)I", "doOnWindowFocus", "", "action", "Lkotlin/Function0;", "hideKeyboard", "setMarginTop", "topMargin", "showKeyboard", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewKt {
    public static final void doOnWindowFocus(@NotNull final View view, @NotNull final Function0<Unit> action) {
        Intrinsics.j(view, "<this>");
        Intrinsics.j(action, "action");
        Context context = view.getContext();
        Intrinsics.i(context, "context");
        Activity activityUnwrapActivityOrNull = ContextKt.unwrapActivityOrNull(context);
        if (activityUnwrapActivityOrNull == null) {
            return;
        }
        if (activityUnwrapActivityOrNull.hasWindowFocus()) {
            action.invoke();
        } else {
            activityUnwrapActivityOrNull.getWindow().getDecorView().getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.mapbox.search.ui.utils.extenstion.ViewKt.doOnWindowFocus.1
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public void onWindowFocusChanged(boolean hasFocus) {
                    if (hasFocus) {
                        action.invoke();
                        view.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
                    }
                }
            });
        }
    }

    public static final int getVerticalPaddings(@NotNull View view) {
        Intrinsics.j(view, "<this>");
        return view.getPaddingTop() + view.getPaddingBottom();
    }

    public static final void hideKeyboard(@NotNull View view) {
        Intrinsics.j(view, "<this>");
        Context context = view.getContext();
        Intrinsics.i(context, "context");
        ContextKt.getInputMethodManager(context).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final void setMarginTop(@NotNull View view, @Px int i7) {
        Intrinsics.j(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = i7;
    }

    public static final void showKeyboard(@NotNull final View view) {
        Intrinsics.j(view, "<this>");
        view.post(new Runnable() { // from class: com.mapbox.search.ui.utils.extenstion.a
            @Override // java.lang.Runnable
            public final void run() {
                ViewKt.m2428showKeyboard$lambda0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showKeyboard$lambda-0, reason: not valid java name */
    public static final void m2428showKeyboard$lambda0(View this_showKeyboard) {
        Intrinsics.j(this_showKeyboard, "$this_showKeyboard");
        Context context = this_showKeyboard.getContext();
        Intrinsics.i(context, "context");
        ContextKt.getInputMethodManager(context).showSoftInput(this_showKeyboard, 1);
    }
}
