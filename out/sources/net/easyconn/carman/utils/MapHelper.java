package net.easyconn.carman.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import net.easyconn.carman.mirror.MirrorGoogleCard;

/* JADX INFO: loaded from: classes8.dex */
public class MapHelper extends BaseHelper {
    public static final String EVENT_NAV_APP_CHANGE = "event_nav_app_change";
    public static final String EVENT_NAV_MAP_SELECT = "EVENT_NAV_MAP_SELECT";
    private static final String TAG = "MapHelper";
    public static boolean isOpenGoogleTime = false;
    public static final LinkedHashSet<String[]> mMapMap = new LinkedHashSet<>();
    public static final String[] RU_YANDEX_YANDEXMAPS = {"yandex map", "ru.yandex.yandexmaps"};
    public static final String[] COM_WAZE = {"waze", "com.waze"};
    public static final String[] COM_GOOGLE_ANDROID_APPS_MAPS = {"google maps", MirrorGoogleCard.PACKAGE_NAME};

    public static boolean checkShowMapSelectDialog(Context context) {
        if (z2.m.c()) {
            return true;
        }
        ArrayList<PackageInfo> availableMap = getAvailableMap(context);
        if (availableMap != null && !availableMap.isEmpty()) {
            if (availableMap.size() != 1) {
                return true;
            }
            SpUtil.put(context, "which_map", availableMap.get(0).packageName);
            BaseHelper.openApp(context, availableMap.get(0).packageName);
            return false;
        }
        LinkedHashSet<String[]> linkedHashSet = mMapMap;
        if (linkedHashSet.size() == 0) {
            l2.e.b(context, net.easyconn.carman.common.R.string.no_map_app);
        } else {
            Iterator<String[]> it = linkedHashSet.iterator();
            String str = it.hasNext() ? it.next()[0] : "";
            String string = context.getString(net.easyconn.carman.common.R.string.no_app_please_install);
            try {
                string = string.replace("%%", str);
            } catch (Exception e7) {
                L.e(TAG, e7);
            }
            l2.e.c(context, string);
        }
        return false;
    }

    public static ArrayList<PackageInfo> getAvailableMap(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
            if (installedPackages == null || installedPackages.size() <= 0) {
                return null;
            }
            ArrayList<PackageInfo> arrayList = new ArrayList<>();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Uri uri = Uri.parse("geo:0,0");
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    if (!resolveInfo.activityInfo.packageName.startsWith("net.easyconn")) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        linkedHashSet.add(new String[]{activityInfo.name, activityInfo.packageName});
                    }
                }
            }
            LinkedHashSet<String[]> linkedHashSet2 = mMapMap;
            if (linkedHashSet2.size() != 0) {
                Iterator<String[]> it = linkedHashSet2.iterator();
                while (it.hasNext()) {
                    PackageInfo packageInfoIsAppInstalled = BaseHelper.isAppInstalled(installedPackages, it.next()[1]);
                    if (packageInfoIsAppInstalled != null) {
                        arrayList.add(packageInfoIsAppInstalled);
                    }
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    PackageInfo packageInfoIsAppInstalled2 = BaseHelper.isAppInstalled(installedPackages, ((String[]) it2.next())[1]);
                    if (packageInfoIsAppInstalled2 != null) {
                        arrayList.add(packageInfoIsAppInstalled2);
                    }
                }
            }
            return arrayList;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    public static boolean isGoogleMap() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), EVENT_NAV_MAP_SELECT, false);
    }
}
