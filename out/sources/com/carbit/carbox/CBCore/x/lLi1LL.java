package com.carbit.carbox.CBCore.x;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lLi1LL {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Bitmap m730O8oO888(Drawable drawable, int i7, int i8) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, i7, i8);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
