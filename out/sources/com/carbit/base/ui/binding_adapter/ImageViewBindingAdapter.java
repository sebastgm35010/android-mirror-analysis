package com.carbit.base.ui.binding_adapter;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.ImageView;
import androidx.databinding.BindingAdapter;
import com.bumptech.glide.Glide;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007Jo\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/carbit/base/ui/binding_adapter/ImageViewBindingAdapter;", "Lcom/carbit/base/ui/binding_adapter/BaseBindingAdapter;", "()V", "imageUrl", "", "view", "Landroid/widget/ImageView;", "url", "", "placeHolder", "Landroid/graphics/drawable/Drawable;", "setViewDrawable", "iv", "src", "srcChecked", "srcCheckable", "srcEnabled", "srcFocused", "srcPressed", "srcSelected", "srcWidth", "", "srcHeight", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Ljava/lang/Float;Ljava/lang/Float;)V", "mapbase_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ImageViewBindingAdapter extends BaseBindingAdapter {

    @NotNull
    public static final ImageViewBindingAdapter INSTANCE = new ImageViewBindingAdapter();

    private ImageViewBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"src", "src_checked", "src_checkable", "src_enabled", "src_focused", "src_pressed", "src_selected", "src_width", "src_height"})
    @JvmStatic
    public static final void setViewDrawable(@NotNull ImageView iv, @Nullable Drawable src, @Nullable Drawable srcChecked, @Nullable Drawable srcCheckable, @Nullable Drawable srcEnabled, @Nullable Drawable srcFocused, @Nullable Drawable srcPressed, @Nullable Drawable srcSelected, @Nullable Float srcWidth, @Nullable Float srcHeight) {
        Intrinsics.j(iv, "iv");
        ImageViewBindingAdapter imageViewBindingAdapter = INSTANCE;
        StateListDrawable drawble = imageViewBindingAdapter.getDrawble(src, srcChecked, srcCheckable, srcEnabled, srcFocused, srcPressed, srcSelected);
        if (srcWidth != null && srcHeight != null) {
            imageViewBindingAdapter.reSize(drawble, Integer.valueOf((int) srcWidth.floatValue()), Integer.valueOf((int) srcHeight.floatValue()));
        }
        iv.setImageDrawable(drawble);
    }

    @BindingAdapter(requireAll = false, value = {"imageUrl", "placeHolder"})
    public final void imageUrl(@NotNull ImageView view, @Nullable String url, @Nullable Drawable placeHolder) {
        Intrinsics.j(view, "view");
        Glide.with(view.getContext()).load(url).placeholder(placeHolder).into(view);
    }
}
