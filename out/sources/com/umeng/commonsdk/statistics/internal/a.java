package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.huawei.hms.framework.common.ContainerUtils;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f47031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47033c;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.internal.a$a, reason: collision with other inner class name */
    private static class C0194a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f47034a = new a();

        private C0194a() {
        }
    }

    public static a a(Context context) {
        if (f47031a == null && context != null) {
            f47031a = context.getApplicationContext();
        }
        return C0194a.f47034a;
    }

    private void f(String str) {
        try {
            this.f47032b = str.replaceAll("&=", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).replaceAll("&&", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).replaceAll("==", "/") + "/" + AnalyticsConstants.SDK_TYPE + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + HelperUtils.getUmengMD5(UMUtils.getAppkey(f47031a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f47031a, th);
        }
    }

    private void g(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] strArrSplit = str2.split("&=");
            StringBuilder sb = new StringBuilder();
            sb.append(bc.aW);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    String strSubstring = str3.substring(0, 2);
                    if (strSubstring.endsWith(ContainerUtils.KEY_VALUE_DELIMITER)) {
                        strSubstring = strSubstring.replace(ContainerUtils.KEY_VALUE_DELIMITER, "");
                    }
                    sb.append(strSubstring);
                }
            }
            this.f47033c = sb.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f47031a, th);
        }
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aO);
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aJ);
    }

    public boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aM);
    }

    public void e(String str) {
        String strSubstring = str.substring(0, str.indexOf(95));
        g(strSubstring);
        f(strSubstring);
    }

    private a() {
        this.f47032b = null;
        this.f47033c = null;
    }

    public String b() {
        return this.f47032b;
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aB);
    }

    public String a() {
        return this.f47033c;
    }
}
