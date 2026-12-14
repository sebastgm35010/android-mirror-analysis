package com.carbit.carbox.CBCore.d;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final HashSet<String> f208O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final HashSet<String> f209Ooo;

    static {
        HashSet<String> hashSet = new HashSet<>();
        f208O8oO888 = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        f209Ooo = hashSet2;
        hashSet.add("com.android.vending");
        hashSet2.add("com.google.android.gms");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m159O8oO888(String str) {
        return f208O8oO888.contains(str) || f209Ooo.contains(str);
    }
}
