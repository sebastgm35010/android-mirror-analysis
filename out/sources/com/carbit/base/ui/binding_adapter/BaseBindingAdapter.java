package com.carbit.base.ui.binding_adapter;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JN\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006J'\u0010\r\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/carbit/base/ui/binding_adapter/BaseBindingAdapter;", "", "()V", "getDrawble", "Landroid/graphics/drawable/StateListDrawable;", "drawable", "Landroid/graphics/drawable/Drawable;", "drawableChecked", "drawableCheckable", "drawableEnabled", "drawableFocused", "drawablePressed", "drawableSelected", "reSize", "width", "", "height", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "mapbase_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class BaseBindingAdapter {
    @Nullable
    public final StateListDrawable getDrawble(@Nullable Drawable drawable, @Nullable Drawable drawableChecked, @Nullable Drawable drawableCheckable, @Nullable Drawable drawableEnabled, @Nullable Drawable drawableFocused, @Nullable Drawable drawablePressed, @Nullable Drawable drawableSelected) {
        if (drawable == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (drawableChecked != null) {
            stateListDrawable.addState(new int[]{R.attr.state_checked}, drawableChecked);
        }
        if (drawableCheckable != null) {
            stateListDrawable.addState(new int[]{R.attr.state_checkable}, drawableCheckable);
        }
        if (drawableEnabled != null) {
            stateListDrawable.addState(new int[]{R.attr.state_enabled}, drawableEnabled);
        }
        if (drawableFocused != null) {
            stateListDrawable.addState(new int[]{R.attr.state_focused}, drawableFocused);
        }
        if (drawablePressed != null) {
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawablePressed);
        }
        if (drawableSelected != null) {
            stateListDrawable.addState(new int[]{R.attr.state_selected}, drawableSelected);
        }
        stateListDrawable.addState(new int[]{0}, drawable);
        return stateListDrawable;
    }

    @Nullable
    public final Drawable reSize(@Nullable Drawable drawable, @Nullable Integer num, @Nullable Integer num2) {
        if (drawable == null) {
            return null;
        }
        if (num == null || num2 == null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            drawable.setBounds(0, 0, num.intValue(), num2.intValue());
        }
        return drawable;
    }
}
