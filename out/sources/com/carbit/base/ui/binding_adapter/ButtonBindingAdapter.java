package com.carbit.base.ui.binding_adapter;

import android.widget.ImageButton;
import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/carbit/base/ui/binding_adapter/ButtonBindingAdapter;", "Lcom/carbit/base/ui/binding_adapter/BaseBindingAdapter;", "()V", "enable", "", "button", "Landroid/widget/ImageButton;", "b", "", "(Landroid/widget/ImageButton;Ljava/lang/Boolean;)V", "mapbase_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ButtonBindingAdapter extends BaseBindingAdapter {

    @NotNull
    public static final ButtonBindingAdapter INSTANCE = new ButtonBindingAdapter();

    private ButtonBindingAdapter() {
    }

    @BindingAdapter({"enabled"})
    @JvmStatic
    public static final void enable(@NotNull ImageButton button, @Nullable Boolean b7) {
        Intrinsics.j(button, "button");
        button.setEnabled(b7 == null ? true : b7.booleanValue());
        button.setAlpha(Intrinsics.e(b7, Boolean.FALSE) ? 0.3f : 1.0f);
    }
}
