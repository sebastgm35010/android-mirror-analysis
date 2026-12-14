package com.carbit.carbox.CBCore.y;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.carbit.carbox.CBCore.x.lLi1LL;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m746O8oO888(Activity activity) {
        Bitmap bitmapM730O8oO888;
        Context baseContext = activity.getBaseContext();
        try {
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(com.carbit.carbox.CBCore.x0.IL1Iii.f904.m128Ooo());
            if (typedArrayObtainStyledAttributes != null) {
                if (typedArrayObtainStyledAttributes.getBoolean(com.carbit.carbox.CBCore.x0.IL1Iii.f895o0o8.m128Ooo().intValue(), false)) {
                    activity.getWindow().setBackgroundDrawable(WallpaperManager.getInstance(activity).getDrawable());
                }
                if (typedArrayObtainStyledAttributes.getBoolean(com.carbit.carbox.CBCore.x0.IL1Iii.f893O80Oo0O.m128Ooo().intValue(), false)) {
                    activity.getWindow().addFlags(1024);
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (IL.m761o0o0()) {
            Intent intent = activity.getIntent();
            ApplicationInfo applicationInfo = baseContext.getApplicationInfo();
            PackageManager packageManager = activity.getPackageManager();
            if (intent == null || !activity.isTaskRoot()) {
                return;
            }
            try {
                String strM783O8oO888 = lIiI.m783O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), applicationInfo.loadLabel(packageManager));
                Drawable drawableM747Ooo = m747Ooo(activity);
                if (drawableM747Ooo != null) {
                    int launcherLargeIconSize = ((ActivityManager) baseContext.getSystemService(EasyDriveProp.ACTIVITY)).getLauncherLargeIconSize();
                    bitmapM730O8oO888 = lLi1LL.m730O8oO888(drawableM747Ooo, launcherLargeIconSize, launcherLargeIconSize);
                } else {
                    bitmapM730O8oO888 = null;
                }
                activity.setTaskDescription(new ActivityManager.TaskDescription(strM783O8oO888, bitmapM730O8oO888));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Drawable m747Ooo(Activity activity) {
        PackageManager packageManager = activity.getPackageManager();
        try {
            Drawable activityIcon = packageManager.getActivityIcon(activity.getComponentName());
            if (activityIcon != null) {
                return activityIcon;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return activity.getApplicationInfo().loadIcon(packageManager);
    }
}
