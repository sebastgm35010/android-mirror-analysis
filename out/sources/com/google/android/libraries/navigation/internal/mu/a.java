package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.util.TypedValue;
import androidx.core.view.ViewCompat;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29043a;

    public a(int i7) {
        this.f29043a = i7;
    }

    public static int b(int i7, double d7) {
        return com.google.android.libraries.navigation.internal.yy.b.d(d7) ? c(i7, 0, (int) d7) : c(i7, 1, com.google.android.libraries.navigation.internal.yy.b.b(d7 * 128.0d, RoundingMode.HALF_EVEN));
    }

    public static int c(int i7, int i8, int i9) {
        return i7 | (i8 << 4) | ((i9 & ViewCompat.MEASURED_SIZE_MASK) << 8);
    }

    public static a f(double d7) {
        return new a(b(1, d7));
    }

    public static a g(int i7) {
        return new a(c(1, 0, i7));
    }

    public static a h(double d7) {
        return new a(b(2, d7));
    }

    public static a i(int i7) {
        return new a(c(2, 0, i7));
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final float a(Context context) {
        return TypedValue.complexToDimension(this.f29043a, context.getResources().getDisplayMetrics());
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final int d(Context context) {
        return TypedValue.complexToDimensionPixelOffset(this.f29043a, context.getResources().getDisplayMetrics());
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final int e(Context context) {
        return TypedValue.complexToDimensionPixelSize(this.f29043a, context.getResources().getDisplayMetrics());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f29043a == this.f29043a;
    }

    public final int hashCode() {
        return this.f29043a;
    }
}
