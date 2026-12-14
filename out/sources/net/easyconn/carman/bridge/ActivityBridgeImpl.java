package net.easyconn.carman.bridge;

import android.app.Activity;
import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.lang.reflect.Method;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.fragment.HWQrFragment;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import q2.h0;

/* JADX INFO: loaded from: classes7.dex */
public class ActivityBridgeImpl implements ActivityBridgeInterface {
    private static final String TAG = "ActivityBridgeImpl";
    private ActivityBridgeInterface.HomePageIndexListener homePageIndexListener;
    private FragmentActivity mActivity;
    private int mContainerId;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toQrFragment$0(i2.f fVar, boolean z6) {
        if (z6) {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                ((BaseActivity) activityO).R(new HWQrFragment(fVar), true);
            }
        }
    }

    private void resetState() {
        try {
            FragmentManager supportFragmentManager = this.mActivity.getSupportFragmentManager();
            if (supportFragmentManager.isStateSaved()) {
                Method declaredMethod = FragmentManager.class.getDeclaredMethod("noteStateNotSaved", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(supportFragmentManager, new Object[0]);
                L.d(TAG, "resetState invoke success");
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void enforceLandscapeOrPortrait(boolean z6, int i7) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (!k2.b.h(applicationA)) {
            L.d(TAG, "enforceLandscapeOrPortrait  checkDrawOverlay fail");
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.please_operation_phone);
            k2.b.o(net.easyconn.carman.b.n().o());
        } else if (z6) {
            k2.b.q(100, applicationA);
        } else {
            k2.b.q(60, applicationA);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public int getHomePageIndex() {
        ActivityBridgeInterface.HomePageIndexListener homePageIndexListener;
        if (!h0.F().T() || (homePageIndexListener = this.homePageIndexListener) == null) {
            return 0;
        }
        return homePageIndexListener.getHomePageIndex();
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void popTopFragment() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity == null) {
            L.e(TAG, "popTopFragment() mActivity null");
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            if (backStackEntryCount > 1) {
                supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(backStackEntryCount - 2).getName());
            }
            try {
                resetState();
                supportFragmentManager.popBackStack();
            } catch (Throwable th) {
                net.easyconn.carman.k.a(th);
                L.e(TAG, th);
            }
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void setCurrentIndex(int i7) {
        ActivityBridgeInterface.HomePageIndexListener homePageIndexListener;
        if (!h0.F().T() || (homePageIndexListener = this.homePageIndexListener) == null) {
            return;
        }
        homePageIndexListener.setCurrentIndex(i7);
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void setFragmentActivity(FragmentActivity fragmentActivity, int i7) {
        this.mActivity = fragmentActivity;
        this.mContainerId = i7;
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void setHomePageIndexListener(ActivityBridgeInterface.HomePageIndexListener homePageIndexListener) {
        this.homePageIndexListener = homePageIndexListener;
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void shortCutStartFragment(int i7) {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity instanceof BaseActivity) {
            ((BaseActivity) fragmentActivity).I0(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void toQrFragment(String str) {
        toQrFragment(str, null);
    }

    @Override // net.easyconn.carman.bridge.ActivityBridgeInterface
    public void toQrFragment(String str, final i2.f fVar) {
        L.d(TAG, String.format("toQrFragment--(from:%s)", str));
        PermissionCheck.startCheckPermission(9, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.bridge.a
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                ActivityBridgeImpl.lambda$toQrFragment$0(fVar, z6);
            }
        });
    }
}
