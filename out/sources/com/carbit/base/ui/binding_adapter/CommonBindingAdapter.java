package com.carbit.base.ui.binding_adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.BindingAdapter;
import com.blankj.utilcode.util.ClickUtils;

/* JADX INFO: loaded from: classes.dex */
public class CommonBindingAdapter {
    @BindingAdapter(requireAll = false, value = {"margin_bottom"})
    public static void marginBottom(View view, float f7) {
        if (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) f7;
            view.setLayoutParams(layoutParams);
        }
    }

    @BindingAdapter(requireAll = false, value = {"onClickWithDebouncing"})
    public static void onClickWithDebouncing(View view, View.OnClickListener onClickListener) {
        ClickUtils.applySingleDebouncing(view, onClickListener);
    }

    @BindingAdapter(requireAll = false, value = {"selected"})
    public static void selected(View view, boolean z6) {
        view.setSelected(z6);
    }

    @BindingAdapter(requireAll = false, value = {"android:layout_marginStart", "android:layout_marginTop", "android:layout_marginEnd", "android:layout_marginBottom"})
    public static void setMargin(View view, int i7, int i8, int i9, int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i7;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i8;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i9;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i10;
        view.setLayoutParams(layoutParams);
    }

    @BindingAdapter(requireAll = false, value = {"vog"})
    public static void visibleOrGone(View view, boolean z6) {
        view.setVisibility(z6 ? 0 : 8);
    }

    @BindingAdapter(requireAll = false, value = {"voi"})
    public static void visibleOrInvisible(View view, boolean z6) {
        view.setVisibility(z6 ? 0 : 4);
    }
}
