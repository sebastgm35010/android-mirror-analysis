package com.google.android.libraries.navigation.internal.hm;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
final class k extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f25989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f25990b;

    public k(l lVar, Paint paint) {
        this.f25989a = lVar;
        this.f25990b = paint;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new m(this);
    }
}
