package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class VmFloatBridge implements VmFloatBridgeInterface {
    private static final String TAG = "FloatBridge";
    private static VmFloatBridgeInterface sInstance;
    private VmFloatBridgeInterface mImpl;

    private VmFloatBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (VmFloatBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static VmFloatBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (VmFloatBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new VmFloatBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.VmFloatBridgeInterface
    public boolean isFloatMirror() {
        VmFloatBridgeInterface vmFloatBridgeInterface = this.mImpl;
        if (vmFloatBridgeInterface != null) {
            return vmFloatBridgeInterface.isFloatMirror();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VmFloatBridgeInterface
    public void setFloatMirror(boolean z6) {
        VmFloatBridgeInterface vmFloatBridgeInterface = this.mImpl;
        if (vmFloatBridgeInterface != null) {
            vmFloatBridgeInterface.setFloatMirror(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.VmFloatBridgeInterface
    public void syncFloatMirrorState(boolean z6) {
        VmFloatBridgeInterface vmFloatBridgeInterface = this.mImpl;
        if (vmFloatBridgeInterface != null) {
            vmFloatBridgeInterface.syncFloatMirrorState(z6);
        }
    }
}
