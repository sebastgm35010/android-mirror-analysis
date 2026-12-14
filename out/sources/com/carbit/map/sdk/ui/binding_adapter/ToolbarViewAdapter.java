package com.carbit.map.sdk.ui.binding_adapter;

import android.graphics.drawable.Drawable;
import androidx.databinding.BindingAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J=\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0011J$\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0007J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\fH\u0007J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u001a\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0007J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0017H\u0007J\u001a\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0007J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0017H\u0007¨\u0006!"}, d2 = {"Lcom/carbit/map/sdk/ui/binding_adapter/ToolbarViewAdapter;", "", "()V", "setEditText", "", "toolbarView", "Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "text", "", "hint", "setEditTextDrawableLeft", "drawableLeft", "Landroid/graphics/drawable/Drawable;", "drawableLeftWidth", "", "drawableLeftHeight", "drawableLeftPadding", "(Lcom/carbit/map/sdk/ui/view/common/ToolbarView;Landroid/graphics/drawable/Drawable;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "setImageBack", "drawable", "drawablePressed", "setImageRight", "showEditText", "", "setRightBtnText", "btnText", "setShowImageRight", "show", "setSubTitle", "subTitle", "setTitle", H5PersonalNormalWebCover.KEY_TITLE, "showUnderLine", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ToolbarViewAdapter {

    @NotNull
    public static final ToolbarViewAdapter INSTANCE = new ToolbarViewAdapter();

    private ToolbarViewAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"edit_text_text", "edit_text_hint"})
    @JvmStatic
    public static final void setEditText(@NotNull ToolbarView toolbarView, @Nullable String text, @Nullable String hint) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.setEditText(text, hint);
    }

    @BindingAdapter(requireAll = false, value = {"edit_text_drawable_left", "edit_text_drawable_left_width", "edit_text_drawable_left_height", "edit_text_drawable_left_padding"})
    @JvmStatic
    public static final void setEditTextDrawableLeft(@NotNull ToolbarView toolbarView, @Nullable Drawable drawableLeft, @Nullable Float drawableLeftWidth, @Nullable Float drawableLeftHeight, @Nullable Float drawableLeftPadding) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.setEditTextDrawableLeft(drawableLeft, drawableLeftWidth, drawableLeftHeight, drawableLeftPadding);
    }

    @BindingAdapter(requireAll = false, value = {"back_image_drawable", "back_image_pressed_drawable"})
    @JvmStatic
    public static final void setImageBack(@NotNull ToolbarView toolbarView, @Nullable Drawable drawable, @Nullable Drawable drawablePressed) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.setBackImage(drawable, drawablePressed);
    }

    @BindingAdapter({"btn_image_right"})
    @JvmStatic
    public static final void setImageRight(@NotNull ToolbarView toolbarView, @NotNull Drawable drawable) {
        Intrinsics.j(toolbarView, "toolbarView");
        Intrinsics.j(drawable, "drawable");
        toolbarView.setBtnImageRight(drawable);
    }

    @BindingAdapter({"right_btn_text"})
    @JvmStatic
    public static final void setRightBtnText(@NotNull ToolbarView toolbarView, @Nullable String btnText) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.setRightBtnText(btnText);
    }

    @BindingAdapter({"show_btn_image_right"})
    @JvmStatic
    public static final void setShowImageRight(@NotNull ToolbarView toolbarView, boolean show) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.setShowBtnImageRight(show);
    }

    @BindingAdapter({"sub_title"})
    @JvmStatic
    public static final void setSubTitle(@NotNull ToolbarView toolbarView, @Nullable String subTitle) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.setSubTitle(subTitle);
    }

    @BindingAdapter({H5PersonalNormalWebCover.KEY_TITLE})
    @JvmStatic
    public static final void setTitle(@NotNull ToolbarView toolbarView, @Nullable String title) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.setTitle(title);
    }

    @BindingAdapter({"show_under_line"})
    @JvmStatic
    public static final void showUnderLine(@NotNull ToolbarView toolbarView, boolean show) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.showUnderLine(show);
    }

    @BindingAdapter({"show_edit_text"})
    @JvmStatic
    public static final void setImageRight(@NotNull ToolbarView toolbarView, boolean showEditText) {
        Intrinsics.j(toolbarView, "toolbarView");
        toolbarView.showEditText(showEditText);
    }
}
