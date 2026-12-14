package com.carbit.carbox.CBCore.y;

import android.os.Build;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m751O8oO888() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 36) {
            return i7 >= 35 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static boolean m752OO8() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 30) {
            return i7 >= 29 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean Oo() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 33) {
            return i7 >= 31 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean Oo0() {
        return Ll1.m771O8oO888("ro.miui.ui.version.code", 0) > 0;
    }

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public static boolean m753O80Oo0O() {
        return "samsung".equalsIgnoreCase(Build.BRAND) || "samsung".equalsIgnoreCase(Build.MANUFACTURER);
    }

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public static boolean m754Oo8ooOo() {
        return Ll1.m773Ooo("ro.vivo.os.build.display.id");
    }

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public static boolean m755o0o8() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 35) {
            return i7 >= 34 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static boolean m756oo0OOO8() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 31) {
            return i7 >= 30 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static boolean m75700oOOo() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 29) {
            return i7 >= 28 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static boolean m758O() {
        return true;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static boolean m759O8() {
        try {
            Class.forName("ohos.utils.system.SystemCapability");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m760Ooo() {
        return Build.DISPLAY.toLowerCase().contains("flyme");
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static boolean m761o0o0() {
        return true;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static boolean m762oO() {
        return true;
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static boolean m763o0O0O() {
        return Build.VERSION.SDK_INT >= 26 || Build.VERSION.PREVIEW_SDK_INT == 1;
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static boolean m764() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 28) {
            return i7 >= 26 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }
}
