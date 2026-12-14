package net.easyconn.carman.bridge;

import androidx.annotation.NonNull;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MotoCustomMadeBridge implements MotorCustomMadeBridgeInterface {
    private static final String TAG = "MotoCustomMadeBridge";
    private static MotorCustomMadeBridgeInterface sInstance;
    private MotorCustomMadeBridgeInterface mImpl;

    private MotoCustomMadeBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (MotorCustomMadeBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    @NonNull
    public static MotorCustomMadeBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (MotoCustomMadeBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MotoCustomMadeBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.MotorCustomMadeBridgeInterface
    public boolean isSupportBaiduCar() {
        MotorCustomMadeBridgeInterface motorCustomMadeBridgeInterface = this.mImpl;
        if (motorCustomMadeBridgeInterface != null) {
            return motorCustomMadeBridgeInterface.isSupportBaiduCar();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.MotorCustomMadeBridgeInterface
    public boolean isSupportBaiduMoto() {
        MotorCustomMadeBridgeInterface motorCustomMadeBridgeInterface = this.mImpl;
        if (motorCustomMadeBridgeInterface != null) {
            return motorCustomMadeBridgeInterface.isSupportBaiduMoto();
        }
        return false;
    }
}
