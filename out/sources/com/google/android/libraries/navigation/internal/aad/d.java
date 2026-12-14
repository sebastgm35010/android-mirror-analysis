package com.google.android.libraries.navigation.internal.aad;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6088a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    public static final String[] f6089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public static final String f6090c;

    static {
        String[] strArr = {"com.google.android.geo.API_KEY", "com.google.android.maps.v2.API_KEY"};
        f6089b = strArr;
        f6090c = strArr[0];
    }

    @VisibleForTesting
    public d() {
    }

    @Nullable
    public static String a(PackageManager packageManager, String str) {
        Signature[] signatureArr;
        byte[] bArrDigest;
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length != 0) {
                Signature signature = signatureArr[0];
                if (signature != null) {
                    byte[] byteArray = signature.toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    if (messageDigest != null && (bArrDigest = messageDigest.digest(byteArray)) != null) {
                        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
                        int length = bArrDigest.length;
                        StringBuilder sb = new StringBuilder(length + length);
                        for (byte b7 : bArrDigest) {
                            sb.append(cArr[(b7 >> 4) & 15]);
                            sb.append(cArr[b7 & 15]);
                        }
                        return sb.toString();
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
        }
        return null;
    }

    public final synchronized String b(Context context, String str) {
        String string;
        try {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                string = null;
                if (applicationInfo.metaData != null) {
                    String[] strArr = f6089b;
                    int i7 = 0;
                    for (int i8 = 0; i8 < 2; i8++) {
                        String str2 = strArr[i8];
                        if (applicationInfo.metaData.containsKey(str2)) {
                            string = applicationInfo.metaData.getString(str2);
                            i7++;
                        }
                    }
                    if (i7 > 1) {
                        throw new RuntimeException("The API key can only be specified once. It is recommended that you use the meta-data tag with the name: " + f6090c + " in the <application> element of AndroidManifest.xml");
                    }
                }
                if (string == null) {
                    throw new RuntimeException("API key not found.  Check that <meta-data android:name=\"" + f6090c + "\" android:value=\"your API key\"/> is in the <application> element of AndroidManifest.xml");
                }
            } catch (PackageManager.NameNotFoundException e7) {
                throw new AssertionError(e7);
            }
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }
}
