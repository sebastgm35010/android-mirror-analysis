package com.carbit.carbox.CBCore.v;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m641O8oO888(int i7) {
        return String.format(Locale.CHINA, "com.carbit.carboxcore.proxy.TransparentProxyActivity$P%d", Integer.valueOf(i7));
    }

    public static String Oo0(int i7) {
        return String.format(Locale.CHINA, "com.carbit.carboxcore.proxy.ProxyPendingActivity$P%d", Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static String m643O(int i7) {
        return String.format(Locale.CHINA, "com.carbit.carboxcore.proxy.ProxyService$P%d", Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static String m644O8(int i7) {
        return String.format(Locale.CHINA, "com.carbit.carboxcore.proxy.ProxyActivity$P%d", Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static String m646Ooo(int i7) {
        return com.carbit.carboxcore.IL1Iii.Oo() + ":p" + i7;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static String m647o0o0(int i7) {
        return String.format(Locale.CHINA, "%s.proxy_content_provider_%d", com.carbit.carboxcore.IL1Iii.Oo(), Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static String m648oO(int i7) {
        return String.format(Locale.CHINA, "com.carbit.carboxcore.proxy.ProxyJobService$P%d", Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m640O8oO888() {
        return com.carbit.carboxcore.IL1Iii.Oo() + ".system.SystemCallProvider";
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static String m645Ooo() {
        return com.carbit.carboxcore.IL1Iii.Oo() + ".provider.FileProvider";
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m642O8oO888(String str) {
        return m640O8oO888().equals(str) || str.contains("proxy_content_provider_");
    }
}
