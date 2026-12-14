package com.carbit.carbox.CBCore.x;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import java.util.Objects;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m678O8oO888(ActivityInfo activityInfo) {
        if (activityInfo.launchMode != 3) {
            String str = activityInfo.taskAffinity;
            if (str == null && activityInfo.applicationInfo.taskAffinity == null) {
                return activityInfo.packageName;
            }
            return str != null ? str : activityInfo.applicationInfo.taskAffinity;
        }
        return "-SingleInstance-" + activityInfo.packageName + "/" + activityInfo.name;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m682Ooo(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null || com.carbit.carbox.CBCore.a.IL1Iii.m46oO() == null) {
            return false;
        }
        return component.getPackageName().equals(com.carbit.carbox.CBCore.a.IL1Iii.m46oO());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m680O8oO888(Intent intent, Intent intent2) {
        if (intent == null || intent2 == null) {
            return true;
        }
        if (!Objects.equals(intent.getAction(), intent2.getAction()) || !Objects.equals(intent.getData(), intent2.getData()) || !Objects.equals(intent.getType(), intent2.getType())) {
            return false;
        }
        String packageName = intent.getPackage();
        if (packageName == null && intent.getComponent() != null) {
            packageName = intent.getComponent().getPackageName();
        }
        String packageName2 = intent2.getPackage();
        if (packageName2 == null && intent2.getComponent() != null) {
            packageName2 = intent2.getComponent().getPackageName();
        }
        if (Objects.equals(packageName, packageName2) && Objects.equals(intent.getComponent(), intent2.getComponent())) {
            return Objects.equals(intent.getCategories(), intent2.getCategories());
        }
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m679O8oO888(Intent intent) {
        return "application/vnd.android.package-archive".equals(intent.getType());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m681O8oO888(Intent[] intentArr) {
        for (Intent intent : intentArr) {
            if (!m682Ooo(intent)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ComponentName m677O8oO888(ComponentInfo componentInfo) {
        return new ComponentName(componentInfo.packageName, componentInfo.name);
    }
}
