package net.easyconn.carman.common.base;

import android.net.wifi.WifiManager;
import android.os.Build;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b3 {
    public static boolean a() {
        boolean z6 = SpUtil.getBoolean(x.a(), "wifi_direct_check_5g", false);
        L.d("WifiDirectUtil", "getCheckState:" + z6);
        return z6;
    }

    public static boolean b() {
        if (!SpUtil.getBoolean(x.a(), "wifi_direct_check_5g", false)) {
            L.d("WifiDirectUtil", "no need to check 5g support");
            return true;
        }
        boolean zD = d();
        L.d("WifiDirectUtil", "isEnable:" + zD);
        return zD;
    }

    public static void c(boolean z6) {
        L.d("WifiDirectUtil", "setCheckState:" + z6);
        if (BuildConfigBridge.getImpl().isMotoTool()) {
            z6 = false;
        }
        SpUtil.put(x.a(), "wifi_direct_check_5g", Boolean.valueOf(z6));
    }

    public static boolean d() {
        WifiManager wifiManager = (WifiManager) x.a().getSystemService("wifi");
        boolean zIs5GHzBandSupported = wifiManager != null ? wifiManager.is5GHzBandSupported() : false;
        L.d("WifiDirectUtil", "sdk:" + Build.VERSION.SDK_INT + ", support5G:" + zIs5GHzBandSupported);
        return zIs5GHzBandSupported;
    }
}
