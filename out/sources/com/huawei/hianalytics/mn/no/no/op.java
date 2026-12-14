package com.huawei.hianalytics.mn.no.no;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes5.dex */
public class op {
    private static String mn(int i7, String str) {
        switch (i7) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return (str.equalsIgnoreCase("TD-SCDMA") || str.equalsIgnoreCase("WCDMA") || str.equalsIgnoreCase("CDMA2000")) ? "3G" : str;
        }
    }

    public static String mn(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "not have network state phone permission!");
            return "";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            return "";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "WIFI";
        }
        if (activeNetworkInfo.getType() == 0) {
            String subtypeName = activeNetworkInfo.getSubtypeName();
            com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "Network getSubtypeName : ".concat(String.valueOf(subtypeName)));
            return mn(activeNetworkInfo.getSubtype(), subtypeName);
        }
        if (activeNetworkInfo.getType() != 16) {
            return "";
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "type name = ".concat("COMPANION_PROXY"));
        return "COMPANION_PROXY";
    }
}
