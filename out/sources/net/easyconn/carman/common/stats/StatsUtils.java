package net.easyconn.carman.common.stats;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import f2.a;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class StatsUtils {
    public static final String TAG = "StatsUtils";
    public static String mChannel;

    private StatsUtils() {
    }

    @Nullable
    public static String getChannelName(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (!TextUtils.isEmpty(mChannel)) {
            return mChannel;
        }
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("CARBIT_CHANNEL")) {
                return null;
            }
            return applicationInfo.metaData.get("CARBIT_CHANNEL").toString();
        } catch (PackageManager.NameNotFoundException e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    public static JSONObject getDeviceInfo(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("imei", a.g(context));
            return jSONObject;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    public static void setChannel(String str) {
        mChannel = str;
    }
}
