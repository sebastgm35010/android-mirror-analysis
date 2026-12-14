package net.easyconn.carman.bridge;

import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public class PictureBridge implements PictureBridgeInterface {
    private static final String TAG = "PictureBridge";
    private static PictureBridgeInterface sInstance;
    private PictureBridgeInterface mImpl;

    private PictureBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (PictureBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            Log.e(TAG, String.format("not support %s", str));
        }
    }

    public static PictureBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (PictureBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new PictureBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.PictureBridgeInterface
    public void showToast(String str) {
        PictureBridgeInterface pictureBridgeInterface = this.mImpl;
        if (pictureBridgeInterface != null) {
            pictureBridgeInterface.showToast(str);
        }
    }
}
