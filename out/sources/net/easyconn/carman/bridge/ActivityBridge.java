package net.easyconn.carman.bridge;

import androidx.fragment.app.FragmentActivity;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class ActivityBridge implements ActivityBridgeInterface {
    private static final String TAG = "ActivityBridge";
    private static ActivityBridgeInterface sInstance;
    private ActivityBridgeInterface mImpl;

    private ActivityBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (ActivityBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static ActivityBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (ActivityBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ActivityBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void enforceLandscapeOrPortrait(boolean z6, int i7) {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.enforceLandscapeOrPortrait(z6, i7);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public int getHomePageIndex() {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            return activityBridgeInterface.getHomePageIndex();
        }
        return 0;
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void popTopFragment() {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.popTopFragment();
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void setCurrentIndex(int i7) {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.setCurrentIndex(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void setFragmentActivity(FragmentActivity fragmentActivity, int i7) {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.setFragmentActivity(fragmentActivity, i7);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void setHomePageIndexListener(ActivityBridgeInterface.HomePageIndexListener homePageIndexListener) {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.setHomePageIndexListener(homePageIndexListener);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void shortCutStartFragment(int i7) {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.shortCutStartFragment(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void toQrFragment(String str) {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.toQrFragment(str);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void toQrFragment(String str, i2.f fVar) {
        ActivityBridgeInterface activityBridgeInterface = this.mImpl;
        if (activityBridgeInterface != null) {
            activityBridgeInterface.toQrFragment(str, fVar);
        }
    }
}
