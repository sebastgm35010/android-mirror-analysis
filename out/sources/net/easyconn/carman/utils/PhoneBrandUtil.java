package net.easyconn.carman.utils;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes8.dex */
public class PhoneBrandUtil {
    public static final String TAG = "PhoneBrandUtil";

    public static String getOriginalBrand() {
        return Build.MANUFACTURER;
    }

    public static String getPhoneBrand() {
        String str = Build.MANUFACTURER;
        String upperCase = str.toUpperCase();
        L.d(TAG, "getPhoneBrand() brand:" + str);
        if (upperCase.equals(Base64Encoder.decode("7n5WrZ5O"))) {
            return upperCase.toLowerCase();
        }
        if (upperCase.equals(Base64Encoder.decode("H5WwHwLL"))) {
            return upperCase.toLowerCase();
        }
        if (upperCase.equals(Base64Encoder.decode("rJn/HwLL"))) {
            return upperCase.toLowerCase();
        }
        if (upperCase.equals(Base64Encoder.decode("tBnWHZvO"))) {
            return "mi";
        }
        return upperCase.equals(Base64Encoder.decode("HZ+02B352wLL")) ? upperCase.toLowerCase() : "other";
    }

    public static String getProject(Context context) {
        String packageName = context.getPackageName();
        if ("com.oplus.ocar".equals(packageName)) {
            return Base64Encoder.decode("H5WwHwLL");
        }
        if (net.easyconn.carman.common.a.f54093d.contains(packageName)) {
            return "DEMO";
        }
        if ("com.caigetuxun.app.gugu".contains(packageName)) {
            return "LXJC01";
        }
        if ("cn.com.changan.cvim".contains(packageName)) {
            return "CARJ03";
        }
        if ("com.lifan.pfmoto".contains(packageName)) {
            return "LIF03";
        }
        if ("com.baicorv.yueyequan_link".contains(packageName)) {
            return "BJYY01";
        }
        if ("com.yadea.smartmotoen".contains(packageName)) {
            return "YADI03";
        }
        if ("com.bjev.arcfox".contains(packageName)) {
            return "BQ02";
        }
        return "com.segway.orv".contains(packageName) ? "SGW01" : packageName;
    }
}
