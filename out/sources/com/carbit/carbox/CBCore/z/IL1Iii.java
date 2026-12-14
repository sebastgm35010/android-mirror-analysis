package com.carbit.carbox.CBCore.z;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.carbit.carbox.CBCore.y.iILLL1;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Bundle m791O8oO888(String str, Context context, String str2, String str3, Bundle bundle, int i7) throws IllegalAccessException {
        return iILLL1.m779O8oO888(context, Uri.parse("content://" + str), str2, str3, bundle, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Bundle m792O8oO888(String str, String str2, String str3, Bundle bundle) {
        try {
            return m791O8oO888(str, com.carbit.carboxcore.IL1Iii.m79800oOOo(), str2, str3, bundle, 5);
        } catch (IllegalAccessException e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
