package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.AnimRes;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends j {
    public k(@AnimRes int i7) {
        super(i7);
    }

    public final Animation a(Context context) {
        return AnimationUtils.loadAnimation(context, this.f29080g);
    }
}
