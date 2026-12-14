package net.easyconn.carman.bridge;

import android.content.Context;
import android.view.View;
import androidx.activity.result.ActivityResult;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.PermissionRequestManager;

/* JADX INFO: loaded from: classes7.dex */
public interface PermissionBridgeInterface {

    public interface EasyConnPermission {
        public static final int PERMISSION_BACKGROUND_LOCATION = 8;
        public static final int PERMISSION_BLUETOOTH = 12;
        public static final int PERMISSION_BLUETOOTH_CONNECT = 11;
        public static final int PERMISSION_CALL_PHONE = 5;
        public static final int PERMISSION_CAMERA = 9;
        public static final int PERMISSION_CAST_SCREEN = 20;
        public static final int PERMISSION_FLOAT_WINDOW = 17;
        public static final int PERMISSION_FOREGROUND_SERVICE = 21;
        public static final int PERMISSION_FRONT_LOCATION = 13;
        public static final int PERMISSION_LOCATION = 6;
        public static final int PERMISSION_MIX = 10;
        public static final int PERMISSION_NEARBY_DEVICES = 15;
        public static final int PERMISSION_POST_NOTIFICATION_BAR = 18;
        public static final int PERMISSION_READ_AND_WRITE_SDCARD = 7;
        public static final int PERMISSION_READ_CALL_LOG = 3;
        public static final int PERMISSION_READ_CONTACTS = 4;
        public static final int PERMISSION_READ_MEDIA_AUDIO = 16;
        public static final int PERMISSION_READ_NOTIFICATION = 19;
        public static final int PERMISSION_READ_PHONE_STATE = 14;
        public static final int PERMISSION_READ_SDCARD = 1;
        public static final int PERMISSION_RECORDER = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PermissionType {
    }

    void breakPermissionRequest();

    View createPermissionView(Context context);

    net.easyconn.carman.permission.e getCastScreenPermission(Context context);

    net.easyconn.carman.permission.e getCheckingPermissionFromCache(Context context, PermissionCheck.PermissionsCache permissionsCache);

    net.easyconn.carman.permission.e getCommonPermission(Context context, int i7);

    List<net.easyconn.carman.permission.e> getEasyConnCheckingPermission(Context context, DialogTips dialogTips, boolean z6);

    net.easyconn.carman.permission.e getFloatCheckingPermission(Context context);

    net.easyconn.carman.permission.e getNotificationBarPermission(Context context);

    net.easyconn.carman.permission.e getNotificationPermission(Context context);

    String getRequestContent(int i7, boolean z6);

    String[] getRequestPermissions(int i7);

    void initDisplayContent(View view, net.easyconn.carman.permission.e eVar);

    boolean isAgainRequest();

    boolean isAgainRequestPermission();

    boolean isPhone();

    boolean isRequestMirrorProjection();

    boolean isVoiceAlive();

    void lightScreenAndDarkLater();

    void onFinish();

    void onHandleMediaProjectionPermission(boolean z6);

    void onPermissionResult(int i7, boolean z6);

    void onReadyRequestPermission();

    void onResetLayer(List<net.easyconn.carman.permission.e> list);

    void onlySupportMirrorShowDialog(String str);

    void refreshScreenAlwaysLight();

    void requestMirrorProjectionPermission();

    boolean shouldWaitSelfRetry(Runnable runnable);

    void showFront();

    void showFrontDialog(Context context, net.easyconn.carman.permission.e eVar, u3.h hVar);

    void showGuide(View view, net.easyconn.carman.permission.e eVar);

    boolean showPermissionActivityWhenFullScreen();

    void showPermissionOnCar();

    PermissionRequestManager.OnShowFrontListener showRequestPermissionLayer(List<net.easyconn.carman.permission.e> list);

    void showToSettingDialog(Context context, net.easyconn.carman.permission.e eVar, u3.h hVar);

    void startMirrorProjectionPermission(ActivityResult activityResult);
}
