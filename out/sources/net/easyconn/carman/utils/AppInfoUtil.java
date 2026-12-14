package net.easyconn.carman.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.format.Formatter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class AppInfoUtil {
    private static final String TAG = "AppInfoUtil";

    public static long getAvailRam(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        L.d(TAG, "getAvailRam: " + memoryInfo.availMem);
        return memoryInfo.availMem;
    }

    public static String getAvailRamStr(Context context) {
        String fileSize = Formatter.formatFileSize(net.easyconn.carman.common.base.x.a(), getAvailRam(context));
        L.d(TAG, "getAvailRamStr: " + fileSize);
        return fileSize;
    }

    public static JSONObject getPhoneInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("VERSION.MANUFACTURER", Build.MANUFACTURER);
            jSONObject.put("VERSION.BRAND", Build.BRAND);
            jSONObject.put("MODEL", Build.MODEL);
            jSONObject.put("VERSION.SDK_INT", Build.VERSION.SDK_INT);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    public static CharSequence getSelfAppName(Context context) {
        if (context == null) {
            try {
                context = net.easyconn.carman.common.base.x.a();
                L.ps(TAG, "getSelfAppName mContext == null");
            } catch (PackageManager.NameNotFoundException e7) {
                L.e(TAG, "getSelfAppName e = " + e7);
                return null;
            }
        }
        PackageManager packageManager = context.getPackageManager();
        return packageManager.getApplicationInfo(context.getPackageName(), 0).loadLabel(packageManager);
    }

    public static long getTotalRam() {
        String str = null;
        try {
            FileReader fileReader = new FileReader("/proc/meminfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader, 4096);
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                if (line.contains("MemTotal")) {
                    String[] strArrSplit = line.split("\\s+");
                    if (strArrSplit.length < 2) {
                        break;
                    }
                    str = strArrSplit[1];
                    break;
                }
            }
            bufferedReader.close();
            fileReader.close();
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        long j7 = str != null ? Long.parseLong(str) : 0L;
        L.d(TAG, "getTotalRam: " + j7);
        return j7;
    }
}
