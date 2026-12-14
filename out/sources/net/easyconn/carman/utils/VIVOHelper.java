package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class VIVOHelper {
    public static Intent applyIntent(Context context) {
        List<Intent> listIntentList = intentList(context);
        if (listIntentList.isEmpty()) {
            return null;
        }
        for (Intent intent : listIntentList) {
            if (canQueryIntent(context, intent)) {
                return intent;
            }
        }
        return null;
    }

    @SuppressLint({"WrongConstant"})
    private static boolean canQueryIntent(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 4096).size() > 0;
    }

    public static boolean checkPermission(Context context) {
        return getFloatPermissionStatus(context) == 0;
    }

    private static int getFloatPermissionStatus(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        String packageName = context.getPackageName();
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.iqoo.secure.provider.secureprovider/allowfloatwindowapp"), null, "pkgname = ?", new String[]{packageName}, null);
        if (cursorQuery == null) {
            return getFloatPermissionStatus2(context);
        }
        cursorQuery.getColumnNames();
        if (!cursorQuery.moveToFirst()) {
            cursorQuery.close();
            return getFloatPermissionStatus2(context);
        }
        int i7 = cursorQuery.getInt(cursorQuery.getColumnIndex("currentlmode"));
        cursorQuery.close();
        return i7;
    }

    private static int getFloatPermissionStatus2(Context context) {
        String packageName = context.getPackageName();
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/float_window_apps"), null, "pkgname = ?", new String[]{packageName}, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                int i7 = cursorQuery.getInt(cursorQuery.getColumnIndex("currentmode"));
                cursorQuery.close();
                return i7;
            }
            cursorQuery.close();
        }
        return 1;
    }

    private static List<Intent> intentList(Context context) {
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent();
        intent.putExtra("packagename", context.getPackageName());
        intent.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity"));
        arrayList.add(intent);
        Intent intent2 = new Intent();
        intent2.putExtra("packagename", context.getPackageName());
        intent2.setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.FloatWindowManager"));
        arrayList.add(intent2);
        Intent intent3 = new Intent();
        intent3.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.PurviewTabActivity"));
        arrayList.add(intent3);
        Intent intent4 = new Intent();
        intent4.setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.MainActivity"));
        arrayList.add(intent4);
        Intent intent5 = new Intent();
        intent5.setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.MainGuideActivity"));
        arrayList.add(intent5);
        return arrayList;
    }
}
