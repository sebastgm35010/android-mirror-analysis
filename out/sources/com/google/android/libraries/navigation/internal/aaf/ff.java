package com.google.android.libraries.navigation.internal.aaf;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f6684a;

    @VisibleForTesting
    public ff(ImageView imageView) {
        this.f6684a = imageView;
    }

    public final void a(View.OnClickListener onClickListener) {
        this.f6684a.setOnClickListener(onClickListener);
    }
}
