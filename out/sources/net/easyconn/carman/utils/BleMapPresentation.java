package net.easyconn.carman.utils;

import net.easyconn.carman.view.BleMapVirtualView;

/* JADX INFO: loaded from: classes8.dex */
public class BleMapPresentation {
    private static final String TAG = "BleMapPresentation";
    private static BleMapPresentation instance;
    private BleMapVirtualView bleMapVirtualView;

    public static BleMapPresentation getInstance() {
        if (instance == null) {
            synchronized (BleMapPresentation.class) {
                try {
                    if (instance == null) {
                        instance = new BleMapPresentation();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMapView$0() throws Throwable {
        this.bleMapVirtualView.u();
    }

    public BleMapVirtualView getBleMapVirtualView() {
        return this.bleMapVirtualView;
    }

    public void hide() throws Throwable {
        BleMapVirtualView bleMapVirtualView = this.bleMapVirtualView;
        if (bleMapVirtualView != null) {
            bleMapVirtualView.s();
        }
        this.bleMapVirtualView = null;
    }

    public void setBleMapVirtualView(BleMapVirtualView bleMapVirtualView) {
        this.bleMapVirtualView = bleMapVirtualView;
    }

    public void updateMapView() {
        BleMapVirtualView bleMapVirtualView = this.bleMapVirtualView;
        if (bleMapVirtualView != null) {
            bleMapVirtualView.post(new Runnable() { // from class: net.easyconn.carman.utils.o
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f57757b.lambda$updateMapView$0();
                }
            });
        }
    }
}
