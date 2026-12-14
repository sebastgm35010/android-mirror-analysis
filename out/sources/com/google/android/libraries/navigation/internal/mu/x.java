package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x extends ah {
    public x(Object[] objArr, byte[] bArr) {
        super(objArr, null);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public Drawable a(Context context) {
        return new ColorDrawable(b(context));
    }

    @ColorInt
    public abstract int b(Context context);

    public abstract ColorStateList c(Context context);

    public x(Object[] objArr) {
        super(objArr);
    }
}
