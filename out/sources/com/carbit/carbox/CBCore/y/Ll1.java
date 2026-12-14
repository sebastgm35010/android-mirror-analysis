package com.carbit.carbox.CBCore.y;

import android.text.TextUtils;
import com.carbit.carbox.CBCore.o0.L11I;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class Ll1 {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m772O8oO888(String str) {
        try {
            return L11I.f524O8.m131O8oO888(str);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m773Ooo(String str) {
        return !TextUtils.isEmpty(m772O8oO888(str));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m771O8oO888(String str, int i7) {
        try {
            return L11I.f526o0o0.m131O8oO888(str, Integer.valueOf(i7)).intValue();
        } catch (Exception e7) {
            e7.printStackTrace();
            return i7;
        }
    }
}
