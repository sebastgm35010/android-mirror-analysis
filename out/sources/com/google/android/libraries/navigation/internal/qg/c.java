package com.google.android.libraries.navigation.internal.qg;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.google.android.libraries.navigation.internal.ya.aq;

/* JADX INFO: loaded from: classes4.dex */
final class c {
    public static final Rect a(String str, float f7, Typeface typeface) {
        Rect rect = new Rect();
        if (aq.c(str)) {
            return rect;
        }
        Paint paint = new Paint();
        paint.setTextSize(f7);
        paint.setTypeface(typeface);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect;
    }
}
