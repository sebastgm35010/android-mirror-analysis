package com.carbit.carbox.CBCore.y;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class iILLL1 {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ContentProviderClient m777O8oO888(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ContentProviderClient m778O8oO888(Context context, Uri uri, int i7) {
        ContentProviderClient contentProviderClientM777O8oO888 = m777O8oO888(context, uri);
        if (contentProviderClientM777O8oO888 == null) {
            int i8 = 0;
            while (i8 < i7 && contentProviderClientM777O8oO888 == null) {
                SystemClock.sleep(400L);
                i8++;
                contentProviderClientM777O8oO888 = m777O8oO888(context, uri);
            }
        }
        return contentProviderClientM777O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Bundle m779O8oO888(Context context, Uri uri, String str, String str2, Bundle bundle, int i7) throws IllegalAccessException {
        ContentProviderClient contentProviderClientM778O8oO888 = m778O8oO888(context, uri, i7);
        try {
            try {
                if (contentProviderClientM778O8oO888 == null) {
                    throw new IllegalAccessException();
                }
                Bundle bundleCall = contentProviderClientM778O8oO888.call(str, str2, bundle);
                m780O8oO888(contentProviderClientM778O8oO888);
                return bundleCall;
            } catch (RemoteException e7) {
                LlLLL.m698Ooo("ContentProviderCompat", "client.call", e7);
                throw new IllegalAccessException(e7.getMessage());
            }
        } catch (Throwable th) {
            m780O8oO888(contentProviderClientM778O8oO888);
            throw th;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m780O8oO888(ContentProviderClient contentProviderClient) {
        if (contentProviderClient != null) {
            try {
                contentProviderClient.close();
            } catch (Exception unused) {
            }
        }
    }
}
