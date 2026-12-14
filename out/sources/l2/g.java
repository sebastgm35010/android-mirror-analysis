package l2;

import android.accessibilityservice.AccessibilityService;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.jaredrummler.android.processes.AndroidProcesses;
import com.jaredrummler.android.processes.models.AndroidAppProcess;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.BackgroundStartActivity;
import net.easyconn.carman.common.base.BaseProjectableActivity;
import net.easyconn.carman.common.base.MainBaseActivity;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PendingIntentUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f53269a = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Activity f53270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Activity f53271c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static UsageStatsManager f53273e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Field f53275g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static List f53272d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f53274f = "";

    static {
        try {
            f53275g = UsageStats.class.getField("mLastEvent");
        } catch (NoSuchFieldException e7) {
            L.e(f53269a, e7);
        }
    }

    private static synchronized List a(Context context) {
        if (f53272d.isEmpty()) {
            try {
                PackageManager packageManager = context.getPackageManager();
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                for (int i7 = 0; i7 < listQueryIntentActivities.size(); i7++) {
                    f53272d.add(listQueryIntentActivities.get(i7).activityInfo.packageName);
                }
            } catch (Exception e7) {
                L.e(f53269a, e7);
            }
        }
        return f53272d;
    }

    public static Activity b() {
        return f53270b;
    }

    public static ComponentName c(Context context) {
        Intent intent = new Intent("net.easyconn.carman.action.home");
        intent.setPackage(context.getPackageName());
        ComponentName componentNameResolveActivity = intent.resolveActivity(context.getPackageManager());
        L.d(f53269a, "componentName" + componentNameResolveActivity);
        return componentNameResolveActivity;
    }

    private static int d(UsageStats usageStats) {
        Field field = f53275g;
        if (field != null) {
            return field.getInt(usageStats);
        }
        return 0;
    }

    public static synchronized String e(Context context) {
        try {
            try {
                if (f53273e == null) {
                    try {
                        f53273e = (UsageStatsManager) context.getSystemService("usagestats");
                    } catch (Throwable th) {
                        L.e(f53269a, th);
                    }
                }
                if (f53273e == null) {
                    String strF = f(context);
                    f53274f = strF;
                    if (strF == null || strF.length() == 0) {
                        f53274f = g(context);
                    }
                    return f53274f;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<UsageStats> listQueryUsageStats = f53273e.queryUsageStats(4, jCurrentTimeMillis - 60000, jCurrentTimeMillis);
                int i7 = 0;
                if (listQueryUsageStats != null && !listQueryUsageStats.isEmpty()) {
                    long lastTimeUsed = 0;
                    for (UsageStats usageStats : listQueryUsageStats) {
                        if (usageStats != null && usageStats.getLastTimeUsed() <= jCurrentTimeMillis && usageStats.getLastTimeUsed() > lastTimeUsed && d(usageStats) == 1) {
                            i7++;
                            lastTimeUsed = usageStats.getLastTimeUsed();
                            f53274f = usageStats.getPackageName();
                        }
                    }
                }
                L.i(f53269a, "foreground app package name is: " + f53274f + ",foreground count is:" + i7);
                return f53274f;
            } catch (Throwable th2) {
                L.e(f53269a, th2);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    private static String f(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            List<AndroidAppProcess> runningForegroundApps = AndroidProcesses.getRunningForegroundApps(context);
            if (runningForegroundApps == null) {
                L.d(f53269a, "cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return "";
            }
            for (AndroidAppProcess androidAppProcess : runningForegroundApps) {
                if (androidAppProcess.foreground && !context.getPackageName().equals(androidAppProcess.getPackageName())) {
                    String str = f53269a;
                    L.p(str, "5.0 " + androidAppProcess.getPackageName());
                    String packageName = androidAppProcess.getPackageName();
                    L.d(str, "cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return packageName;
                }
            }
            L.d(f53269a, "cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return "";
        } catch (Throwable th) {
            L.d(f53269a, "cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            throw th;
        }
    }

    private static String g(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        ComponentName componentName = activityManager != null ? activityManager.getRunningTasks(1).get(0).topActivity : null;
        if (componentName == null) {
            return "";
        }
        L.p(f53269a, "<5.0 " + componentName.getPackageName());
        return componentName.getPackageName();
    }

    public static String h(AccessibilityService accessibilityService) {
        if (accessibilityService == null) {
            return "";
        }
        AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        if (rootInActiveWindow != null) {
            return rootInActiveWindow.getPackageName().toString();
        }
        List<AccessibilityWindowInfo> windows = accessibilityService.getWindows();
        if (windows == null) {
            return "";
        }
        Iterator<AccessibilityWindowInfo> it = windows.iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo anchor = it.next().getAnchor();
            if (anchor != null) {
                return anchor.getPackageName().toString();
            }
        }
        return "";
    }

    public static Activity i() {
        return f53271c;
    }

    public static boolean j(Context context) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            return appOpsManager != null && appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName()) == 0;
        } catch (Exception e7) {
            L.e(f53269a, e7);
            return false;
        }
    }

    public static boolean k() {
        Activity activity = f53270b;
        if (activity != null) {
            if (activity instanceof BaseProjectableActivity) {
                return ((BaseProjectableActivity) activity).x();
            }
            if (activity instanceof MainBaseActivity) {
                return ((MainBaseActivity) activity).f54154b;
            }
        }
        return false;
    }

    public static boolean l(Context context, String str) {
        boolean z6;
        boolean z7;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            z6 = false;
            z7 = z6;
        } else {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (it.hasNext()) {
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    String[] strArr = next.pkgList;
                    if (str.equalsIgnoreCase((strArr == null || strArr.length <= 0) ? "" : strArr[0])) {
                        if (next.importance == 100) {
                            z6 = true;
                            z7 = z6;
                        } else {
                            z6 = true;
                            z7 = false;
                        }
                    }
                } else {
                    z6 = false;
                    z7 = z6;
                }
            }
        }
        if (!z6 && activityManager != null) {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            String packageName = runningTasks.get(0).topActivity.getPackageName();
            if (runningTasks.size() > 0 && str.equalsIgnoreCase(packageName)) {
                return true;
            }
        }
        return z7;
    }

    public static boolean m(Context context) {
        Activity activity = f53270b;
        if (activity != null) {
            if (activity instanceof BaseProjectableActivity) {
                return ((BaseProjectableActivity) activity).x();
            }
            boolean z6 = activity instanceof MainBaseActivity;
        }
        return false;
    }

    public static boolean n(Context context) {
        try {
            List<String> listA = a(context);
            String strE = e(context);
            if (strE != null && strE.length() > 0) {
                L.d(f53269a, "lastPackage " + strE);
                for (String str : listA) {
                    if (strE.equalsIgnoreCase(str)) {
                        L.d(f53269a, "getLastRunningPackage " + str);
                        return true;
                    }
                }
                return false;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager != null ? activityManager.getRunningTasks(1) : null;
            if (runningTasks != null && runningTasks.size() > 0) {
                String packageName = runningTasks.get(0).topActivity.getPackageName();
                L.d(f53269a, "packageName " + packageName);
                if (TextUtils.isEmpty(packageName)) {
                    return false;
                }
                for (int i7 = 0; i7 < listA.size(); i7++) {
                    if (((String) listA.get(i7)).equals(packageName)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            L.e(f53269a, th);
            return false;
        }
    }

    public static boolean o(Context context, AccessibilityService accessibilityService) {
        List listA = a(context);
        String strH = h(accessibilityService);
        if (strH != null && strH.length() > 0) {
            L.v(f53269a, "getTopPackageName " + strH);
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                if (strH.equalsIgnoreCase((String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void p(Context context) {
        L.ps(f53269a, "moveToFront");
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(100);
        Activity activityP = net.easyconn.carman.b.n().p();
        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
            if (runningTaskInfo.topActivity.getPackageName().equals(context.getPackageName())) {
                String[] strArr = {"android.permission.REORDER_TASKS"};
                if (ContextCompat.checkSelfPermission(context, "android.permission.REORDER_TASKS") != 0) {
                    if (activityP == null) {
                        break;
                    }
                    ActivityCompat.requestPermissions(activityP, strArr, 10016);
                    break;
                }
                activityManager.moveTaskToFront(runningTaskInfo.id, 1);
                break;
            }
        }
        Intent intent = new Intent();
        intent.setComponent(c(context));
        intent.setFlags(270532608);
        try {
            PendingIntentUtil.getActivity(context.getApplicationContext(), 0, intent, 134217728).send();
        } catch (PendingIntent.CanceledException e7) {
            L.e(f53269a, e7);
        }
    }

    public static void q(String str) {
        L.ps(f53269a, "moveToFrontNew: " + str);
        Activity activityP = net.easyconn.carman.b.n().p();
        if (activityP == null) {
            activityP = net.easyconn.carman.b.n().o();
        }
        BackgroundStartActivity.a(activityP, null);
    }

    public static void r(Activity activity) {
        f53270b = activity;
    }

    public static void s(String str) {
        f53274f = str;
    }

    public static void t(Activity activity) {
        f53271c = activity;
    }

    public static void u(Context context, Intent intent) {
        if (z.j() || z.i()) {
            L.e(f53269a, "skip start Activity when phone is locked!" + intent);
            z.l();
            return;
        }
        if ((context instanceof Activity) && Build.VERSION.SDK_INT >= 26) {
            z.p((Activity) context);
        }
        if (intent.getComponent() == null) {
            intent.setComponent(new ComponentName(context.getPackageName(), "net.easyconn.carman.HomeActivity"));
        }
        intent.setFlags(270532608);
        try {
            PendingIntentUtil.getActivity(context.getApplicationContext(), 0, intent, 134217728).send();
        } catch (PendingIntent.CanceledException e7) {
            L.e(f53269a, e7);
        }
    }
}
