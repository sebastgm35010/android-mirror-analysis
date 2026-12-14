package com.google.android.libraries.navigation.internal.hp;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import com.google.android.libraries.navigation.internal.ya.aq;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    @ColorInt
    public static int a(String str, int i7) {
        if (aq.c(str)) {
            return i7;
        }
        try {
            return Color.parseColor(str);
        } catch (IllegalArgumentException unused) {
            return i7;
        }
    }

    public static boolean b(String str) {
        if (aq.c(str)) {
            return false;
        }
        try {
            Color.parseColor(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }
}
