package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44929a = "h";

    public static String a(String str) {
        Context contextA = c.a();
        if (contextA == null) {
            return "";
        }
        try {
            return contextA.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e7) {
            g.b(f44929a, "getVersion NameNotFoundException : " + e7.getMessage());
            return "";
        } catch (Exception e8) {
            g.b(f44929a, "getVersion: " + e8.getMessage());
            return "";
        } catch (Throwable unused) {
            g.b(f44929a, "throwable");
            return "";
        }
    }

    public static int b(String str) {
        Context contextA = c.a();
        if (contextA == null) {
            return 0;
        }
        try {
            return contextA.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            g.b(f44929a, "getVersion NameNotFoundException");
            return 0;
        } catch (Exception e7) {
            g.b(f44929a, "getVersion: " + e7.getMessage());
            return 0;
        }
    }
}
