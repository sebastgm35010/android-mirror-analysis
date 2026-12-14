package net.easyconn.carman.bridge;

import android.content.Context;
import androidx.annotation.NonNull;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class RotationBridge implements RotationBridgeInterface {
    private static final String TAG = "BuildConfigBridge";
    private static RotationBridgeInterface sInstance;
    private RotationBridgeInterface mImpl;

    private RotationBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (RotationBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static RotationBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (RotationBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new RotationBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.RotationBridgeInterface
    public void addPhoneRotationChangedCallback(@NonNull Context context, @NonNull RotationBridgeInterface.OnPhoneRotationChangedCallback onPhoneRotationChangedCallback) {
        RotationBridgeInterface rotationBridgeInterface = this.mImpl;
        if (rotationBridgeInterface != null) {
            rotationBridgeInterface.addPhoneRotationChangedCallback(context, onPhoneRotationChangedCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.RotationBridgeInterface
    public void removePhoneRotationChangedCallback(@NonNull RotationBridgeInterface.OnPhoneRotationChangedCallback onPhoneRotationChangedCallback) {
        RotationBridgeInterface rotationBridgeInterface = this.mImpl;
        if (rotationBridgeInterface != null) {
            rotationBridgeInterface.removePhoneRotationChangedCallback(onPhoneRotationChangedCallback);
        }
    }
}
