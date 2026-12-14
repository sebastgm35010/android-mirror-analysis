package f2;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.LocaleList;
import android.os.Process;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.Locale;
import java.util.UUID;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f47438a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f47439b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f47440c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f47441d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f47442e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f47443f = "";

    public static String a(Context context) {
        String strD = d();
        int iC = c();
        return String.format("V:%s(%s)-%s-%s", strD, Integer.valueOf(iC), BuildConfigBridge.getImpl().getBuildHash().toLowerCase(), BuildConfigBridge.getImpl().getEnvironment().a());
    }

    public static int b() {
        if (f47442e <= 0) {
            try {
                Application applicationA = x.a();
                if (applicationA != null) {
                    f47442e = applicationA.getPackageManager().getPackageInfo(applicationA.getPackageName(), 0).applicationInfo.targetSdkVersion;
                }
            } catch (PackageManager.NameNotFoundException e7) {
                L.e("AppUtil", e7);
            }
        }
        L.d("AppUtil", "getAppTargetSdkVersion: " + f47442e);
        return f47442e;
    }

    public static int c() {
        if (f47441d <= 0) {
            try {
                Application applicationA = x.a();
                if (applicationA != null) {
                    f47441d = applicationA.getPackageManager().getPackageInfo(applicationA.getPackageName(), 0).versionCode;
                }
            } catch (PackageManager.NameNotFoundException e7) {
                L.e("AppUtil", e7);
            }
        }
        return f47441d;
    }

    public static String d() {
        String str = f47440c;
        if (str == null || str.length() <= 0) {
            try {
                Application applicationA = x.a();
                if (applicationA != null) {
                    f47440c = applicationA.getPackageManager().getPackageInfo(applicationA.getPackageName(), 0).versionName;
                }
            } catch (PackageManager.NameNotFoundException e7) {
                L.e("AppUtil", e7);
            }
        }
        String str2 = f47440c;
        return str2 == null ? "" : str2;
    }

    public static String e(Application application) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) application.getSystemService(EasyDriveProp.ACTIVITY);
        String str = "";
        if (activityManager != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    str = runningAppProcessInfo.processName;
                }
            }
        }
        return str;
    }

    public static String f() {
        return j() ? "Harmony" : AnalyticsConstants.SDK_TYPE;
    }

    public static String g(Context context) {
        synchronized (f47439b) {
            try {
                if (b.e().r()) {
                    return Base64Encoder.decode("5dGdZiZMZlRC4=XY4Tvn4M5nFM9B4YwCWM0oWdRzZ6Zm5lG3");
                }
                String str = f47438a;
                if (str != null && str.length() > 0) {
                    return f47438a;
                }
                String string = SpUtil.getString(context, "imei", "");
                f47438a = string;
                if (!TextUtils.isEmpty(string)) {
                    return f47438a;
                }
                if (TextUtils.isEmpty(f47438a)) {
                    f47438a = UUID.randomUUID().toString();
                }
                SpUtil.put(context, "imei", f47438a);
                String str2 = f47438a;
                if (str2 == null) {
                    str2 = "";
                }
                return str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String h(Context context) {
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        Locale locale = locales.size() > 0 ? locales.get(0) : null;
        return locale != null ? locale.toString() : Locale.CHINA.toString();
    }

    public static String i() {
        Application applicationA;
        String str = f47443f;
        if ((str == null || str.length() <= 0) && (applicationA = x.a()) != null) {
            f47443f = applicationA.getPackageName();
        }
        String str2 = f47443f;
        return str2 == null ? "" : str2;
    }

    private static boolean j() {
        try {
            Class.forName("ohos.utils.system.SystemCapability");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static void k(Context context, String str) {
        f47438a = str;
        SpUtil.put(context, "imei", str);
    }
}
