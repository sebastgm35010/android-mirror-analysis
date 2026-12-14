package com.carbit.base.ui.binding_adapter;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.databinding.BindingAdapter;
import com.blankj.utilcode.util.Utils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jy\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0012Jy\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0012Jy\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010$\u001a\u0004\u0018\u00010\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0012J\u001a\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010)H\u0007J\u001a\u0010*\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)H\u0007Jg\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010+\u001a\u00020,2\n\b\u0001\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0001\u0010.\u001a\u0004\u0018\u00010,2\n\b\u0001\u0010/\u001a\u0004\u0018\u00010,2\n\b\u0001\u00100\u001a\u0004\u0018\u00010,2\n\b\u0001\u00101\u001a\u0004\u0018\u00010,2\n\b\u0001\u00102\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0002\u00103J\u0018\u00104\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00105\u001a\u000206H\u0007¨\u00067"}, d2 = {"Lcom/carbit/base/ui/binding_adapter/TextViewBindingAdapter;", "Lcom/carbit/base/ui/binding_adapter/BaseBindingAdapter;", "()V", "drawableLeft", "", "tv", "Landroid/widget/TextView;", "Landroid/graphics/drawable/Drawable;", "drawableLeftChecked", "drawableLeftCheckable", "drawableLeftEnabled", "drawableLeftFocused", "drawableLeftPressed", "drawableLeftSelected", "drawableLeftWidth", "", "drawableLeftHeight", "drawableLeftPadding", "(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "drawableRight", "drawableRightChecked", "drawableRightCheckable", "drawableRightEnabled", "drawableRightFocused", "drawableRightPressed", "drawableRightSelected", "drawableRightWidth", "drawableRightHeight", "drawableRightPadding", "drawableTop", "drawableTopChecked", "drawableTopCheckable", "drawableTopEnabled", "drawableTopFocused", "drawableTopPressed", "drawableTopSelected", "drawableTopWidth", "drawableTopHeight", "drawableTopPadding", "font", "assetsPath", "", "html", "textColor", "", "textColorChecked", "textColorCheckable", "textColorEnabled", "textColorFocused", "textColorPressed", "textColorSelected", "(Landroid/widget/TextView;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", TtmlNode.UNDERLINE, "b", "", "mapbase_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TextViewBindingAdapter extends BaseBindingAdapter {

    @NotNull
    public static final TextViewBindingAdapter INSTANCE = new TextViewBindingAdapter();

    private TextViewBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"drawable_left", "drawable_left_checked", "drawable_left_checkable", "drawable_left_enabled", "drawable_left_focused", "drawable_left_pressed", "drawable_left_selected", "drawable_left_width", "drawable_left_height", "drawable_left_padding"})
    @JvmStatic
    public static final void drawableLeft(@NotNull TextView tv, @Nullable Drawable drawableLeft, @Nullable Drawable drawableLeftChecked, @Nullable Drawable drawableLeftCheckable, @Nullable Drawable drawableLeftEnabled, @Nullable Drawable drawableLeftFocused, @Nullable Drawable drawableLeftPressed, @Nullable Drawable drawableLeftSelected, @Nullable Float drawableLeftWidth, @Nullable Float drawableLeftHeight, @Nullable Float drawableLeftPadding) {
        Intrinsics.j(tv, "tv");
        TextViewBindingAdapter textViewBindingAdapter = INSTANCE;
        tv.setCompoundDrawablesRelative(textViewBindingAdapter.reSize(textViewBindingAdapter.getDrawble(drawableLeft, drawableLeftChecked, drawableLeftCheckable, drawableLeftEnabled, drawableLeftFocused, drawableLeftPressed, drawableLeftSelected), drawableLeftWidth == null ? null : Integer.valueOf((int) drawableLeftWidth.floatValue()), drawableLeftHeight == null ? null : Integer.valueOf((int) drawableLeftHeight.floatValue())), null, null, null);
        if (drawableLeftPadding == null) {
            return;
        }
        tv.setCompoundDrawablePadding((int) drawableLeftPadding.floatValue());
    }

    @BindingAdapter(requireAll = false, value = {"drawable_right", "drawable_right_checked", "drawable_right_checkable", "drawable_right_enabled", "drawable_right_focused", "drawable_right_pressed", "drawable_right_selected", "drawable_right_width", "drawable_right_height", "drawable_right_padding"})
    @JvmStatic
    public static final void drawableRight(@NotNull TextView tv, @Nullable Drawable drawableRight, @Nullable Drawable drawableRightChecked, @Nullable Drawable drawableRightCheckable, @Nullable Drawable drawableRightEnabled, @Nullable Drawable drawableRightFocused, @Nullable Drawable drawableRightPressed, @Nullable Drawable drawableRightSelected, @Nullable Float drawableRightWidth, @Nullable Float drawableRightHeight, @Nullable Float drawableRightPadding) {
        Intrinsics.j(tv, "tv");
        TextViewBindingAdapter textViewBindingAdapter = INSTANCE;
        tv.setCompoundDrawablesRelative(null, null, textViewBindingAdapter.reSize(textViewBindingAdapter.getDrawble(drawableRight, drawableRightChecked, drawableRightCheckable, drawableRightEnabled, drawableRightFocused, drawableRightPressed, drawableRightSelected), drawableRightWidth == null ? null : Integer.valueOf((int) drawableRightWidth.floatValue()), drawableRightHeight == null ? null : Integer.valueOf((int) drawableRightHeight.floatValue())), null);
        if (drawableRightPadding == null) {
            return;
        }
        tv.setCompoundDrawablePadding((int) drawableRightPadding.floatValue());
    }

    @BindingAdapter(requireAll = false, value = {"drawable_top", "drawable_top_checked", "drawable_top_checkable", "drawable_top_enabled", "drawable_top_focused", "drawable_top_pressed", "drawable_top_selected", "drawable_top_width", "drawable_top_height", "drawable_top_padding"})
    @JvmStatic
    public static final void drawableTop(@NotNull TextView tv, @Nullable Drawable drawableTop, @Nullable Drawable drawableTopChecked, @Nullable Drawable drawableTopCheckable, @Nullable Drawable drawableTopEnabled, @Nullable Drawable drawableTopFocused, @Nullable Drawable drawableTopPressed, @Nullable Drawable drawableTopSelected, @Nullable Float drawableTopWidth, @Nullable Float drawableTopHeight, @Nullable Float drawableTopPadding) {
        Intrinsics.j(tv, "tv");
        TextViewBindingAdapter textViewBindingAdapter = INSTANCE;
        tv.setCompoundDrawables(null, textViewBindingAdapter.reSize(textViewBindingAdapter.getDrawble(drawableTop, drawableTopChecked, drawableTopCheckable, drawableTopEnabled, drawableTopFocused, drawableTopPressed, drawableTopSelected), drawableTopWidth == null ? null : Integer.valueOf((int) drawableTopWidth.floatValue()), drawableTopHeight == null ? null : Integer.valueOf((int) drawableTopHeight.floatValue())), null, null);
        if (drawableTopPadding == null) {
            return;
        }
        tv.setCompoundDrawablePadding((int) drawableTopPadding.floatValue());
    }

    @BindingAdapter({"font"})
    @JvmStatic
    public static final void font(@NotNull TextView tv, @Nullable String assetsPath) {
        Intrinsics.j(tv, "tv");
        tv.setTypeface(Typeface.createFromAsset(Utils.getApp().getAssets(), assetsPath));
    }

    @BindingAdapter({"html"})
    @JvmStatic
    public static final void html(@NotNull TextView tv, @Nullable String html) {
        Intrinsics.j(tv, "tv");
        if (html == null) {
            return;
        }
        tv.setText(Html.fromHtml(html));
    }

    @BindingAdapter(requireAll = false, value = {"text_color", "text_color_checked", "text_color_checkable", "text_color_enabled", "text_color_focused", "text_color_pressed", "text_color_selected"})
    @JvmStatic
    public static final void textColor(@NotNull TextView tv, @ColorInt int textColor, @ColorInt @Nullable Integer textColorChecked, @ColorInt @Nullable Integer textColorCheckable, @ColorInt @Nullable Integer textColorEnabled, @ColorInt @Nullable Integer textColorFocused, @ColorInt @Nullable Integer textColorPressed, @ColorInt @Nullable Integer textColorSelected) {
        Intrinsics.j(tv, "tv");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (textColorChecked != null) {
            arrayList2.add(new int[]{R.attr.state_checked});
            arrayList.add(textColorChecked);
        }
        if (textColorCheckable != null) {
            arrayList2.add(new int[]{R.attr.state_checkable});
            arrayList.add(textColorCheckable);
        }
        if (textColorEnabled != null) {
            if (textColorPressed != null) {
                arrayList2.add(new int[]{R.attr.state_enabled, -16842919});
                arrayList.add(textColorEnabled);
            } else {
                arrayList2.add(new int[]{R.attr.state_enabled});
                arrayList.add(textColorEnabled);
            }
        }
        if (textColorFocused != null) {
            arrayList2.add(new int[]{R.attr.state_focused});
            arrayList.add(textColorFocused);
        }
        if (textColorPressed != null) {
            arrayList2.add(new int[]{R.attr.state_pressed});
            arrayList.add(textColorPressed);
        }
        if (textColorSelected != null) {
            arrayList2.add(new int[]{R.attr.state_selected});
            arrayList.add(textColorSelected);
        }
        arrayList2.add(new int[]{0});
        arrayList.add(Integer.valueOf(textColor));
        Object[] array = arrayList2.toArray(new int[0][]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        tv.setTextColor(new ColorStateList((int[][]) array, CollectionsKt___CollectionsKt.R0(arrayList)));
    }

    @BindingAdapter({TtmlNode.UNDERLINE})
    @JvmStatic
    public static final void underline(@NotNull TextView tv, boolean b7) {
        Intrinsics.j(tv, "tv");
        if (b7) {
            tv.getPaint().setFlags(8);
            tv.getPaint().setAntiAlias(true);
        }
    }
}
