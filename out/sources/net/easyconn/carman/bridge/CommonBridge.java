package net.easyconn.carman.bridge;

import android.view.View;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class CommonBridge implements CommonBridgeInterface {
    private static CommonBridgeInterface sInstance;
    private CommonBridgeInterface mImpl;

    public CommonBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (CommonBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e("CommonBridge", String.format("not support %s", str));
        }
    }

    public static CommonBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (CommonBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CommonBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.CommonBridgeInterface
    public View.OnClickListener wrapSingleClickListener(View.OnClickListener onClickListener) {
        CommonBridgeInterface commonBridgeInterface = this.mImpl;
        return commonBridgeInterface != null ? commonBridgeInterface.wrapSingleClickListener(onClickListener) : onClickListener;
    }
}
