package net.easyconn.carman.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.easyconn.carman.PermissionRequestActivity;
import net.easyconn.carman.bridge.PermissionBridge;
import net.easyconn.carman.bridge.PermissionBridgeInterface;
import net.easyconn.carman.bridge.VMBridge;

/* JADX INFO: loaded from: classes8.dex */
public class PermissionCheck implements PermissionBridgeInterface.EasyConnPermission {
    public static final String KEY_PERMISSION_TYPE = "permissionType";
    public static final int PERMISSION_MANAGE_EXTERNAL_STORAGE = 24;
    public static final int PERMISSION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS = 23;
    public static final int REQUEST_CODE_ASK_MULTIPLE_PERMISSIONS = 124;
    private static final String TAG = "PermissionCheck";

    @NonNull
    public static String[] sFirstPermissions = {"android.permission.RECORD_AUDIO", "android.permission.READ_CONTACTS", "android.permission.READ_PHONE_STATE", "android.permission.READ_CALL_LOG", "android.permission.CALL_PHONE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    @NonNull
    public static List<String> unPermisionList = new ArrayList();
    private static final VMBridge.PermissionRequestCallback sPermissionRequestCallback = new VMBridge.PermissionRequestCallback() { // from class: net.easyconn.carman.utils.PermissionCheck.1
        @Override // net.easyconn.carman.bridge.VMBridge.PermissionRequestCallback
        public void requestPermission(@NonNull String[] strArr, int i7, final VMBridge.PermissionResultCallback permissionResultCallback) {
            PermissionCheck.startCheckPermission(strArr, i7, new RequestResultListener() { // from class: net.easyconn.carman.utils.PermissionCheck.1.1
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public void onCarBackground() {
                    permissionResultCallback.onCarBackground();
                }

                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public void onReadyRequest(@NonNull String[] strArr2) {
                    permissionResultCallback.onReadyRequest(strArr2);
                }

                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public void onResult(boolean z6) {
                    permissionResultCallback.onResult(z6);
                }
            });
        }
    };

    public interface RequestResultListener {
        default void onCarBackground() {
        }

        default void onReadyRequest(@NonNull String[] strArr) {
        }

        void onResult(boolean z6);

        default void requestedPermissionResult(net.easyconn.carman.permission.e eVar, boolean z6) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SettingPermissionType {
    }

    public static void cancelPermissionCheck() {
        L.d(TAG, "cancelPermissionCheck");
        Activity activityP = net.easyconn.carman.b.n().p();
        if (activityP instanceof PermissionRequestActivity) {
            activityP.finish();
        }
    }

    public static boolean checkAnyPermissionsGrant(Context context, @NonNull String[] strArr) {
        try {
            if (context == null) {
                L.ps(TAG, "checkPermissionGrant context = null");
                return false;
            }
            for (String str : strArr) {
                if (ContextCompat.checkSelfPermission(context, str) == 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return false;
        }
    }

    public static void checkEasyConnPermissions(net.easyconn.carman.permission.e eVar, RequestResultListener requestResultListener) {
        if (isPermissionOk(eVar)) {
            if (requestResultListener != null) {
                requestResultListener.onResult(true);
            }
            L.w(TAG, "checkEasyConnPermissions: isAllPermissionOk, return!");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(eVar);
        if (PermissionRequestManager.getManager().isSamePermission(arrayList) || !PermissionBridge.getImpl().isRequestMirrorProjection()) {
            PermissionRequestManager.getManager().lambda$requestPermission$2(arrayList, requestResultListener);
            return;
        }
        if (requestResultListener != null) {
            requestResultListener.onResult(false);
        }
        PermissionBridge.getImpl().showPermissionOnCar();
        L.e(TAG, "checkEasyConnPermissions: skip request when isRequesting");
        PermissionBridge.getImpl().onlySupportMirrorShowDialog("checkEasyConnPermissions");
    }

    public static boolean checkPermissionGrant(@NonNull String str) {
        return checkPermissionGrant(net.easyconn.carman.common.base.x.a(), new String[]{str});
    }

    public static void checkPermissionsOnPhone(List<net.easyconn.carman.permission.e> list, RequestResultListener requestResultListener) {
        if (isAllPermissionOk(list)) {
            if (requestResultListener != null) {
                requestResultListener.onResult(true);
            }
            L.w(TAG, "checkEasyConnPermissions: isAllPermissionOk, return!");
        } else {
            if (PermissionRequestManager.getManager().isSamePermission(list) || !PermissionBridge.getImpl().isRequestMirrorProjection()) {
                PermissionRequestManager.getManager().requestPermissionOnPhone(list, requestResultListener);
                return;
            }
            if (requestResultListener != null) {
                requestResultListener.onResult(false);
            }
            L.e(TAG, "checkEasyConnPermissions: skip when is requesting");
            PermissionBridge.getImpl().onlySupportMirrorShowDialog("checkEasyConnPermissions isRequesting");
        }
    }

    public static int[] getPermissionGrant(@NonNull Context context, @NonNull String[] strArr) {
        int length = strArr.length;
        if (length == 0) {
            return null;
        }
        int[] iArr = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = ContextCompat.checkSelfPermission(context, strArr[i7]);
        }
        return iArr;
    }

    @NonNull
    public static String getPermissionTip(@NonNull String str) {
        str.hashCode();
        switch (str) {
            case "android.permission.READ_CALL_LOG":
            case "android.permission.READ_PHONE_STATE":
            case "android.permission.CALL_PHONE":
                return "电话";
            case "android.permission.ACCESS_FINE_LOCATION":
            case "android.permission.ACCESS_COARSE_LOCATION":
                return "定位";
            case "android.permission.READ_EXTERNAL_STORAGE":
            case "android.permission.WRITE_EXTERNAL_STORAGE":
                return "存储";
            case "android.permission.CAMERA":
                return "相机";
            case "android.permission.RECORD_AUDIO":
                return "录音";
            case "android.permission.READ_CONTACTS":
                return "通讯录";
            default:
                return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getPermissionType(@NonNull String[] strArr) {
        if (strArr.length == 0) {
            L.e(TAG, "permissions is empty");
            return 10;
        }
        L.d(TAG, "getPermissionType-> " + Arrays.toString(strArr));
        byte b7 = 0;
        String str = strArr[0];
        str.hashCode();
        switch (str.hashCode()) {
            case -1921431796:
                if (!str.equals("android.permission.READ_CALL_LOG")) {
                    b7 = -1;
                }
                break;
            case -1888586689:
                b7 = !str.equals("android.permission.ACCESS_FINE_LOCATION") ? (byte) -1 : (byte) 1;
                break;
            case -909527021:
                b7 = !str.equals("android.permission.NEARBY_WIFI_DEVICES") ? (byte) -1 : (byte) 2;
                break;
            case -798669607:
                b7 = !str.equals("android.permission.BLUETOOTH_CONNECT") ? (byte) -1 : (byte) 3;
                break;
            case -406040016:
                b7 = !str.equals("android.permission.READ_EXTERNAL_STORAGE") ? (byte) -1 : (byte) 4;
                break;
            case -63024214:
                b7 = !str.equals("android.permission.ACCESS_COARSE_LOCATION") ? (byte) -1 : (byte) 5;
                break;
            case -5573545:
                b7 = !str.equals("android.permission.READ_PHONE_STATE") ? (byte) -1 : (byte) 6;
                break;
            case 112197485:
                b7 = !str.equals("android.permission.CALL_PHONE") ? (byte) -1 : (byte) 7;
                break;
            case 463403621:
                b7 = !str.equals("android.permission.CAMERA") ? (byte) -1 : (byte) 8;
                break;
            case 691260818:
                b7 = !str.equals("android.permission.READ_MEDIA_AUDIO") ? (byte) -1 : (byte) 9;
                break;
            case 1365911975:
                b7 = !str.equals("android.permission.WRITE_EXTERNAL_STORAGE") ? (byte) -1 : (byte) 10;
                break;
            case 1831139720:
                b7 = !str.equals("android.permission.RECORD_AUDIO") ? (byte) -1 : (byte) 11;
                break;
            case 1977429404:
                b7 = !str.equals("android.permission.READ_CONTACTS") ? (byte) -1 : (byte) 12;
                break;
            case 2024715147:
                b7 = !str.equals("android.permission.ACCESS_BACKGROUND_LOCATION") ? (byte) -1 : (byte) 13;
                break;
            case 2062356686:
                b7 = !str.equals("android.permission.BLUETOOTH_SCAN") ? (byte) -1 : (byte) 14;
                break;
            default:
                b7 = -1;
                break;
        }
        switch (b7) {
            case 0:
                return 3;
            case 1:
            case 5:
                return 6;
            case 2:
                return 15;
            case 3:
            case 14:
                return 11;
            case 4:
            case 9:
            case 10:
                return 1;
            case 6:
                return 14;
            case 7:
                return 5;
            case 8:
                return 9;
            case 11:
                return 2;
            case 12:
                return 4;
            case 13:
                return 8;
            default:
                return 10;
        }
    }

    public static int getRequestCode(int i7) {
        switch (i7) {
            case 1:
                return 10019;
            case 2:
                return 10010;
            case 3:
                return 10009;
            case 4:
                return 10018;
            case 5:
                return 10017;
            case 6:
                return 10020;
            case 7:
                return 10021;
            case 8:
                return 10022;
            case 9:
                return 10005;
            case 10:
            default:
                return 19000;
            case 11:
                return 10023;
            case 12:
                return 10027;
            case 13:
                return 10028;
            case 14:
                return 10029;
            case 15:
                return 10030;
            case 16:
                return 10032;
        }
    }

    public static String[] getRequestPermissions(int i7) {
        String str = "android.permission.READ_EXTERNAL_STORAGE";
        switch (i7) {
            case 1:
                return (Build.VERSION.SDK_INT < 33 || net.easyconn.carman.common.base.x.a().getApplicationInfo().targetSdkVersion < 33) ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_IMAGES"};
            case 2:
                return new String[]{"android.permission.RECORD_AUDIO"};
            case 3:
                return new String[]{"android.permission.READ_CALL_LOG"};
            case 4:
                return new String[]{"android.permission.READ_CONTACTS"};
            case 5:
                return new String[]{"android.permission.CALL_PHONE"};
            case 6:
            case 13:
                return new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
            case 7:
                return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
            case 8:
                String[] strArr = new String[1];
                strArr[0] = Build.VERSION.SDK_INT >= 29 ? "android.permission.ACCESS_BACKGROUND_LOCATION" : "android.permission.ACCESS_COARSE_LOCATION";
                return strArr;
            case 9:
                return new String[]{"android.permission.CAMERA"};
            case 10:
            case 17:
            case 18:
            case 19:
            case 20:
            default:
                return new String[0];
            case 11:
                if (Build.VERSION.SDK_INT < 31) {
                    L.e(TAG, "PERMISSION_BLUETOOTH_CONNECT sdk version less then 31");
                    break;
                } else {
                    return new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"};
                }
            case 12:
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 33) {
                    return new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.NEARBY_WIFI_DEVICES"};
                }
                return i8 >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"} : new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN"};
            case 14:
                return new String[]{"android.permission.READ_PHONE_STATE"};
            case 15:
                if (Build.VERSION.SDK_INT < 33) {
                    L.e(TAG, "PERMISSION_NEARBY_DEVICES sdk version less then 33");
                    break;
                } else {
                    return new String[]{"android.permission.NEARBY_WIFI_DEVICES"};
                }
            case 16:
                String[] strArr2 = new String[1];
                if (Build.VERSION.SDK_INT >= 33 && net.easyconn.carman.common.base.x.a().getApplicationInfo().targetSdkVersion >= 33) {
                    str = "android.permission.READ_MEDIA_AUDIO";
                }
                strArr2[0] = str;
                return strArr2;
            case 21:
                return new String[]{"android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION"};
        }
    }

    public static boolean hasIgnoreBatteryOptimization(Context context) {
        String packageName = context.getPackageName();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null || powerManager.isIgnoringBatteryOptimizations(packageName)) {
            return true;
        }
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:" + packageName));
        return intent.resolveActivity(context.getPackageManager()) == null;
    }

    public static void init() {
        L.d(TAG, "init()");
        VMBridge.getImpl().setPermissionRequestCallback(sPermissionRequestCallback);
    }

    public static boolean isAllPermissionOk(List<net.easyconn.carman.permission.e> list) {
        if (list != null) {
            for (net.easyconn.carman.permission.e eVar : list) {
                if (eVar != null && eVar.f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
                    L.d(TAG, "isAllPermissionOk: false");
                    return false;
                }
            }
        }
        L.d(TAG, "isAllPermissionOk: true");
        return true;
    }

    public static boolean isPermissionOk(net.easyconn.carman.permission.e eVar) {
        boolean z6 = true;
        if (eVar != null && eVar.f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
            z6 = false;
        }
        L.d(TAG, "isPermissionOk: " + z6);
        return z6;
    }

    public static boolean isPhone() {
        return PermissionBridge.getImpl().isPhone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startCheckPermissionRunnable$0(net.easyconn.carman.permission.e eVar, PermissionsCache permissionsCache, List list) {
        try {
            L.d(TAG, "startCheckPermissionRunnable checkingPermission = " + eVar + "showPermissionOnCar = " + showPermissionOnCar());
            if (!isPermissionOk(eVar)) {
                PermissionRequestManager.getManager().lambda$requestPermission$2(list, permissionsCache.listener);
                return;
            }
            if (permissionsCache.listener != null) {
                permissionsCache.listener.onResult(true);
            }
            L.w(TAG, "startCheckPermissionRunnable: isAllPermissionOk, return!");
        } catch (Exception e7) {
            L.e(TAG, "exception = " + e7);
        }
    }

    @TargetApi(23)
    public static void requestIgnoreBatteryOptimization(Activity activity) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:" + activity.getPackageName()));
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivityForResult(intent, 10013);
            L.d(TAG, "requestIgnoreBatteryOptimization:");
        }
    }

    @RequiresApi(30)
    public static void requestStoryPermission(Activity activity) {
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(Uri.parse("package:" + activity.getPackageName()));
        try {
            activity.startActivityForResult(intent, 10013);
        } catch (Exception e7) {
            L.e(TAG, "requestStoryPermission: " + e7);
        }
    }

    public static boolean showPermissionOnCar() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        return net.easyconn.carman.common.base.o0.I() && b0VarM.n() && b0VarM.a0();
    }

    public static synchronized void startCheckPermission(int i7) {
        startCheckPermission(i7, null);
    }

    public static synchronized void startCheckPermissionRunnable(Activity activity, final PermissionsCache permissionsCache) {
        if (permissionsCache != null) {
            if (permissionsCache.permissions != null) {
                Application applicationA = net.easyconn.carman.common.base.x.a();
                boolean zCheckPermissionGrant = checkPermissionGrant(permissionsCache.getPermissions());
                L.d(TAG, "startCheckPermissionRunnable grant = " + zCheckPermissionGrant + ", permissions: " + Arrays.asList(permissionsCache.permissions));
                if (zCheckPermissionGrant) {
                    if (permissionsCache.listener != null) {
                        permissionsCache.listener.onResult(true);
                    }
                    return;
                }
                if (activity == null) {
                    L.e(TAG, "startCheckPermissionRunnable activity = null");
                    return;
                }
                if (!(activity instanceof FragmentActivity)) {
                    L.e(TAG, "startCheckPermissionRunnable activity not FragmentActivity");
                    return;
                }
                final net.easyconn.carman.permission.e checkingPermissionFromCache = PermissionBridge.getImpl().getCheckingPermissionFromCache(applicationA, permissionsCache);
                final ArrayList arrayList = new ArrayList();
                arrayList.add(checkingPermissionFromCache);
                if (PermissionRequestManager.getManager().isSamePermission(arrayList) || !PermissionBridge.getImpl().isRequestMirrorProjection()) {
                    net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.t0
                        @Override // java.lang.Runnable
                        public final void run() {
                            PermissionCheck.lambda$startCheckPermissionRunnable$0(checkingPermissionFromCache, permissionsCache, arrayList);
                        }
                    });
                    return;
                }
                if (permissionsCache.listener != null) {
                    permissionsCache.listener.onResult(false);
                }
                PermissionBridge.getImpl().showPermissionOnCar();
                L.e(TAG, "startCheckPermissionRunnable skip request when isRequesting");
                PermissionBridge.getImpl().onlySupportMirrorShowDialog("startCheckPermissionRunnable");
                return;
            }
        }
        L.e(TAG, "startCheckPermissionRunnable permissions = null");
    }

    public static boolean checkPermissionGrant(@NonNull String[] strArr) {
        return checkPermissionGrant(net.easyconn.carman.common.base.x.a(), strArr);
    }

    public static boolean checkPermissionGrant(Context context, @NonNull String[] strArr) {
        try {
            if (context == null) {
                L.ps(TAG, "checkPermissionGrant context = null");
                return false;
            }
            for (String str : strArr) {
                if (ContextCompat.checkSelfPermission(context, str) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return false;
        }
    }

    public static synchronized void startCheckPermission(int i7, RequestResultListener requestResultListener) {
        startCheckPermission(net.easyconn.carman.b.n().o(), i7, getRequestPermissions(i7), getRequestCode(i7), requestResultListener);
    }

    public static class PermissionsCache implements Serializable {
        private final String content;

        @Nullable
        private final RequestResultListener listener;

        @Nullable
        private Context mContext;
        private int permissionType;
        private final String[] permissions;
        private int requestCode;

        public PermissionsCache(String str, int i7, String[] strArr, @Nullable RequestResultListener requestResultListener) {
            this.requestCode = 19000;
            this.permissionType = PermissionCheck.getPermissionType(strArr);
            this.listener = requestResultListener;
            this.content = str;
            this.requestCode = i7;
            this.permissions = strArr;
        }

        public String getContent() {
            return this.content;
        }

        @Nullable
        public Context getContext() {
            return this.mContext;
        }

        @Nullable
        public RequestResultListener getListener() {
            return this.listener;
        }

        public int getPermissionType() {
            return this.permissionType;
        }

        public String[] getPermissions() {
            return this.permissions;
        }

        public int getRequestCode() {
            return this.requestCode;
        }

        public void setContext(Context context) {
            this.mContext = context;
        }

        public void setPermissionType(int i7) {
            this.permissionType = i7;
        }

        public PermissionsCache(String str, String[] strArr, @Nullable RequestResultListener requestResultListener) {
            this.requestCode = 19000;
            this.permissionType = PermissionCheck.getPermissionType(strArr);
            this.listener = requestResultListener;
            this.content = str;
            this.permissions = strArr;
        }
    }

    public static boolean checkPermissionGrant(@NonNull Context context, @NonNull String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }

    public static synchronized void startCheckPermission(@NonNull String[] strArr, @IntRange(from = 0) int i7, RequestResultListener requestResultListener) {
        startCheckPermission(net.easyconn.carman.b.n().o(), getPermissionType(strArr), strArr, i7, requestResultListener);
    }

    public static synchronized void startCheckPermission(Activity activity, int i7, @NonNull String[] strArr, @IntRange(from = 0) int i8, RequestResultListener requestResultListener) {
        boolean zIsPhone = PermissionBridge.getImpl().isPhone();
        L.d(TAG, "startCheckPermission isOnPhone = " + zIsPhone + ", activity = " + activity + ", type = " + i7 + ", permissions = " + Arrays.toString(strArr) + ", requestCode = " + i8 + ", listener = " + requestResultListener);
        PermissionsCache permissionsCache = new PermissionsCache(PermissionBridge.getImpl().getRequestContent(i7, zIsPhone), i8, strArr, requestResultListener);
        permissionsCache.setPermissionType(i7);
        startCheckPermissionRunnable(activity, permissionsCache);
    }

    public static void checkEasyConnPermissions(List<net.easyconn.carman.permission.e> list, RequestResultListener requestResultListener) {
        if (isAllPermissionOk(list)) {
            if (requestResultListener != null) {
                requestResultListener.onResult(true);
            }
            L.w(TAG, "checkEasyConnPermissions: isAllPermissionOk, return!");
        } else {
            if (!PermissionRequestManager.getManager().isSamePermission(list) && PermissionBridge.getImpl().isRequestMirrorProjection()) {
                if (requestResultListener != null) {
                    requestResultListener.onResult(false);
                }
                L.e(TAG, "checkEasyConnPermissions: skip when is requesting");
                PermissionBridge.getImpl().onlySupportMirrorShowDialog("checkEasyConnPermissions isRequesting");
                return;
            }
            PermissionRequestManager.getManager().lambda$requestPermission$2(list, requestResultListener);
        }
    }

    public static void checkEasyConnPermissions(DialogTips dialogTips, RequestResultListener requestResultListener) {
        List<net.easyconn.carman.permission.e> easyConnCheckingPermission = PermissionBridge.getImpl().getEasyConnCheckingPermission(net.easyconn.carman.common.base.x.a(), dialogTips, true);
        if (isAllPermissionOk(easyConnCheckingPermission)) {
            if (requestResultListener != null) {
                requestResultListener.onResult(true);
            }
            L.w(TAG, "checkEasyConnPermissions: isAllPermissionOk, return!");
        } else {
            if (!PermissionRequestManager.getManager().isSamePermission(easyConnCheckingPermission) && PermissionBridge.getImpl().isRequestMirrorProjection()) {
                if (requestResultListener != null) {
                    requestResultListener.onResult(false);
                }
                PermissionBridge.getImpl().showPermissionOnCar();
                L.e(TAG, "checkEasyConnPermissions: skip request when isRequesting");
                PermissionBridge.getImpl().onlySupportMirrorShowDialog("checkEasyConnPermissions");
                return;
            }
            PermissionRequestManager.getManager().lambda$requestPermission$2(easyConnCheckingPermission, requestResultListener);
        }
    }
}
