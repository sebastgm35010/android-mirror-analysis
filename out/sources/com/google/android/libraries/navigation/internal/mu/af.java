package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.DimenRes;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends j implements ap, ar {
    public af(@DimenRes int i7) {
        super(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final float a(Context context) {
        return context.getResources().getDimension(this.f29080g);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final int d(Context context) {
        return context.getResources().getDimensionPixelOffset(this.f29080g);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final int e(Context context) {
        return context.getResources().getDimensionPixelSize(this.f29080g);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ar
    public final float l(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(this.f29080g, typedValue, true);
        return typedValue.getFloat();
    }
}
