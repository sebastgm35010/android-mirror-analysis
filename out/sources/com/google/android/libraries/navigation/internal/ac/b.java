package com.google.android.libraries.navigation.internal.ac;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class b extends InsetDrawable {
    public b(Drawable drawable, int i7) {
        super(drawable, i7);
    }

    @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return false;
    }
}
