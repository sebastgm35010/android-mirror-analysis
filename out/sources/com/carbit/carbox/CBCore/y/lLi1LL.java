package com.carbit.carbox.CBCore.y;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lLi1LL {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IBinder m785O8oO888(Intent intent, String str) {
        Bundle bundleExtra = intent.getBundleExtra(str);
        if (bundleExtra != null) {
            return m786O8oO888(bundleExtra, "binder");
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IBinder m786O8oO888(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m787O8oO888(Intent intent, String str, IBinder iBinder) {
        Bundle bundle = new Bundle();
        m788O8oO888(bundle, "binder", iBinder);
        intent.putExtra(str, bundle);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m788O8oO888(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
        com.carbit.carbox.CBCore.o0.ILil.f514O8.m121O8oO888(bundle, str, iBinder);
    }
}
