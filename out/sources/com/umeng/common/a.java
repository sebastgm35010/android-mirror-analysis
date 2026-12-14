package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f46697a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f46698b = "umeng+";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f46699c = "ek__id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f46700d = "ek_key";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f46701e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f46702f = ay.b().b(ay.f45997n);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f46703g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f46704h;

    private a() {
    }

    public static a a() {
        if (f46704h == null) {
            synchronized (a.class) {
                try {
                    if (f46704h == null) {
                        f46704h = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f46704h;
    }

    private String c(String str) {
        String string = "";
        try {
            String strSubstring = str.substring(1, 9);
            StringBuilder sb = new StringBuilder();
            for (int i7 = 0; i7 < strSubstring.length(); i7++) {
                char cCharAt = strSubstring.charAt(i7);
                if (!Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                    sb.append(0);
                } else {
                    sb.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                }
            }
            string = sb.toString();
            return string + new StringBuilder(string).reverse().toString();
        } catch (Throwable unused) {
            return string;
        }
    }

    public String b(String str) {
        String str2;
        try {
            return TextUtils.isEmpty(f46697a) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f46697a.getBytes()));
        } catch (Exception unused) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败!");
            String str3 = null;
            if (TextUtils.isEmpty(f46701e)) {
                return null;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试");
            try {
                String str4 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f46701e.getBytes()));
                try {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                    return str4;
                } catch (Exception unused2) {
                    str3 = str4;
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
                    try {
                        String str5 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f46703g.getBytes()));
                        try {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
                            return str5;
                        } catch (Throwable unused3) {
                            str2 = str5;
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                            return str2;
                        }
                    } catch (Throwable unused4) {
                        str2 = str3;
                    }
                }
            } catch (Exception unused5) {
            }
        }
    }

    public void a(Context context) {
        try {
            if (TextUtils.isEmpty(f46697a)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(context, f46699c);
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    f46701e = c(multiProcessSP);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>> primaryKey: " + f46701e);
                }
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f46702f, 0);
                if (sharedPreferences != null) {
                    f46703g = sharedPreferences.getString(f46699c, null);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程备份秘钥：主进程key: " + f46703g);
                }
                f46697a = c(UMUtils.genId());
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>> 正式秘钥：key: " + f46697a);
            }
        } catch (Throwable unused) {
        }
    }

    public String a(String str) {
        try {
            return TextUtils.isEmpty(f46697a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f46697a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
