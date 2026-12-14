package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class GoogleMapSdkBridge {
    private static final String TAG = "GoogleMapSdkBridge";
    private static boolean enableGoogleMap = false;
    public static boolean isShowGoogleThirdView = false;
    private static GoogleMapSdkBridge sInstance;

    static {
        try {
            L.d(TAG, "support GOOGLEMAP");
            enableGoogleMap = true;
        } catch (ClassNotFoundException unused) {
            L.d(TAG, "NOT SUPPORT GOOGLEMAP");
            enableGoogleMap = false;
        }
    }

    public static GoogleMapSdkBridge getInstance() {
        if (sInstance == null) {
            synchronized (GoogleMapSdkBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new GoogleMapSdkBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public boolean enableGoogleMap() {
        return enableGoogleMap;
    }
}
