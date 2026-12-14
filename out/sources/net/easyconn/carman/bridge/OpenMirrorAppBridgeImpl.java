package net.easyconn.carman.bridge;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import net.easyconn.carman.BackgroundStartActivity;
import net.easyconn.carman.TrueMirrorService;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorCheckedDialog;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.BackgroundStartUtil;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.KeyCodeEventUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.PendingIntentUtil;
import net.easyconn.carman.utils.ProjectionFloatWindowUtil;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class OpenMirrorAppBridgeImpl implements OpenMirrorAppBridgeInterface {
    private static final int MAX_COUNT = 3;
    private static final long MAX_TIME = 5000;
    private static final String TAG = "OpenMirrorAppBridgeImpl";

    @Nullable
    private static MirrorCheckedDialog mBackgroundStartDialog;
    private static int mClickCount;
    private static String mStartPackageName;
    private static long mStartTime;

    @Nullable
    private OpenMirrorAppBridgeInterface.OnAppStatusCallback mAppStatusCallback;
    private MirrorStandardDialog mHintDialog;
    private static final String SP_SHOW_BACKGROUD_START_DIALOG = "sp_show_backgroud_start_dialog";
    private static boolean mNotShowBackgroundStartDialog = SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), SP_SHOW_BACKGROUD_START_DIALOG, false);

    @NonNull
    private final MirrorReqeustRunnable mirrorReqeustRunnable = new MirrorReqeustRunnable();
    private boolean showToast = true;
    private boolean isFloatMirror = false;
    private boolean moveToBackWhenMirrorMode = true;

    /* JADX INFO: Access modifiers changed from: private */
    static class MirrorReqeustRunnable implements Runnable {

        @Nullable
        Runnable runnable;

        private MirrorReqeustRunnable() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0(MediaProjection mediaProjection, int i7) {
            Runnable runnable;
            L.d(OpenMirrorAppBridgeImpl.TAG, "startMediaProjectionService result :" + mediaProjection + " code:" + i7);
            if (-1 != i7 || (runnable = this.runnable) == null) {
                return;
            }
            runnable.run();
            this.runnable = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Activity activityO = net.easyconn.carman.b.n().o();
            z0 z0Var = new z0() { // from class: net.easyconn.carman.bridge.t
                @Override // net.easyconn.carman.common.base.z0
                public final void a(MediaProjection mediaProjection, int i7) {
                    this.f54044a.lambda$run$0(mediaProjection, i7);
                }
            };
            if (activityO != null) {
                TrueMirrorService.o(activityO, z0Var);
            } else {
                L.e(OpenMirrorAppBridgeImpl.TAG, "top activity error: null");
            }
        }
    }

    static {
        L.d(TAG, "load sp_show_backgroud_start_dialog: " + mNotShowBackgroundStartDialog);
    }

    private static void checkBackgroundStartDialog(Context context, @Nullable AppInfo appInfo) {
        if (appInfo == null) {
            L.e(TAG, "appInfo is null");
            return;
        }
        if (BackgroundStartUtil.isXiaoMi() || BackgroundStartUtil.isVivo()) {
            BackgroundStartUtil.isBackgroundStartAllowed(context);
            return;
        }
        if (TextUtils.equals(appInfo.getPackage_name(), mStartPackageName)) {
            mClickCount++;
        } else {
            mClickCount = 1;
            mStartTime = SystemClock.uptimeMillis();
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - mStartTime;
        L.d(TAG, "mClickCount: " + mClickCount + ", mStartPackageName:" + mStartPackageName + ", intervalTime:" + jUptimeMillis);
        if (mClickCount < 3) {
            mStartPackageName = appInfo.getPackage_name();
            return;
        }
        if (jUptimeMillis < 5000) {
            showBackgroundStartDialog(context);
        }
        mStartPackageName = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: checkTrueMirrorState, reason: merged with bridge method [inline-methods] */
    public void lambda$openAppWithStandard$7(final Context context, @Nullable final AppInfo appInfo) {
        if (o0.z().l()) {
            lambda$checkTrueMirrorState$10(context, appInfo);
            return;
        }
        if (!(context instanceof Activity)) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.please_operation_phone);
        }
        MirrorReqeustRunnable mirrorReqeustRunnable = this.mirrorReqeustRunnable;
        if (mirrorReqeustRunnable.runnable == null) {
            mirrorReqeustRunnable.runnable = new Runnable() { // from class: net.easyconn.carman.bridge.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54027b.lambda$checkTrueMirrorState$10(context, appInfo);
                }
            };
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            ((BaseActivity) activityO).H(this.mirrorReqeustRunnable);
        } else {
            net.easyconn.carman.j.q(this.mirrorReqeustRunnable, net.easyconn.carman.b.n().q() ? 0L : 1000L);
        }
    }

    private void dismissHintDialog() {
        MirrorStandardDialog mirrorStandardDialog = this.mHintDialog;
        if (mirrorStandardDialog != null) {
            if (mirrorStandardDialog.isShowing()) {
                this.mHintDialog.dismiss();
            }
            this.mHintDialog = null;
        }
    }

    private static String getLaunchAppText(Context context) {
        return context.getString(net.easyconn.carman.common.R.string.launch_foreground_and_open_app).replace(context.getString(net.easyconn.carman.common.R.string.placeholder_app), AppInfoUtil.getSelfAppName(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppWithStandard$8(AppInfo appInfo) {
        if (appInfo != null) {
            appInfo.setIs_landscape_srceen(1);
            g5.i.a().c(appInfo, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openAppWithStandard$9(final Context context, final AppInfo appInfo) {
        OpenAndSafeDriveAppState.getInstance().openSafe(net.easyconn.carman.b.n().o(), null, new Runnable() { // from class: net.easyconn.carman.bridge.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f54041b.lambda$openAppWithStandard$7(context, appInfo);
            }
        }, new Runnable() { // from class: net.easyconn.carman.bridge.i
            @Override // java.lang.Runnable
            public final void run() {
                OpenMirrorAppBridgeImpl.lambda$openAppWithStandard$8(appInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openMirror$0(Context context) {
        lambda$openAppWithStandard$7(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openMirror$1(OpenMirrorAppBridgeInterface.OnFailCallback onFailCallback) {
        if (onFailCallback != null) {
            onFailCallback.onFail();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openMirror$2(final Context context, final OpenMirrorAppBridgeInterface.OnFailCallback onFailCallback) {
        OpenAndSafeDriveAppState.getInstance().openSafe(net.easyconn.carman.b.n().o(), null, new Runnable() { // from class: net.easyconn.carman.bridge.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f54022b.lambda$openMirror$0(context);
            }
        }, new Runnable() { // from class: net.easyconn.carman.bridge.j
            @Override // java.lang.Runnable
            public final void run() {
                OpenMirrorAppBridgeImpl.lambda$openMirror$1(onFailCallback);
            }
        }, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showHintDialog$6(int i7) {
        this.mHintDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toTrueMirror$3() {
        o0.z().C0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toTrueMirror$4(AppInfo appInfo, Activity activity) {
        if (appInfo != null) {
            k5.f.q(activity, appInfo.getPackage_name());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toTrueMirror$5(Context context, final AppInfo appInfo, final Activity activity) {
        if (z1.A().p()) {
            z1.A().o();
            return;
        }
        ProjectionFloatWindowUtil.get().checkAddFloatView();
        if (o0.z().T()) {
            L.d(TAG, "current is true mirror");
        } else {
            net.easyconn.carman.j.i().g(new Runnable() { // from class: net.easyconn.carman.bridge.n
                @Override // java.lang.Runnable
                public final void run() {
                    OpenMirrorAppBridgeImpl.lambda$toTrueMirror$3();
                }
            }, 200);
        }
        if (OverSeaHelper.isForceLandscape(context)) {
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.bridge.o
                @Override // java.lang.Runnable
                public final void run() {
                    OpenMirrorAppBridgeImpl.lambda$toTrueMirror$4(appInfo, activity);
                }
            }, 200L);
        } else {
            L.d(TAG, "landscape switch closed");
        }
    }

    private void launchApp(Context context, @Nullable AppInfo appInfo) throws PendingIntent.CanceledException {
        if (appInfo != null) {
            String package_name = appInfo.getPackage_name();
            if (package_name == null || package_name.length() <= 0) {
                L.e(TAG, "openApp() packageName null " + appInfo);
                return;
            }
            Intent launchIntentForPackage = net.easyconn.carman.common.base.x.a().getPackageManager().getLaunchIntentForPackage(package_name);
            if (launchIntentForPackage == null) {
                net.easyconn.carman.common.base.mirror.v.h(context, "未安装此应用");
                return;
            }
            launchIntentForPackage.setFlags(270532608);
            launchIntentForPackage.setAction(appInfo.getAction());
            launchIntentForPackage.setData(appInfo.getUri());
            PendingIntentUtil.getActivity(net.easyconn.carman.common.base.x.a(), 0, launchIntentForPackage).send();
        }
    }

    private static void launchAppBackground(Context context, @Nullable AppInfo appInfo) {
        if (appInfo != null) {
            L.d(TAG, "launchAppBackground: " + appInfo.getPackage_name());
            String package_name = appInfo.getPackage_name();
            if (package_name == null || package_name.length() <= 0) {
                L.e(TAG, "openApp() packageName null " + appInfo);
                return;
            }
            if (net.easyconn.carman.common.base.x.a().getPackageManager().getLaunchIntentForPackage(package_name) == null) {
                net.easyconn.carman.common.base.mirror.v.h(context, "未安装此应用");
                return;
            }
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO != null) {
                BackgroundStartActivity.a(activityO, package_name);
            } else {
                L.e(TAG, "launchAppBackground() activity null");
            }
        }
    }

    private void openApp(Context context, @Nullable AppInfo appInfo) {
        L.w(TAG, "openApp() isAppStarted:" + net.easyconn.carman.b.n().q() + ", appInfo:" + appInfo);
        if ((context instanceof Activity) && !h0.k(net.easyconn.carman.common.base.x.a()).m().n()) {
            try {
                launchApp(context, appInfo);
                return;
            } catch (PendingIntent.CanceledException e7) {
                L.e(TAG, e7);
                return;
            }
        }
        if (z1.A().p()) {
            boolean zQ = net.easyconn.carman.b.n().q();
            Activity activityO = net.easyconn.carman.b.n().o();
            if (!k2.b.h(context)) {
                L.d(TAG, "overlay permission not granted");
            } else {
                if (z1.A().b()) {
                    if (!zQ) {
                        openAppBackground(context, appInfo);
                        return;
                    }
                    try {
                        launchApp(context, appInfo);
                        if (activityO == null || appInfo != null) {
                            return;
                        }
                        activityO.moveTaskToBack(true);
                        return;
                    } catch (PendingIntent.CanceledException e8) {
                        e8.printStackTrace();
                        return;
                    }
                }
                if (z1.A().c()) {
                    if (!zQ) {
                        if (appInfo == null) {
                            openAppBackground(context, null);
                            return;
                        } else {
                            openAppBackground(context, appInfo);
                            return;
                        }
                    }
                    try {
                        launchApp(context, appInfo);
                        toPhoneLauncherBackground();
                        z1.A().o();
                        return;
                    } catch (PendingIntent.CanceledException e9) {
                        L.e(TAG, e9);
                        return;
                    }
                }
            }
        } else if (appInfo != null) {
            ArrayList canControlAndThrowing = OverSeaHelper.getInstance().getCanControlAndThrowing(context);
            if (DrivingModeUtils.isDrivingMOde(context)) {
                if (canControlAndThrowing == null || !canControlAndThrowing.contains(appInfo.getPackage_name())) {
                    net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.forbid_in_driving);
                    return;
                }
                L.d(TAG, "open app in white list when driving mode: " + appInfo.getName());
            }
            DrivingModeUtils.setMirrorFrom(appInfo.getPackage_name());
        }
        if (Config.isSdk()) {
            openAppWithSdk(context, appInfo);
        } else {
            openAppWithStandard(context, appInfo);
        }
    }

    private void openAppBackground(Context context, @Nullable AppInfo appInfo) {
        L.d(TAG, "openAppBackground: " + Build.MANUFACTURER);
        if (BackgroundStartUtil.isOppo()) {
            try {
                launchApp(context, appInfo);
            } catch (PendingIntent.CanceledException e7) {
                L.e(TAG, e7);
            }
        } else {
            launchAppBackground(context, appInfo);
            checkBackgroundStartDialog(context, appInfo);
        }
        if (!z1.A().b()) {
            z1.A().o();
            return;
        }
        L.d(TAG, "onMirroring->>> appInfo:" + appInfo);
        if (appInfo == null) {
            toPhoneLauncher();
        }
    }

    private void openAppWidthPermissionGrand(Context context, @Nullable AppInfo appInfo) {
        dismissHintDialog();
        lambda$checkTrueMirrorState$10(context, appInfo);
    }

    private void openAppWithSdk(Context context, @Nullable AppInfo appInfo) {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO == null) {
            net.easyconn.carman.common.base.mirror.v.j(getLaunchAppText(context));
            return;
        }
        boolean zQ = net.easyconn.carman.b.n().q();
        boolean zH = k2.b.h(activityO);
        boolean zL = o0.z().l();
        L.d(TAG, "openAppWithSdk() isForeground:" + zQ + ", hasSystemAlertWindowPermission:" + zH + ", canTureMirror:" + zL);
        if (zH && zL) {
            openAppWidthPermissionGrand(context, appInfo);
        } else {
            openAppWithStandard(context, appInfo);
        }
    }

    private void openAppWithStandard(final Context context, @Nullable final AppInfo appInfo) {
        L.d(TAG, "openAppWithStandard: ");
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.bridge.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f54035b.lambda$openAppWithStandard$9(context, appInfo);
            }
        });
    }

    private static void showBackgroundStartDialog(final Context context) {
        L.d(TAG, "showBackgroundStartDialog: " + mNotShowBackgroundStartDialog);
        if (mNotShowBackgroundStartDialog) {
            return;
        }
        MirrorCheckedDialog mirrorCheckedDialog = mBackgroundStartDialog;
        if (mirrorCheckedDialog == null || !mirrorCheckedDialog.isShowing()) {
            MirrorCheckedDialog mirrorCheckedDialog2 = (MirrorCheckedDialog) net.easyconn.carman.common.base.mirror.d.c(context, MirrorCheckedDialog.class);
            mBackgroundStartDialog = mirrorCheckedDialog2;
            if (mirrorCheckedDialog2 != null) {
                mirrorCheckedDialog2.setTitle(net.easyconn.carman.common.R.string.notice);
                mBackgroundStartDialog.setContent(context.getString(net.easyconn.carman.common.R.string.open_background_start_permission).replace(context.getString(net.easyconn.carman.common.R.string.placeholder_app), AppInfoUtil.getSelfAppName(context)));
                mBackgroundStartDialog.setCenterEnterText(net.easyconn.carman.common.R.string.i_know);
                mBackgroundStartDialog.setCanceledOnTouchOutside(false);
                mBackgroundStartDialog.setActionListener(new MirrorCheckedDialog.e() { // from class: net.easyconn.carman.bridge.OpenMirrorAppBridgeImpl.1
                    @Override // net.easyconn.carman.common.base.mirror.MirrorCheckedDialog.e
                    public void onEnterClick(boolean z6) {
                        SpUtil.put(context, OpenMirrorAppBridgeImpl.SP_SHOW_BACKGROUD_START_DIALOG, Boolean.valueOf(z6));
                    }
                });
                mBackgroundStartDialog.show();
                mNotShowBackgroundStartDialog = true;
            }
        }
    }

    private void showHintDialog(Context context, String str, String str2) {
        if (this.mHintDialog == null) {
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorStandardDialog.class);
            this.mHintDialog = mirrorStandardDialog;
            if (mirrorStandardDialog != null) {
                mirrorStandardDialog.setTitle(str);
                this.mHintDialog.setContent(str2);
                this.mHintDialog.setCenterEnterText(net.easyconn.carman.common.R.string.i_know);
                this.mHintDialog.setCanceledOnTouchOutside(false);
                this.mHintDialog.show();
                this.mHintDialog.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.bridge.k
                    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                    public final void a(int i7) {
                        this.f54026a.lambda$showHintDialog$6(i7);
                    }
                });
            }
        }
    }

    private void toPhoneLauncherBackground() {
        L.d(TAG, "toPhoneLauncherBackground");
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.addFlags(268435456);
        net.easyconn.carman.common.base.x.a().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toTrueMirror, reason: merged with bridge method [inline-methods] */
    public void lambda$checkTrueMirrorState$10(final Context context, @Nullable final AppInfo appInfo) {
        try {
            BacKMirrorTools.INSTANCE.stopSafeDriveOverlay();
            boolean zQ = net.easyconn.carman.b.n().q();
            final Activity activityO = net.easyconn.carman.b.n().o();
            L.d(TAG, "toTrueMirror() appStarted:" + zQ + ", topActivity:" + activityO);
            if (zQ) {
                launchApp(context, appInfo);
            } else {
                launchAppBackground(context, appInfo);
            }
            Runnable runnable = new Runnable() { // from class: net.easyconn.carman.bridge.q
                @Override // java.lang.Runnable
                public final void run() {
                    OpenMirrorAppBridgeImpl.lambda$toTrueMirror$5(context, appInfo, activityO);
                }
            };
            if (zQ && appInfo == null) {
                toPhoneLauncherBackground();
            }
            runnable.run();
        } catch (PendingIntent.CanceledException e7) {
            L.e(TAG, e7);
        }
    }

    private void updateHintDialog(Context context, String str) {
        updateHintDialog(context, context.getString(net.easyconn.carman.common.R.string.notice), str);
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void callbackMirrorStatusChange(int i7) {
        L.d(TAG, "callbackMirrorStatusChange: cardId=" + i7);
        OpenMirrorAppBridgeInterface.OnAppStatusCallback onAppStatusCallback = this.mAppStatusCallback;
        if (onAppStatusCallback != null) {
            onAppStatusCallback.onMirrorStatusChange(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void callbackTwinSpaceAppLaunch(@NonNull String str) {
        OpenMirrorAppBridgeInterface.OnAppStatusCallback onAppStatusCallback = this.mAppStatusCallback;
        if (onAppStatusCallback != null) {
            onAppStatusCallback.onTwinSpaceAppLaunch(str);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void checkShowMirrorControlToast() {
        if (!this.showToast) {
            L.e(TAG, "checkShowMirrorControlToast() return because showToast is false");
            return;
        }
        b0 b0VarM = h0.k(net.easyconn.carman.common.base.x.a()).m();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = b0VarM.M();
        if (ecp_c2p_client_infoM != null) {
            if (b0VarM.k0()) {
                L.d(TAG, "checkShowMirrorControlToast() return because isNiProduct");
                return;
            }
            if (b0.x0()) {
                L.d(TAG, "clientInfo.supportBleHid(): " + ecp_c2p_client_infoM.e0());
                if (!ecp_c2p_client_infoM.e0()) {
                    l2.e.h(net.easyconn.carman.common.base.x.a().getString(net.easyconn.carman.common.R.string.wifi_can_not_controll_hint));
                    this.showToast = false;
                    return;
                }
                Boolean boolSupportHidTouch = KeyCodeEventUtil.supportHidTouch();
                boolean zIsBlueToothA2DPConnectedOrHeadsetConnected = BluetoothUtil.isBlueToothA2DPConnectedOrHeadsetConnected();
                L.d(TAG, "checkShowMirrorControlToast() supportHidTouch:" + boolSupportHidTouch + ", bluetoothConnected:" + zIsBlueToothA2DPConnectedOrHeadsetConnected);
                if (boolSupportHidTouch != null && !boolSupportHidTouch.booleanValue()) {
                    l2.e.h(net.easyconn.carman.common.base.x.a().getString(net.easyconn.carman.common.R.string.wifi_can_not_support_hid_hint));
                    this.showToast = false;
                } else {
                    if (zIsBlueToothA2DPConnectedOrHeadsetConnected) {
                        return;
                    }
                    l2.e.h(net.easyconn.carman.common.base.x.a().getString(net.easyconn.carman.common.R.string.wifi_can_not_controll_with_blutooth_hint));
                    this.showToast = false;
                }
            }
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public boolean isFloatMirror() {
        return this.isFloatMirror;
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public boolean isMoveToBackWhenMirrorMode() {
        return this.moveToBackWhenMirrorMode;
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openFloatMirror(Context context) {
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            net.easyconn.carman.common.base.mirror.v.f(context, net.easyconn.carman.common.R.string.not_support_operation_unlock_screen);
            return;
        }
        L.d(TAG, "openFloatMirror");
        VmFloatBridge.getImpl().setFloatMirror(false);
        saveAndSyncFloatMirrorState(context, true);
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openMirror(Context context) {
        L.d(TAG, "openMirror");
        OpenMirrorAppBridge.getImpl().callbackMirrorStatusChange(0);
        openApp(context, null);
        if (z1.A().p()) {
            i1.onAction(NewMotion.SPLIT_MIRROR_CLICK.value, "");
            h0.k(context).m().C0("SplitMirror", MusicPlayerStatusManager.isOriginalPlaying());
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openMirrorApp(Context context, String str, @Nullable String str2, @Nullable Uri uri) {
        AppInfo appInfoB;
        if (str == null || str.length() <= 0 || (appInfoB = g5.f.D().B(str)) == null) {
            openApp(context, null);
        } else {
            if (str2 != null) {
                appInfoB.setAction(str2);
            }
            if (uri != null) {
                appInfoB.setUri(uri);
            }
            openApp(context, appInfoB);
        }
        OpenMirrorAppBridge.getImpl().callbackMirrorStatusChange(0);
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void removeMirrorReqeustRunnable(boolean z6) {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            ((BaseActivity) activityO).E(this.mirrorReqeustRunnable);
            if (!z6) {
                this.mirrorReqeustRunnable.runnable = null;
            }
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (z6 || !h0.k(applicationA).m().d0()) {
            return;
        }
        h0.k(applicationA).r();
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void saveAndSyncFloatMirrorState(Context context, boolean z6) {
        setFloatMirror(z6);
        OpenMirrorAppBridge.getImpl().callbackMirrorStatusChange(1);
        j4.z zVar = new j4.z(net.easyconn.carman.common.base.x.a());
        zVar.a(21, z6 ? 1 : 2);
        h0.k(context).m().e(zVar);
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setAppStatusCallback(@Nullable OpenMirrorAppBridgeInterface.OnAppStatusCallback onAppStatusCallback) {
        this.mAppStatusCallback = onAppStatusCallback;
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setFloatMirror(boolean z6) {
        this.isFloatMirror = z6;
        L.d(TAG, "setFloatMirror: " + z6);
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setMoveToBackWhenMirrorMode(boolean z6) {
        this.moveToBackWhenMirrorMode = z6;
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setShowMirrorControlToast(boolean z6) {
        this.showToast = z6;
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void status(String str) {
        PackageManager packageManager;
        PackageInfo packageInfo;
        try {
            if (!z1.A().p() || (packageInfo = (packageManager = net.easyconn.carman.common.base.x.a().getPackageManager()).getPackageInfo(str, 0)) == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put("packageName", packageInfo.packageName);
            map.put("appName", packageInfo.applicationInfo.loadLabel(packageManager).toString());
            map.put("appVersionName", packageInfo.versionName);
            map.put("appVersionCode", packageInfo.versionCode + "");
        } catch (PackageManager.NameNotFoundException e7) {
            L.e(TAG, e7);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void toPhoneLauncher() {
        boolean zQ = net.easyconn.carman.b.n().q();
        Activity activityO = net.easyconn.carman.b.n().o();
        L.d(TAG, "appStarted:" + zQ + ", topActivity:" + activityO);
        if (!zQ || activityO == null) {
            toPhoneLauncherBackground();
        } else {
            activityO.moveTaskToBack(true);
        }
    }

    private void updateHintDialog(Context context, String str, String str2) {
        MirrorStandardDialog mirrorStandardDialog = this.mHintDialog;
        if (mirrorStandardDialog == null) {
            showHintDialog(context, str, str2);
        } else if (mirrorStandardDialog.isShowing()) {
            this.mHintDialog.setTitle(str);
            this.mHintDialog.setContent(str2);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openMirror(final Context context, final OpenMirrorAppBridgeInterface.OnFailCallback onFailCallback) {
        L.d(TAG, "openAppWithStandard: ");
        if (ScreenBrightnessUtils.isScreenOffOrLocked() && !h0.k(net.easyconn.carman.common.base.x.a()).m().S0()) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.not_support_operation_unlock_screen);
        } else {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.bridge.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54030b.lambda$openMirror$2(context, onFailCallback);
                }
            });
        }
    }
}
