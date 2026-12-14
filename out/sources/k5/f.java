package k5;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import l2.z;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.mirror.MirrorGoogleCard;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PendingIntentUtil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f48713a = "AppCommonUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f48714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List f48715c = Arrays.asList("com.autonavi.minimap", "com.autonavi.amapauto", "com.baidu.BaiduMap", "com.tencent.map", "com.baidu.navi", "com.autonavi.xmgd.navigator");

    public static AppInfo f(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            if (applicationInfo == null) {
                return null;
            }
            AppInfo appInfo = new AppInfo();
            appInfo.setPackage_name(applicationInfo.packageName);
            appInfo.setName(applicationInfo.loadLabel(packageManager).toString().trim());
            appInfo.setIs_landscape_srceen(1);
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(applicationInfo.packageName, 0);
                appInfo.setVersionCode(packageInfo.versionCode);
                appInfo.setVersionName(packageInfo.versionName);
            } catch (PackageManager.NameNotFoundException e7) {
                e7.printStackTrace();
            }
            return appInfo;
        } catch (Exception unused) {
            L.p(f48713a, "package :" + str + " not found !");
            return null;
        }
    }

    public static String g(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationInfo(str, 0).loadLabel(packageManager).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            AppInfo appInfoB = g5.f.D().B(str);
            if (appInfoB != null) {
                return appInfoB.getName();
            }
            return null;
        }
    }

    public static boolean h(String str, Context context) {
        return (TextUtils.isEmpty(str) || context == null || context.getPackageManager().getLaunchIntentForPackage(str) == null) ? false : true;
    }

    public static synchronized boolean i(String str, Context context) {
        String str2;
        if (!TextUtils.isEmpty(str) && context != null) {
            List listZ = g5.f.D().z();
            if (listZ != null) {
                Iterator it = listZ.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                    if (activityInfo != null && (str2 = activityInfo.packageName) != null && str2.equalsIgnoreCase(str)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(BaseActivity baseActivity, String str, MediaProjection mediaProjection, int i7) {
        L.d(f48713a, "startMediaProjectionService result :" + mediaProjection + " code:" + i7);
        if (-1 != i7 || mediaProjection == null) {
            return;
        }
        o(baseActivity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(String str) {
        o0.z().C0(true);
        DrivingModeUtils.setMirrorFrom(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(PendingIntent pendingIntent, BaseActivity baseActivity, BaseActivity baseActivity2, Runnable runnable) {
        try {
            pendingIntent.send();
            if (!baseActivity.x()) {
                f48714b = System.currentTimeMillis();
            }
            baseActivity2.G(runnable);
        } catch (PendingIntent.CanceledException e7) {
            L.e(f48713a, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(BaseActivity baseActivity, Runnable runnable, MediaProjection mediaProjection, int i7) {
        L.d(f48713a, "startMediaProjectionService by niProduct result :" + mediaProjection + " code:" + i7);
        if (mediaProjection == null || -1 != i7) {
            v.j("请允许投屏权限后重试");
        } else {
            baseActivity.I(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(String str, BaseActivity baseActivity) {
        o0.z().C0(true);
        DrivingModeUtils.setMirrorFrom(str);
        q(baseActivity, str);
    }

    public static void o(BaseActivity baseActivity, String str) {
        p(baseActivity, str, null, null);
    }

    public static void p(final BaseActivity baseActivity, final String str, Uri uri, String str2) {
        if (baseActivity == null) {
            L.d(f48713a, "openApp context null");
            return;
        }
        if (z.k()) {
            v.e(R.string.not_support_operation_unlock_screen);
            return;
        }
        baseActivity.J(str);
        if (!baseActivity.y() && baseActivity.w()) {
            HashMap map = new HashMap();
            map.put("mirror_source", str);
            map.put("Mirror_Thirdapp_hengshuping", g5.i.a().b(str) ? "横屏" : "竖屏");
            if (!o0.z().l()) {
                b0 b0VarM = h0.k(baseActivity).m();
                if (!baseActivity.x() && b0VarM.n()) {
                    v.j(String.format(baseActivity.getString(R.string.switch_front_and_retry), baseActivity.getString(R.string.app_name)));
                    return;
                }
                v.e(R.string.please_allow_request_of_permission);
                baseActivity.B();
                baseActivity.L(new z0() { // from class: k5.a
                    @Override // net.easyconn.carman.common.base.z0
                    public final void a(MediaProjection mediaProjection, int i7) {
                        f.j(baseActivity, str, mediaProjection, i7);
                    }
                });
                return;
            }
        }
        L.d(f48713a, "open pkg = " + str);
        b0 b0VarM2 = h0.k(baseActivity).m();
        if (b0VarM2.n() && b0VarM2.k0() && !Config.isSdk()) {
            Intent launchIntentForPackage = baseActivity.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                l2.e.c(baseActivity, "打开app失败");
            } else {
                launchIntentForPackage.setFlags(270532608);
                if (str2 != null) {
                    launchIntentForPackage.setAction(str2);
                }
                if (uri != null) {
                    launchIntentForPackage.setData(uri);
                }
                final PendingIntent activity = PendingIntentUtil.getActivity(baseActivity.getApplicationContext(), 0, launchIntentForPackage, 0);
                BacKMirrorTools.INSTANCE.stopSafeDriveOverlay();
                final Runnable runnable = new Runnable() { // from class: k5.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.k(str);
                    }
                };
                final Runnable runnable2 = new Runnable() { // from class: k5.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.l(activity, baseActivity, baseActivity, runnable);
                    }
                };
                if (o0.z().l()) {
                    baseActivity.runOnUiThread(runnable2);
                } else {
                    baseActivity.B();
                    baseActivity.L(new z0() { // from class: k5.d
                        @Override // net.easyconn.carman.common.base.z0
                        public final void a(MediaProjection mediaProjection, int i7) {
                            f.m(baseActivity, runnable2, mediaProjection, i7);
                        }
                    });
                }
            }
        } else {
            Intent launchIntentForPackage2 = baseActivity.getPackageManager().getLaunchIntentForPackage(str);
            baseActivity.J(str);
            BacKMirrorTools.INSTANCE.stopSafeDriveOverlay();
            if (launchIntentForPackage2 != null) {
                if (Build.VERSION.SDK_INT > 31 && TextUtils.equals(str, MirrorGoogleCard.PACKAGE_NAME) && str2 != null && uri != null) {
                    launchIntentForPackage2 = new Intent();
                    launchIntentForPackage2.addCategory("android.intent.category.BROWSABLE");
                    launchIntentForPackage2.setAction(str2);
                    launchIntentForPackage2.setData(uri);
                }
                launchIntentForPackage2.setFlags(270532608);
                PendingIntent activity2 = PendingIntentUtil.getActivity(baseActivity.getApplicationContext(), 0, launchIntentForPackage2, 0);
                Runnable runnable3 = new Runnable() { // from class: k5.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.n(str, baseActivity);
                    }
                };
                try {
                    boolean zI = o0.I();
                    L.d(f48713a, "moveTaskToBack = isDataReceiving:" + zI);
                    if (h0.k(baseActivity).m().n() || zI) {
                        if (!baseActivity.x()) {
                            f48714b = System.currentTimeMillis();
                        }
                        baseActivity.G(runnable3);
                    }
                    activity2.send(0);
                } catch (Exception e7) {
                    L.e(f48713a, Arrays.toString(e7.getStackTrace()));
                    baseActivity.F(runnable3);
                }
            }
        }
        if (!b0VarM2.n() || b0VarM2.m0()) {
            return;
        }
        b0VarM2.C0("openApp", MusicPlayerStatusManager.isOriginalPlaying());
    }

    public static void q(Activity activity, String str) {
        int i7 = 200;
        if (!g5.f.D().H() && g5.i.a().b(str)) {
            i7 = 100;
        }
        k2.b.q(i7, activity);
    }
}
