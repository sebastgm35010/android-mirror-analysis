package com.carbit.carbox.CBCore.y;

import android.app.ActivityManager;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.carbit.carbox.CBCore.x.lLi1LL;
import java.util.Locale;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lIiI {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ActivityManager.TaskDescription m781O8oO888(ActivityManager.TaskDescription taskDescription) {
        String label = taskDescription.getLabel();
        Bitmap icon = taskDescription.getIcon();
        if (label != null && icon != null) {
            return taskDescription;
        }
        String strM783O8oO888 = m783O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), m784Ooo());
        Drawable drawableM782O8oO888 = m782O8oO888();
        if (drawableM782O8oO888 == null) {
            return taskDescription;
        }
        int launcherLargeIconSize = ((ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY)).getLauncherLargeIconSize();
        return new ActivityManager.TaskDescription(strM783O8oO888, lLi1LL.m730O8oO888(drawableM782O8oO888, launcherLargeIconSize, launcherLargeIconSize), taskDescription.getPrimaryColor());
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static CharSequence m784Ooo() {
        try {
            PackageManager packageManagerM802O8O00oo = com.carbit.carboxcore.IL1Iii.m802O8O00oo();
            return packageManagerM802O8O00oo.getApplicationLabel(packageManagerM802O8O00oo.getApplicationInfo(com.carbit.carbox.CBCore.a.IL1Iii.m46oO(), 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Drawable m782O8oO888() {
        try {
            return com.carbit.carboxcore.IL1Iii.m802O8O00oo().getApplicationIcon(com.carbit.carbox.CBCore.a.IL1Iii.m46oO());
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m783O8oO888(int i7, CharSequence charSequence) {
        return String.format(Locale.CHINA, "[CB%d]%s", Integer.valueOf(i7), charSequence);
    }
}
