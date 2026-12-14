package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import net.easyconn.carman.utils.RomUtils;

/* JADX INFO: loaded from: classes7.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f45960a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f45961b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f45962c = "hw_sc.build.platform.version";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f45963d = "ro.build.version.emui";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f45964e = "ro.build.version.magic";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f45965f = "ro.miui.ui.version.name";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f45966g = "ro.build.version.opporom";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f45967h = "ro.vivo.os.name";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f45968i = "ro.vivo.os.version";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f45969j = "ro.build.version.oplusrom";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f45970k = "ro.rom.version";

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(f45960a)) {
            e(str);
        }
        return f45961b;
    }

    public static String c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").toUpperCase();
    }

    private static String d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    private static void e(String str) {
        try {
            switch (c(str)) {
                case "HUAWEI":
                    if (!a()) {
                        f45960a = RomUtils.ROM_EMUI;
                        f45961b = d(f45963d);
                        break;
                    } else {
                        f45961b = d(f45962c);
                        f45960a = "HarmonyOS";
                        break;
                    }
                    break;
                case "HONOR":
                    if (!TextUtils.isEmpty(d(f45964e))) {
                        f45960a = "MagicUI";
                        f45961b = d(f45964e);
                        break;
                    } else {
                        f45960a = RomUtils.ROM_EMUI;
                        f45961b = d(f45963d);
                        break;
                    }
                    break;
                case "XIAOMI":
                case "REDMI":
                    f45960a = RomUtils.ROM_MIUI;
                    f45961b = d(f45965f);
                    break;
                case "REALME":
                case "OPPO":
                    f45960a = "ColorOS";
                    f45961b = d(f45966g);
                    break;
                case "VIVO":
                    f45960a = "Funtouch";
                    f45961b = d(f45968i);
                    break;
                case "ONEPLUS":
                    f45960a = "HydrogenOS";
                    String strD = d(f45970k);
                    if (TextUtils.isEmpty(strD)) {
                        f45960a = "ColorOS";
                        strD = d(f45969j);
                    }
                    f45961b = strD;
                    break;
                default:
                    f45960a = AnalyticsConstants.SDK_TYPE;
                    f45961b = Build.VERSION.RELEASE;
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(f45960a)) {
            e(str);
        }
        return f45960a;
    }
}
