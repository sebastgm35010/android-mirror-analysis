package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class AMapReflectBridge implements AMapReflectBridgeInterface {
    private static AMapReflectBridgeInterface sInstance;
    private AMapReflectBridgeInterface mImpl;

    public AMapReflectBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (AMapReflectBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e("AMapReflectBridge", String.format("not support %s", str));
        }
    }

    public static AMapReflectBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (AMapReflectBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AMapReflectBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.AMapReflectBridgeInterface
    public String getClassName() {
        AMapReflectBridgeInterface aMapReflectBridgeInterface = this.mImpl;
        if (aMapReflectBridgeInterface != null) {
            return aMapReflectBridgeInterface.getClassName();
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.AMapReflectBridgeInterface
    public int getMapCrossOverlayRes_amap_navi_vector3d_arrow_in() {
        AMapReflectBridgeInterface aMapReflectBridgeInterface = this.mImpl;
        if (aMapReflectBridgeInterface != null) {
            return aMapReflectBridgeInterface.getMapCrossOverlayRes_amap_navi_vector3d_arrow_in();
        }
        return 0;
    }

    @Override // net.easyconn.carman.bridge.AMapReflectBridgeInterface
    public String getPackagePreFix() {
        AMapReflectBridgeInterface aMapReflectBridgeInterface = this.mImpl;
        if (aMapReflectBridgeInterface != null) {
            return aMapReflectBridgeInterface.getPackagePreFix();
        }
        return null;
    }
}
