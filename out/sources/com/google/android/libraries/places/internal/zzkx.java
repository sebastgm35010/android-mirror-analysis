package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkx {
    @ColorInt
    public static int zza(@ColorInt int i7, @ColorInt int i8, @ColorInt int i9) {
        return zzc(i7, i8, i9) ? i9 : i8;
    }

    public static void zzb(ImageView imageView, @ColorInt int i7) {
        Drawable drawable = imageView.getDrawable();
        int iRgb = Color.rgb(Color.red(i7), Color.green(i7), Color.blue(i7));
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setColorFilter(iRgb, PorterDuff.Mode.SRC_ATOP);
        drawableMutate.setAlpha(Color.alpha(i7));
    }

    public static boolean zzc(@ColorInt int i7, @ColorInt int i8, @ColorInt int i9) {
        double dZzf = zzf(i7);
        double dZze = zze(zzf(i8), dZzf);
        return dZze <= 3.0d && dZze <= zze(zzf(i9), dZzf);
    }

    private static double zzd(double d7) {
        return d7 <= 0.03928d ? d7 / 12.92d : Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
    }

    private static double zze(double d7, double d8) {
        return Math.round(((Math.max(d7, d8) + 0.05d) / (Math.min(d7, d8) + 0.05d)) * 100.0d) / 100.0d;
    }

    private static double zzf(@ColorInt int i7) {
        return (zzd(((double) Color.red(i7)) / 255.0d) * 0.2126d) + (zzd(((double) Color.green(i7)) / 255.0d) * 0.7152d) + (zzd(((double) Color.blue(i7)) / 255.0d) * 0.0722d);
    }
}
