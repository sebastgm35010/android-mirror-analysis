package com.google.android.libraries.navigation.internal.ld;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* JADX INFO: loaded from: classes4.dex */
public final class i {
    @ChecksSdkIntAtLeast(api = 18)
    public static boolean a() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 20)
    public static boolean b() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 21)
    public static boolean c() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 26)
    public static boolean d() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @ChecksSdkIntAtLeast(api = 28)
    public static boolean e() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
