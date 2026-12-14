package com.google.android.libraries.navigation.internal.ld;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static Boolean f28262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static Boolean f28263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static Boolean f28264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private static Boolean f28265d;

    @TargetApi(20)
    public static boolean a(Context context) {
        return b(context.getPackageManager());
    }

    @TargetApi(20)
    public static boolean b(PackageManager packageManager) {
        if (f28264c == null) {
            boolean z6 = false;
            if (i.b() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z6 = true;
            }
            f28264c = Boolean.valueOf(z6);
        }
        return f28264c.booleanValue();
    }

    @TargetApi(26)
    public static boolean c(Context context) {
        a(context);
        if (f28265d == null) {
            f28265d = Boolean.valueOf(i.c() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f28265d.booleanValue() && (!i.d() || Build.VERSION.SDK_INT >= 30);
    }
}
