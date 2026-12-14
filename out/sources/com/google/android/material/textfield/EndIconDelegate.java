package com.google.android.material.textfield;

import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes5.dex */
abstract class EndIconDelegate {
    Context context;

    @DrawableRes
    final int customEndIcon;
    CheckableImageButton endIconView;
    TextInputLayout textInputLayout;

    EndIconDelegate(@NonNull TextInputLayout textInputLayout, @DrawableRes int i7) {
        this.textInputLayout = textInputLayout;
        this.context = textInputLayout.getContext();
        this.endIconView = textInputLayout.getEndIconView();
        this.customEndIcon = i7;
    }

    abstract void initialize();

    boolean isBoxBackgroundModeSupported(int i7) {
        return true;
    }

    void onSuffixVisibilityChanged(boolean z6) {
    }

    boolean shouldTintIconOnError() {
        return false;
    }
}
