package com.google.android.libraries.navigation.internal.hm;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static Bitmap a(Drawable drawable, int i7, int i8, Bitmap.Config config) {
        ar.a(i7 > 0);
        ar.a(i8 > 0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, i7, i8);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap b(Drawable drawable, int i7, int i8, Bitmap.Config config) {
        ar.a(i7 > 0);
        ar.a(i8 > 0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, i7, i8);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
        } else {
            int iWidth = rect.width();
            int iHeight = rect.height();
            float f7 = intrinsicWidth;
            float f8 = intrinsicHeight;
            float fMin = Math.min(iWidth / f7, iHeight / f8);
            int iRound = Math.round(f7 * fMin);
            int iRound2 = Math.round(f8 * fMin);
            int iRound3 = Math.round((iWidth - iRound) * 0.5f);
            int iRound4 = Math.round((iHeight - iRound2) * 0.5f);
            drawable.setBounds(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
        }
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
