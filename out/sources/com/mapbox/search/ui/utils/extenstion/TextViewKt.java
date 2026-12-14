package com.mapbox.search.ui.utils.extenstion;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0017\u001a\u00020\u0018*\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010\u0017\u001a\u00020\u0018*\u00020\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u0000\u001a\u0016\u0010\u001b\u001a\u00020\u0018*\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010\u001b\u001a\u00020\u0018*\u00020\u00032\b\b\u0001\u0010\u001c\u001a\u00020\u001aH\u0000\u001a\u0016\u0010\u001d\u001a\u00020\u0018*\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010\u001d\u001a\u00020\u0018*\u00020\u00032\b\b\u0001\u0010\u001e\u001a\u00020\u001aH\u0000\u001a\u0016\u0010\u001f\u001a\u00020\u0018*\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010\u001f\u001a\u00020\u0018*\u00020\u00032\b\b\u0001\u0010 \u001a\u00020\u001aH\u0000\u001a\u0016\u0010!\u001a\u00020\u0018*\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010!\u001a\u00020\u0018*\u00020\u00032\b\b\u0001\u0010\"\u001a\u00020\u001aH\u0000\u001a\u0016\u0010#\u001a\u00020\u0018*\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010#\u001a\u00020\u0018*\u00020\u00032\b\b\u0001\u0010$\u001a\u00020\u001aH\u0000\u001a\u0016\u0010%\u001a\u00020\u0018*\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010'H\u0000\",\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\b\u0010\u0000\u001a\u0004\u0018\u00010\u00018@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\",\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\b\u0010\u0000\u001a\u0004\u0018\u00010\u00018@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007\",\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\b\u0010\u0000\u001a\u0004\u0018\u00010\u00018@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u0007\",\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\b\u0010\u0000\u001a\u0004\u0018\u00010\u00018@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007\",\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\b\u0010\u0000\u001a\u0004\u0018\u00010\u00018@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0005\"\u0004\b\u0013\u0010\u0007\",\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\b\u0010\u0000\u001a\u0004\u0018\u00010\u00018@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0005\"\u0004\b\u0016\u0010\u0007¨\u0006("}, d2 = {EasyDriveProp.VALUE, "Landroid/graphics/drawable/Drawable;", "drawableBottom", "Landroid/widget/TextView;", "getDrawableBottom", "(Landroid/widget/TextView;)Landroid/graphics/drawable/Drawable;", "setDrawableBottom", "(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;)V", "drawableEnd", "getDrawableEnd", "setDrawableEnd", "drawableLeft", "getDrawableLeft", "setDrawableLeft", "drawableRight", "getDrawableRight", "setDrawableRight", "drawableStart", "getDrawableStart", "setDrawableStart", "drawableTop", "getDrawableTop", "setDrawableTop", "setCompoundDrawableBottomWithIntrinsicBounds", "", "bottom", "", "setCompoundDrawableEndWithIntrinsicBounds", TtmlNode.END, "setCompoundDrawableLeftWithIntrinsicBounds", "left", "setCompoundDrawableRightWithIntrinsicBounds", "right", "setCompoundDrawableStartWithIntrinsicBounds", TtmlNode.START, "setCompoundDrawableTopWithIntrinsicBounds", "top", "setTextAndHideIfBlank", "text", "", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class TextViewKt {
    @Nullable
    public static final Drawable getDrawableBottom(@NotNull TextView textView) {
        Intrinsics.j(textView, "<this>");
        return textView.getCompoundDrawables()[3];
    }

    @Nullable
    public static final Drawable getDrawableEnd(@NotNull TextView textView) {
        Intrinsics.j(textView, "<this>");
        return LocaleKt.isLayoutDirectionLtr() ? getDrawableRight(textView) : getDrawableLeft(textView);
    }

    @Nullable
    public static final Drawable getDrawableLeft(@NotNull TextView textView) {
        Intrinsics.j(textView, "<this>");
        return textView.getCompoundDrawables()[0];
    }

    @Nullable
    public static final Drawable getDrawableRight(@NotNull TextView textView) {
        Intrinsics.j(textView, "<this>");
        return textView.getCompoundDrawables()[2];
    }

    @Nullable
    public static final Drawable getDrawableStart(@NotNull TextView textView) {
        Intrinsics.j(textView, "<this>");
        return LocaleKt.isLayoutDirectionLtr() ? getDrawableLeft(textView) : getDrawableRight(textView);
    }

    @Nullable
    public static final Drawable getDrawableTop(@NotNull TextView textView) {
        Intrinsics.j(textView, "<this>");
        return textView.getCompoundDrawables()[1];
    }

    public static final void setCompoundDrawableBottomWithIntrinsicBounds(@NotNull TextView textView, @DrawableRes int i7) {
        Intrinsics.j(textView, "<this>");
        Context context = textView.getContext();
        Intrinsics.i(context, "context");
        setCompoundDrawableBottomWithIntrinsicBounds(textView, ContextKt.getDrawableCompat(context, i7));
    }

    public static final void setCompoundDrawableEndWithIntrinsicBounds(@NotNull TextView textView, @DrawableRes int i7) {
        Intrinsics.j(textView, "<this>");
        if (LocaleKt.isLayoutDirectionLtr()) {
            setCompoundDrawableRightWithIntrinsicBounds(textView, i7);
        } else {
            setCompoundDrawableLeftWithIntrinsicBounds(textView, i7);
        }
    }

    public static final void setCompoundDrawableLeftWithIntrinsicBounds(@NotNull TextView textView, @DrawableRes int i7) {
        Intrinsics.j(textView, "<this>");
        Context context = textView.getContext();
        Intrinsics.i(context, "context");
        setCompoundDrawableLeftWithIntrinsicBounds(textView, ContextKt.getDrawableCompat(context, i7));
    }

    public static final void setCompoundDrawableRightWithIntrinsicBounds(@NotNull TextView textView, @DrawableRes int i7) {
        Intrinsics.j(textView, "<this>");
        Context context = textView.getContext();
        Intrinsics.i(context, "context");
        setCompoundDrawableRightWithIntrinsicBounds(textView, ContextKt.getDrawableCompat(context, i7));
    }

    public static final void setCompoundDrawableStartWithIntrinsicBounds(@NotNull TextView textView, @DrawableRes int i7) {
        Intrinsics.j(textView, "<this>");
        if (LocaleKt.isLayoutDirectionLtr()) {
            setCompoundDrawableLeftWithIntrinsicBounds(textView, i7);
        } else {
            setCompoundDrawableRightWithIntrinsicBounds(textView, i7);
        }
    }

    public static final void setCompoundDrawableTopWithIntrinsicBounds(@NotNull TextView textView, @DrawableRes int i7) {
        Intrinsics.j(textView, "<this>");
        Context context = textView.getContext();
        Intrinsics.i(context, "context");
        setCompoundDrawableTopWithIntrinsicBounds(textView, ContextKt.getDrawableCompat(context, i7));
    }

    public static final void setDrawableBottom(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawables(getDrawableLeft(textView), getDrawableTop(textView), getDrawableRight(textView), drawable);
    }

    public static final void setDrawableEnd(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        if (LocaleKt.isLayoutDirectionLtr()) {
            setDrawableRight(textView, drawable);
        } else {
            setDrawableLeft(textView, drawable);
        }
    }

    public static final void setDrawableLeft(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawables(drawable, getDrawableTop(textView), getDrawableRight(textView), getDrawableBottom(textView));
    }

    public static final void setDrawableRight(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawables(getDrawableLeft(textView), getDrawableTop(textView), drawable, getDrawableBottom(textView));
    }

    public static final void setDrawableStart(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        if (LocaleKt.isLayoutDirectionLtr()) {
            setDrawableLeft(textView, drawable);
        } else {
            setDrawableRight(textView, drawable);
        }
    }

    public static final void setDrawableTop(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawables(getDrawableLeft(textView), drawable, getDrawableRight(textView), getDrawableBottom(textView));
    }

    public static final void setTextAndHideIfBlank(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.j(textView, "<this>");
        textView.setText(str);
        textView.setVisibility((str == null || StringsKt__StringsKt.c0(str)) ^ true ? 0 : 8);
    }

    public static final void setCompoundDrawableBottomWithIntrinsicBounds(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(getDrawableLeft(textView), getDrawableTop(textView), getDrawableRight(textView), drawable);
    }

    public static final void setCompoundDrawableLeftWithIntrinsicBounds(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, getDrawableTop(textView), getDrawableRight(textView), getDrawableBottom(textView));
    }

    public static final void setCompoundDrawableRightWithIntrinsicBounds(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(getDrawableLeft(textView), getDrawableTop(textView), drawable, getDrawableBottom(textView));
    }

    public static final void setCompoundDrawableTopWithIntrinsicBounds(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(getDrawableLeft(textView), drawable, getDrawableRight(textView), getDrawableBottom(textView));
    }

    public static final void setCompoundDrawableEndWithIntrinsicBounds(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        if (LocaleKt.isLayoutDirectionLtr()) {
            setCompoundDrawableRightWithIntrinsicBounds(textView, drawable);
        } else {
            setCompoundDrawableLeftWithIntrinsicBounds(textView, drawable);
        }
    }

    public static final void setCompoundDrawableStartWithIntrinsicBounds(@NotNull TextView textView, @Nullable Drawable drawable) {
        Intrinsics.j(textView, "<this>");
        if (LocaleKt.isLayoutDirectionLtr()) {
            setCompoundDrawableLeftWithIntrinsicBounds(textView, drawable);
        } else {
            setCompoundDrawableRightWithIntrinsicBounds(textView, drawable);
        }
    }
}
