package net.easyconn.carman.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class SpeechHelper extends BaseHelper {
    private static final String TAG = "SpeechHelper";
    public static final LinkedHashSet<String[]> mSpeechMap = new LinkedHashSet<>();
    public static final String[] GOOGLE_ASSISTANT = {"google assistant", "com.google.android.apps.googleassistant"};
    public static final String[] VOICESEARCH = {"voice search", "com.google.android.voicesearch"};
    public static final String[] GOOGLE_QUICK_SEARCH = {"google", "com.google.android.googlequicksearchbox"};

    public static ArrayList<PackageInfo> getAvailableSpeech(Context context) {
        try {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
            if (installedPackages == null || installedPackages.size() <= 0) {
                L.d(TAG, "packageInfos is empty!");
                return null;
            }
            ArrayList<PackageInfo> arrayList = new ArrayList<>();
            LinkedHashSet<String[]> linkedHashSet = mSpeechMap;
            if (linkedHashSet.size() == 0) {
                linkedHashSet.add(GOOGLE_ASSISTANT);
                linkedHashSet.add(VOICESEARCH);
                linkedHashSet.add(GOOGLE_QUICK_SEARCH);
            }
            for (String[] strArr : linkedHashSet) {
                PackageInfo packageInfoIsAppInstalled = BaseHelper.isAppInstalled(installedPackages, strArr[1]);
                L.d(TAG, "check package " + strArr[1] + " install :" + packageInfoIsAppInstalled);
                if (packageInfoIsAppInstalled != null) {
                    if (VOICESEARCH[1].equalsIgnoreCase(strArr[1])) {
                        L.d(TAG, "skip1 :" + strArr[1]);
                    } else {
                        arrayList.add(packageInfoIsAppInstalled);
                    }
                }
            }
            return arrayList;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return null;
        }
    }
}
