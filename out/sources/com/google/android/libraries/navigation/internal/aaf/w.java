package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7028b;

    public w(int i7, int i8) {
        this.f7027a = i7;
        this.f7028b = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    public final Bitmap a(@NonNull be beVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f7027a, this.f7028b, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(0);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f7027a == wVar.f7027a && this.f7028b == wVar.f7028b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7027a), Integer.valueOf(this.f7028b)});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("size", String.format(Locale.US, "%dx%d", Integer.valueOf(this.f7027a), Integer.valueOf(this.f7028b)));
        return ajVarF.toString();
    }
}
