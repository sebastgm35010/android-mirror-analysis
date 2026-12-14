package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import androidx.annotation.FractionRes;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends j implements ar {
    public as(@FractionRes int i7) {
        super(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ar
    public final float l(Context context) {
        return context.getResources().getFraction(this.f29080g, 1, 1);
    }
}
