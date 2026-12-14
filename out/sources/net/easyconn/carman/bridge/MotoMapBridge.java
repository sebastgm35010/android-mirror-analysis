package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MotoMapBridge implements MotoMapBridgeInterface {
    private static final String TAG = "BuildConfigBridge";
    private static MotoMapBridgeInterface sInstance;
    private MotoMapBridgeInterface mImpl;

    private MotoMapBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (MotoMapBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static MotoMapBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (MotoMapBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MotoMapBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.MotoMapBridgeInterface
    public int getLicenseState() {
        MotoMapBridgeInterface motoMapBridgeInterface = this.mImpl;
        if (motoMapBridgeInterface != null) {
            return motoMapBridgeInterface.getLicenseState();
        }
        return 1;
    }

    @Override // net.easyconn.carman.bridge.MotoMapBridgeInterface
    public void setupLicense(String str, String str2, MotoMapBridgeInterface.OnResultCallBack onResultCallBack) {
        MotoMapBridgeInterface motoMapBridgeInterface = this.mImpl;
        if (motoMapBridgeInterface != null) {
            motoMapBridgeInterface.setupLicense(str, str2, onResultCallBack);
        }
    }

    @Override // net.easyconn.carman.bridge.MotoMapBridgeInterface
    public void unBindDevice(String str, MotoMapBridgeInterface.OnResultCallBack onResultCallBack) {
        MotoMapBridgeInterface motoMapBridgeInterface = this.mImpl;
        if (motoMapBridgeInterface != null) {
            motoMapBridgeInterface.unBindDevice(str, onResultCallBack);
        }
    }
}
