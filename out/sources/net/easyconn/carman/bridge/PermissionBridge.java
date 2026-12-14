package net.easyconn.carman.bridge;

import android.content.Context;
import android.view.View;
import androidx.activity.result.ActivityResult;
import java.util.List;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.PermissionRequestManager;

/* JADX INFO: loaded from: classes7.dex */
public class PermissionBridge implements PermissionBridgeInterface {
    private static final String TAG = "PermissionBridge";
    private static PermissionBridge sInstance;
    private PermissionBridgeInterface mImpl;

    private PermissionBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (PermissionBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static PermissionBridge getImpl() {
        if (sInstance == null) {
            synchronized (PermissionBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new PermissionBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void breakPermissionRequest() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.breakPermissionRequest();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public View createPermissionView(Context context) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.createPermissionView(context);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getCastScreenPermission(Context context) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.getCastScreenPermission(context);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getCheckingPermissionFromCache(Context context, PermissionCheck.PermissionsCache permissionsCache) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.getCheckingPermissionFromCache(context, permissionsCache);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getCommonPermission(Context context, int i7) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.getCommonPermission(context, i7);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public List<net.easyconn.carman.permission.e> getEasyConnCheckingPermission(Context context, DialogTips dialogTips, boolean z6) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.getEasyConnCheckingPermission(context, dialogTips, z6);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getFloatCheckingPermission(Context context) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.getFloatCheckingPermission(context);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getNotificationBarPermission(Context context) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.getNotificationBarPermission(context);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getNotificationPermission(Context context) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.getNotificationPermission(context);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public String getRequestContent(int i7, boolean z6) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        return permissionBridgeInterface != null ? permissionBridgeInterface.getRequestContent(i7, z6) : "";
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public String[] getRequestPermissions(int i7) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        return permissionBridgeInterface != null ? permissionBridgeInterface.getRequestPermissions(i7) : new String[0];
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void initDisplayContent(View view, net.easyconn.carman.permission.e eVar) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.initDisplayContent(view, eVar);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isAgainRequest() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface == null) {
            return false;
        }
        permissionBridgeInterface.isAgainRequest();
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isAgainRequestPermission() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.isAgainRequestPermission();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isPhone() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.isPhone();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isRequestMirrorProjection() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.isRequestMirrorProjection();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isVoiceAlive() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.isVoiceAlive();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void lightScreenAndDarkLater() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.lightScreenAndDarkLater();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onFinish() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.onFinish();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onHandleMediaProjectionPermission(boolean z6) {
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onPermissionResult(int i7, boolean z6) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.onPermissionResult(i7, z6);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onReadyRequestPermission() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.onReadyRequestPermission();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onResetLayer(List<net.easyconn.carman.permission.e> list) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.onResetLayer(list);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onlySupportMirrorShowDialog(String str) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.onlySupportMirrorShowDialog(str);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void refreshScreenAlwaysLight() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.refreshScreenAlwaysLight();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void requestMirrorProjectionPermission() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.requestMirrorProjectionPermission();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean shouldWaitSelfRetry(Runnable runnable) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.shouldWaitSelfRetry(runnable);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showFront() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.showFront();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showFrontDialog(Context context, net.easyconn.carman.permission.e eVar, u3.h hVar) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.showFrontDialog(context, eVar, hVar);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showGuide(View view, net.easyconn.carman.permission.e eVar) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.showGuide(view, eVar);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean showPermissionActivityWhenFullScreen() {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.showPermissionActivityWhenFullScreen();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showPermissionOnCar() {
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public PermissionRequestManager.OnShowFrontListener showRequestPermissionLayer(List<net.easyconn.carman.permission.e> list) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            return permissionBridgeInterface.showRequestPermissionLayer(list);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showToSettingDialog(Context context, net.easyconn.carman.permission.e eVar, u3.h hVar) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.showToSettingDialog(context, eVar, hVar);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void startMirrorProjectionPermission(ActivityResult activityResult) {
        PermissionBridgeInterface permissionBridgeInterface = this.mImpl;
        if (permissionBridgeInterface != null) {
            permissionBridgeInterface.startMirrorProjectionPermission(activityResult);
        }
    }
}
