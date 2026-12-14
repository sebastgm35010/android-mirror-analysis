package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ae extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29046a;

    public ae(int i7) {
        super(new Object[]{Integer.valueOf(i7)});
        this.f29046a = i7;
    }

    public static ae d(@ColorInt int i7) {
        return new ae(i7 | ViewCompat.MEASURED_STATE_MASK);
    }

    public static ae e() {
        return new ae(0);
    }

    public static ae g() {
        return new ae(-1);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    @ColorInt
    public final int b(Context context) {
        return this.f29046a;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    public final ColorStateList c(Context context) {
        return ColorStateList.valueOf(this.f29046a);
    }
}
