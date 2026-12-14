package net.easyconn.carman.bridge;

/* JADX INFO: loaded from: classes7.dex */
public interface BMapEngineBridgeInterface {
    void fullView();

    boolean getRoadCondition();

    void hideBaiduMapView();

    boolean isBaiduMapViewShow();

    boolean isMapPhoneOnMax();

    boolean isMapPhoneOnMin();

    boolean isMapVirtualOnMax();

    boolean isMapVirtualOnMin();

    void onTraffic(boolean z6);

    void setCarVisual(int i7);

    void setLockView(boolean z6);

    void setRoadCondition(boolean z6);

    void showBaiduMapContainer();

    void showBaiduMapView();

    void showGoneBaiduMapView();

    void zoomIn();

    void zoomOut();
}
