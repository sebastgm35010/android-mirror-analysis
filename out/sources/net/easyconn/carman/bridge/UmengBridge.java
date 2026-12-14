package net.easyconn.carman.bridge;

import android.content.Context;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class UmengBridge implements UmengBridgeInterface {
    private static final String TAG = "UmengBridge";
    private static UmengBridgeInterface sInstance;
    private UmengBridgeInterface mImpl;

    private UmengBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (UmengBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static UmengBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (UmengBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new UmengBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void agree(Context context) {
        UmengBridgeInterface umengBridgeInterface = this.mImpl;
        if (umengBridgeInterface != null) {
            umengBridgeInterface.agree(context);
        }
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void init(Context context) {
        UmengBridgeInterface umengBridgeInterface = this.mImpl;
        if (umengBridgeInterface != null) {
            umengBridgeInterface.init(context);
        }
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void preInit(Context context) {
        UmengBridgeInterface umengBridgeInterface = this.mImpl;
        if (umengBridgeInterface != null) {
            umengBridgeInterface.preInit(context);
        }
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void release() {
        UmengBridgeInterface umengBridgeInterface = this.mImpl;
        if (umengBridgeInterface != null) {
            umengBridgeInterface.release();
            this.mImpl = null;
        }
        sInstance = null;
    }
}
