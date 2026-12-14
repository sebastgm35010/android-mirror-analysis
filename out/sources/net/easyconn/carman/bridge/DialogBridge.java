package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class DialogBridge implements DialogBridgeInterface {
    private static final String TAG = "DialogBridge";
    private static DialogBridgeInterface sInstance;
    private DialogBridgeInterface mImpl;

    private DialogBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (DialogBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static DialogBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (DialogBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DialogBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.DialogBridgeInterface
    public void showFloatToast(String str) {
        DialogBridgeInterface dialogBridgeInterface = this.mImpl;
        if (dialogBridgeInterface != null) {
            dialogBridgeInterface.showFloatToast(str);
        }
    }

    @Override // net.easyconn.carman.bridge.DialogBridgeInterface
    public boolean showPermissionDialog(String str, String str2, i2.h hVar) {
        DialogBridgeInterface dialogBridgeInterface = this.mImpl;
        if (dialogBridgeInterface != null) {
            return dialogBridgeInterface.showPermissionDialog(str, str2, hVar);
        }
        return false;
    }
}
