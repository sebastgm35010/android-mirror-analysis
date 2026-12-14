package com.google.android.libraries.navigation.internal.st;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import com.mapbox.navigation.utils.internal.ConstantsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static void a(RemoteViews remoteViews, @IdRes int i7, @ColorInt int i8) {
        remoteViews.setInt(i7, ConstantsKt.SET_BACKGROUND_COLOR, i8);
    }

    public static void b(RemoteViews remoteViews, @IdRes int i7, Bitmap bitmap) {
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(i7, bitmap);
        } else {
            remoteViews.setImageViewResource(i7, com.google.android.libraries.navigation.internal.ef.c.f23763v);
        }
    }

    public static void c(RemoteViews remoteViews, @IdRes int i7, CharSequence charSequence) {
        remoteViews.setTextViewText(i7, charSequence);
        remoteViews.setViewVisibility(i7, true != TextUtils.isEmpty(charSequence) ? 0 : 8);
    }
}
