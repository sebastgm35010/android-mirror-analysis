package com.google.android.libraries.navigation.internal.aad;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Scanner;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6125a = "y";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f6126b = new y();

    private y() {
    }

    public static boolean b() {
        try {
            return n.a();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(Context context) {
        FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        if (systemAvailableFeatures != null && (systemAvailableFeatures.length) > 0) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                if (featureInfo.name == null && featureInfo.reqGlEsVersion >= 131072) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    static final Process d(String str) {
        try {
            int i7 = 0;
            Process processExec = Runtime.getRuntime().exec(new String[]{"/system/bin/getprop", str});
            do {
                try {
                    try {
                        if (processExec.exitValue() != 0) {
                            break;
                        }
                        return processExec;
                    } catch (IllegalThreadStateException unused) {
                        Thread.sleep(5L);
                        i7 += 5;
                    }
                } catch (InterruptedException unused2) {
                    p.f(f6125a, 5);
                    return null;
                }
            } while (i7 < 1000);
            p.f(f6125a, 5);
            return null;
        } catch (IOException unused3) {
            p.f(f6125a, 5);
            return null;
        }
    }

    public final String a(String str, String str2) {
        String property = System.getProperty(str);
        if (property == null) {
            Process processD = d(str);
            property = null;
            if (processD != null) {
                w wVar = w.f6123a;
                StrictMode.ThreadPolicy threadPolicyA = wVar.a();
                try {
                    Scanner scannerUseDelimiter = new Scanner(processD.getInputStream(), "UTF-8").useDelimiter("\n");
                    try {
                        property = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : null;
                        scannerUseDelimiter.close();
                        wVar.d(threadPolicyA);
                    } catch (Throwable th) {
                        if (scannerUseDelimiter != null) {
                            try {
                                scannerUseDelimiter.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    w.f6123a.d(threadPolicyA);
                    throw th3;
                }
            }
        }
        return property != null ? property : str2;
    }
}
