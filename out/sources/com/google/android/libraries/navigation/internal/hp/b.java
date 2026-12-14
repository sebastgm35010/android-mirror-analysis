package com.google.android.libraries.navigation.internal.hp;

import android.content.Context;
import android.os.Build;
import com.google.android.libraries.navigation.internal.ya.bj;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bj f26030a = bj.b('-');

    private b() {
    }

    public static String a(Context context) {
        try {
            return com.google.android.libraries.navigation.internal.lz.b.c(context.getContentResolver(), "maps_client_id", "dev");
        } catch (Exception unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(613)).s("%s Swallowed exception. See b/26710136 and b/31244960.", b.class.getCanonicalName());
            return "dev";
        }
    }

    public static String b() {
        String str = Build.MANUFACTURER;
        String str2 = Build.DEVICE;
        String str3 = Build.MODEL;
        return "android:" + str.replace('-', '_') + "-" + str2.replace('-', '_') + "-" + str3.replace('-', '_');
    }

    public static String c(String str) {
        return (String) f26030a.i(str).get(0);
    }
}
