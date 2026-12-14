package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class BMapEngineBridge implements BMapEngineBridgeInterface {
    private static final String TAG = "BaiduBridge";
    private BMapEngineBridgeInterface mImpl;

    private static class BMapEngineBridgeHolder {
        private static final BMapEngineBridge INSTANCE = new BMapEngineBridge();

        private BMapEngineBridgeHolder() {
        }
    }

    public BMapEngineBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (BMapEngineBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static BMapEngineBridge getImpl() {
        return BMapEngineBridgeHolder.INSTANCE;
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void fullView() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.fullView();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public boolean getRoadCondition() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            return bMapEngineBridgeInterface.getRoadCondition();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void hideBaiduMapView() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.hideBaiduMapView();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public boolean isBaiduMapViewShow() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            return bMapEngineBridgeInterface.isBaiduMapViewShow();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public boolean isMapPhoneOnMax() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            return bMapEngineBridgeInterface.isMapPhoneOnMax();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public boolean isMapPhoneOnMin() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            return bMapEngineBridgeInterface.isMapPhoneOnMin();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public boolean isMapVirtualOnMax() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            return bMapEngineBridgeInterface.isMapVirtualOnMax();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public boolean isMapVirtualOnMin() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            return bMapEngineBridgeInterface.isMapVirtualOnMin();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void onTraffic(boolean z6) {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.onTraffic(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void setCarVisual(int i7) {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.setCarVisual(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void setLockView(boolean z6) {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.setLockView(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void setRoadCondition(boolean z6) {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.setRoadCondition(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void showBaiduMapContainer() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.showBaiduMapContainer();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void showBaiduMapView() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.showBaiduMapView();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void showGoneBaiduMapView() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.showGoneBaiduMapView();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void zoomIn() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.zoomIn();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapEngineBridgeInterface
    public void zoomOut() {
        BMapEngineBridgeInterface bMapEngineBridgeInterface = this.mImpl;
        if (bMapEngineBridgeInterface != null) {
            bMapEngineBridgeInterface.zoomOut();
        }
    }
}
