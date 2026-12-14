package net.easyconn.carman.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class LogUtil {
    public static final String TAG = "LogUtil";
    private static boolean sEnableLog = false;
    private static net.easyconn.carman.sdk_communication.a0 sPxcForAutoTest = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).l();

    public static void LOG(String str, @Nullable String str2) {
        if ((sEnableLog || sPxcForAutoTest.n()) && str2 != null && str2.length() > 0) {
            L.d(str, str2);
        }
    }

    public static void LOG_FORMAT_JSON(int i7, String str, String str2, @Nullable JSONObject jSONObject) {
        if (sEnableLog || sPxcForAutoTest.n()) {
            String formatJson = getFormatJson(jSONObject);
            if (TextUtils.isEmpty(formatJson)) {
                L.log(i7, str, str2);
                return;
            }
            int length = formatJson.length();
            if (length < 3200) {
                L.log(i7, str, str2 + "\n" + formatJson);
                return;
            }
            L.log(i7, str, str2);
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8 + 3200;
                L.log(i7, str, length <= i9 ? formatJson.substring(i8) : formatJson.substring(i8, i9));
                i8 = i9;
            }
        }
    }

    public static void enableLog(boolean z6) {
        sEnableLog = z6;
    }

    private static String getFormatJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        try {
            return jSONObject.toString(2);
        } catch (JSONException e7) {
            L.e(TAG, e7);
            return "";
        }
    }

    public static void LOG(int i7, String str, String str2) {
        if (sEnableLog || sPxcForAutoTest.n()) {
            L.log(i7, str, str2);
        }
    }
}
