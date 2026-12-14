package com.google.android.libraries.navigation.internal.gi;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f25006a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f25007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f25008c;

    static {
        String[] strArr = {"com.google.android.geo.API_KEY", "com.google.android.maps.v2.API_KEY"};
        f25007b = strArr;
        f25008c = strArr[0];
    }

    public static String a(Signature signature) {
        byte[] bArrDigest;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            if (messageDigest != null && (bArrDigest = messageDigest.digest(signature.toByteArray())) != null) {
                char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
                int length = bArrDigest.length;
                StringBuilder sb = new StringBuilder(length + length);
                for (byte b7 : bArrDigest) {
                    sb.append(cArr[(b7 >> 4) & 15]);
                    sb.append(cArr[b7 & 15]);
                }
                return sb.toString();
            }
        } catch (NoSuchAlgorithmException unused) {
        }
        return null;
    }

    public static String b(PackageManager packageManager, String str) {
        Signature[] signatureArr;
        Signature signature;
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length != 0 && (signature = signatureArr[0]) != null) {
                return a(signature);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public final synchronized String c(Context context, String str) {
        String string;
        try {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                string = null;
                if (applicationInfo.metaData != null) {
                    String[] strArr = f25007b;
                    int i7 = 0;
                    for (int i8 = 0; i8 < 2; i8++) {
                        String str2 = strArr[i8];
                        if (applicationInfo.metaData.containsKey(str2)) {
                            string = applicationInfo.metaData.getString(str2);
                            i7++;
                        }
                    }
                    if (i7 > 1) {
                        throw new RuntimeException("The API key can only be specified once. It is recommended that you use the meta-data tag with the name: " + f25008c + " in the <application> element of AndroidManifest.xml");
                    }
                }
                if (string == null) {
                    throw new RuntimeException("API key not found.  Check that <meta-data android:name=\"" + f25008c + "\" android:value=\"your API key\"/> is in the <application> element of AndroidManifest.xml");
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
