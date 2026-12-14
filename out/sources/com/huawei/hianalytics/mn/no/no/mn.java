package com.huawei.hianalytics.mn.no.no;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class mn {

    /* JADX INFO: renamed from: com.huawei.hianalytics.mn.no.no.mn$mn, reason: collision with other inner class name */
    static class C0147mn extends Exception {
        C0147mn(String str) {
            super(str);
        }
    }

    private static Object mn(Class cls, String str, Class[] clsArr, Object[] objArr) throws C0147mn {
        String str2;
        if (cls == null) {
            throw new C0147mn("class is null in invokeStaticFun");
        }
        if (clsArr == null) {
            if (objArr != null) {
                throw new C0147mn("paramsType is null, but params is not null");
            }
        } else {
            if (objArr == null) {
                throw new C0147mn("paramsType or params should be same");
            }
            if (clsArr.length != objArr.length) {
                throw new C0147mn("paramsType len:" + clsArr.length + " should equal params.len:" + objArr.length);
            }
        }
        try {
            try {
                return cls.getMethod(str, clsArr).invoke(null, objArr);
            } catch (IllegalAccessException unused) {
                str2 = "invokeStaticFun(): method invoke Exception!";
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", str2);
                return null;
            } catch (IllegalArgumentException unused2) {
                str2 = "invokeStaticFun(): Illegal Argument!";
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", str2);
                return null;
            } catch (InvocationTargetException unused3) {
                str2 = "invokeStaticFun(): Invocation Target Exception!";
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", str2);
                return null;
            }
        } catch (NoSuchMethodException unused4) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
        }
    }

    public static String no() {
        String strMn = mn("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id", "");
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "SystemPropertiesEx: get rom_ver: ".concat(String.valueOf(strMn)));
        if (!TextUtils.isEmpty(strMn)) {
            return strMn;
        }
        String str = Build.DISPLAY;
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "SystemProperties: get rom_ver: ".concat(String.valueOf(str)));
        return str;
    }

    @SuppressLint({"HardwareIds"})
    public static String op(Context context) {
        return context == null ? "" : Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    public static String pq(Context context) {
        Bundle bundle;
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("CHANNEL")) == null) {
                return "Unknown";
            }
            String string = obj.toString();
            return string.length() > 256 ? "Unknown" : string;
        } catch (PackageManager.NameNotFoundException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "getChannel(): The packageName is not correct!");
            return "Unknown";
        }
    }

    private static Object mn(String str, String str2, Class[] clsArr, Object[] objArr) {
        String str3;
        try {
            return mn(Class.forName(str), str2, clsArr, objArr);
        } catch (C0147mn unused) {
            str3 = "invokeStaticFun(): Static function call Exception ";
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", str3);
            return null;
        } catch (ClassNotFoundException unused2) {
            str3 = "invokeStaticFun() Not found class!";
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", str3);
            return null;
        }
    }

    public static String no(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(mn(context), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "getVersion(): The package name is not correct!");
            return "";
        }
    }

    public static String mn() {
        return mn("ro.build.version.emui", "");
    }

    public static String mn(Context context) {
        return context == null ? "" : context.getPackageName();
    }

    public static String mn(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        String strMn = mn("android.os.SystemProperties", str, str2);
        return TextUtils.isEmpty(strMn) ? mn("com.huawei.android.os.SystemPropertiesEx", str, str2) : strMn;
    }

    private static String mn(String str, String str2, String str3) {
        Object objMn = mn(str, "get", new Class[]{String.class, String.class}, new Object[]{str2, str3});
        return objMn != null ? (String) objMn : str3;
    }
}
