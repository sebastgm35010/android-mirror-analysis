package net.easyconn.carman.bridge;

import com.carbit.map.sdk.CarbitMapSDK;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MapBoxNaviBridge {
    private static final String TAG = "MapBoxNaviBridge";
    private static boolean enableMapBox;
    private static MapBoxNaviBridge instance;

    static {
        try {
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            L.d(TAG, "support MAPBOX");
            enableMapBox = true;
        } catch (ClassNotFoundException unused) {
            L.d(TAG, "NOT SUPPORT MAPBOX");
            enableMapBox = false;
        }
    }

    public static synchronized MapBoxNaviBridge getInstance() {
        try {
            if (instance == null) {
                instance = new MapBoxNaviBridge();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public boolean enableMapBox() {
        return enableMapBox;
    }
}
