package com.google.android.libraries.navigation.internal.mm;

import android.graphics.drawable.Drawable;
import androidx.annotation.Dimension;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Dimension
    private final int f28942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Dimension
    private final int f28943c;

    public h(Drawable drawable, @Dimension int i7, @Dimension int i8) {
        super(drawable);
        this.f28942b = i7;
        this.f28943c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.c, android.graphics.drawable.Drawable
    @Dimension
    public final int getIntrinsicHeight() {
        return this.f28943c;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.c, android.graphics.drawable.Drawable
    @Dimension
    public final int getIntrinsicWidth() {
        return this.f28942b;
    }
}
