package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.net.URL;

/* JADX INFO: loaded from: classes7.dex */
public class bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f46111a = "resolve.umeng.com";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f46112b = 15000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static bl f46113c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile int f46114d = -1;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final bh f46115a = new bh();

        private a() {
        }
    }

    public static bh a() {
        return a.f46115a;
    }

    private String c() {
        if (f46113c == null) {
            f46113c = bl.b();
        }
        bj bjVar = new bj("https://resolve.umeng.com/resolve", bj.a.GET, null, f46113c);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 发送domain下发请求。");
        return bjVar.a(15000, "");
    }

    public synchronized boolean b() {
        try {
            if (f46114d < 0) {
                String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), "cj_domain", "0");
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> cj_domain读取值：" + strImprintProperty);
                if ("1".equalsIgnoreCase(strImprintProperty)) {
                    f46114d = 1;
                } else {
                    f46114d = 0;
                }
            }
            return f46114d <= 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    private bh() {
    }

    public synchronized String a(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        c();
        String strC = bl.b().c();
        if (!TextUtils.isEmpty(strC)) {
            str2 = "https://" + strC + "/" + str;
        }
        return str2;
    }

    private static String c(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return "https://" + str + "/" + str2;
        }
        return "";
    }

    public static String b(String str) {
        try {
            String strC = c(str);
            return str.substring(str.indexOf(strC) + strC.length() + 1);
        } catch (Throwable unused) {
            return "";
        }
    }
}
