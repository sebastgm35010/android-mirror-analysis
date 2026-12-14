package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.view.MirrorSafeDriveDialog;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class OpenAndSafeDriveAppState implements net.easyconn.carman.common.bluetoothpair.p.h {
    public static final int CHANGE_LANDSCAPE = 0;
    public static final int CLEAR_RUNNABLE_TIME_WHEN_SWITCH_EC = 10000;
    public static final int OPEN_APP_FROM_COVER_CLICK = 6;
    public static final int OPEN_APP_FROM_HOME_CLICK = 1;
    public static final int OPEN_APP_FROM_HOME_EC_MIRROR = 8;
    public static final int OPEN_APP_FROM_MANAGE_APP = 7;
    public static final int OPEN_APP_FROM_MAP_NAVI_CLICK = 3;
    public static final int OPEN_APP_FROM_NAVI_NAVI_VOCE = 4;
    public static final int OPEN_APP_FROM_OPEN_VOICE = 2;
    public static final int OPEN_APP_FROM_WRC_CLICK = 5;
    private static final int OPEN_APP_SHOW_OVERLAY = 2;
    private static final int OPEN_APP_SHOW_REQUEST_SCREEN = 3;
    private static final int OPEN_APP_SHOW_SAFE_DRIVE = 1;
    private static final int OPEN_APP_STATE_NONE = 0;
    public static final int RUNNABLE_TIME_WHEN_SWITCH_EC = 2000;
    private static final String TAG = "OpenAndSafeDriveAppState";
    private static volatile OpenAndSafeDriveAppState instance;
    private final DelayClear delayClear;
    private final DelayDisConnectRunnable delayDisConnectRunnable;
    private final DelayRunnable delayRunnable;
    private MirrorSafeDriveDialog dialog;
    private final RequestPermission requestPermission;
    private final List<Runnable> runnableList = new ArrayList();
    private final List<Runnable> projectDisconnectRunnableList = new ArrayList();
    private boolean isSafeDriveShowed = false;
    private boolean isRequestOverLay = false;

    public enum ConnectState {
        ECCONNECT_NOT_CONNECTED,
        ECCONNECT_CONNECTING,
        ECCONNECT_CONNECTED
    }

    private static class DelayClear implements Runnable {
        private DelayClear() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenAndSafeDriveAppState openAndSafeDriveAppState = OpenAndSafeDriveAppState.getInstance();
            if (openAndSafeDriveAppState == null || openAndSafeDriveAppState.runnableList.isEmpty()) {
                return;
            }
            synchronized (openAndSafeDriveAppState.runnableList) {
                L.e(OpenAndSafeDriveAppState.TAG, "DelayClear size = " + openAndSafeDriveAppState.runnableList.size());
                openAndSafeDriveAppState.runnableList.clear();
            }
        }
    }

    private static class DelayDisConnectRunnable implements Runnable {
        private DelayDisConnectRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable;
            OpenAndSafeDriveAppState openAndSafeDriveAppState = OpenAndSafeDriveAppState.getInstance();
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
            if (openAndSafeDriveAppState == null || openAndSafeDriveAppState.projectDisconnectRunnableList.isEmpty() || !b0VarM.n()) {
                return;
            }
            synchronized (openAndSafeDriveAppState.projectDisconnectRunnableList) {
                try {
                    L.e(OpenAndSafeDriveAppState.TAG, "DelayRunnable size = " + openAndSafeDriveAppState.projectDisconnectRunnableList.size());
                    Iterator it = openAndSafeDriveAppState.projectDisconnectRunnableList.iterator();
                    if (it.hasNext() && (runnable = (Runnable) it.next()) != null) {
                        runnable.run();
                    }
                    openAndSafeDriveAppState.projectDisconnectRunnableList.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static class DelayRunnable implements Runnable {
        private DelayRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable;
            OpenAndSafeDriveAppState openAndSafeDriveAppState = OpenAndSafeDriveAppState.getInstance();
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
            if (openAndSafeDriveAppState == null || openAndSafeDriveAppState.runnableList.isEmpty() || !b0VarM.n() || !b0VarM.k0()) {
                return;
            }
            synchronized (openAndSafeDriveAppState.runnableList) {
                try {
                    L.e(OpenAndSafeDriveAppState.TAG, "DelayRunnable size = " + openAndSafeDriveAppState.runnableList.size());
                    Iterator it = openAndSafeDriveAppState.runnableList.iterator();
                    if (it.hasNext() && (runnable = (Runnable) it.next()) != null) {
                        runnable.run();
                    }
                    openAndSafeDriveAppState.runnableList.clear();
                    net.easyconn.carman.j.i().n(openAndSafeDriveAppState.delayClear);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OpenAction {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OpenAppState {
    }

    private static class RequestPermission {
        Runnable cancelRunnable;
        Runnable denyRunnable;
        int openAppSource;
        Runnable sureRunnable;

        private RequestPermission() {
            this.openAppSource = -1;
        }

        private void reset() {
            this.openAppSource = -1;
            this.cancelRunnable = null;
            this.sureRunnable = null;
            this.denyRunnable = null;
        }
    }

    public OpenAndSafeDriveAppState() {
        this.requestPermission = new RequestPermission();
        this.delayClear = new DelayClear();
        this.delayRunnable = new DelayRunnable();
        this.delayDisConnectRunnable = new DelayDisConnectRunnable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConnectState getConnectState() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (net.easyconn.carman.common.base.o0.z().O()) {
            return ConnectState.ECCONNECT_CONNECTED;
        }
        return b0VarM.n() ? ConnectState.ECCONNECT_CONNECTING : ConnectState.ECCONNECT_NOT_CONNECTED;
    }

    public static OpenAndSafeDriveAppState getInstance() {
        if (instance == null) {
            synchronized (OpenAndSafeDriveAppState.class) {
                try {
                    if (instance == null) {
                        instance = new OpenAndSafeDriveAppState();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openSafeNext$0(Runnable runnable, boolean z6) {
        if (z6) {
            runOnMain(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOverLay$1() {
        this.isRequestOverLay = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSafeNext(@Nullable Context context, @Nullable Runnable runnable, @Nullable final Runnable runnable2, @Nullable Runnable runnable3, int i7) {
        if (i7 == 7) {
            runOnMain(runnable2);
            return;
        }
        DialogTips dialogTips = new DialogTips();
        dialogTips.setCancelRunnable(runnable);
        dialogTips.setSureRunnable(runnable2);
        dialogTips.setDenyRunnable(runnable3);
        dialogTips.setLand(true);
        dialogTips.setShowPostNotificationBar(true);
        dialogTips.setShowToMirror(true);
        PermissionCheck.checkEasyConnPermissions(dialogTips, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.utils.r0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                this.f57759b.lambda$openSafeNext$0(runnable2, z6);
            }
        });
    }

    private void showOverLay(@Nullable Runnable runnable, @Nullable Runnable runnable2, @Nullable Runnable runnable3) {
        k2.b.r(new i2.h() { // from class: net.easyconn.carman.utils.OpenAndSafeDriveAppState.2
            @Override // i2.h
            public void onCancelClick() {
                k2.b.i();
            }

            @Override // i2.h
            public void onEnterClick() {
                L.d(OpenAndSafeDriveAppState.TAG, "setting requestOverLay: " + OpenAndSafeDriveAppState.this.isRequestOverLay);
                if (OpenAndSafeDriveAppState.this.isRequestOverLay) {
                    return;
                }
                OpenAndSafeDriveAppState.this.isRequestOverLay = true;
                Activity activityO = net.easyconn.carman.b.n().o();
                k2.b.o(activityO);
                net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(activityO).m();
                if (OpenAndSafeDriveAppState.this.requestPermission.openAppSource == 6) {
                    L.d(OpenAndSafeDriveAppState.TAG, "open from phone cover click");
                    return;
                }
                if (OpenAndSafeDriveAppState.getInstance().getConnectState() == ConnectState.ECCONNECT_CONNECTED && b0VarM.a0()) {
                    net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.please_operation_phone);
                }
                if (activityO instanceof BaseActivity) {
                    ((BaseActivity) activityO).B();
                }
            }
        }, this.requestPermission.openAppSource, new Runnable() { // from class: net.easyconn.carman.utils.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f57762b.lambda$showOverLay$1();
            }
        });
    }

    public void changeLandscape(@NotNull Activity activity, boolean z6, @Nullable Runnable runnable, @Nullable Runnable runnable2) {
        if (z6 || k2.b.h(activity)) {
            runOnMain(runnable2);
            return;
        }
        showOverLay(runnable, runnable2, runnable);
        RequestPermission requestPermission = this.requestPermission;
        requestPermission.sureRunnable = runnable2;
        requestPermission.cancelRunnable = runnable;
        requestPermission.openAppSource = 0;
    }

    public boolean isSafeDriveShowed() {
        return this.isSafeDriveShowed;
    }

    public void onActivityResult(Activity activity, int i7, int i8, Intent intent) {
        if (i7 != 10006 || activity == null) {
            return;
        }
        onActivityStart(activity);
    }

    public void onActivityStart(Activity activity) {
        boolean zK = k2.b.k();
        L.d(TAG, "isDrawOverlayDialogShow: " + zK);
        if (zK && activity != null) {
            this.isRequestOverLay = false;
            if (!k2.b.h(activity)) {
                L.d(TAG, "not grant DrawOverlays permission");
            } else {
                runOnMain(this.requestPermission.sureRunnable);
                k2.b.i();
            }
        }
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public boolean onConnected() {
        return false;
    }

    public void onDisconnected() {
    }

    public void onEasyConnect(boolean z6) {
        Runnable next;
        if (!z6) {
            if (net.easyconn.carman.common.bluetoothpair.p.N().T()) {
                net.easyconn.carman.common.bluetoothpair.p.N().v0(getInstance());
                return;
            }
            return;
        }
        synchronized (this.runnableList) {
            try {
                Iterator<Runnable> it = this.runnableList.iterator();
                if (it.hasNext() && (next = it.next()) != null) {
                    next.run();
                }
                this.runnableList.clear();
                net.easyconn.carman.j.i().n(this.delayClear);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onStateChange() {
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public void onTimeOut() {
    }

    public void openSafe(@Nullable Context context, @Nullable Runnable runnable, @Nullable Runnable runnable2, @Nullable Runnable runnable3) {
        openSafe(context, runnable, runnable2, runnable3, 1);
    }

    public void runOnEasyConnect(Runnable runnable, boolean z6) {
        synchronized (this.runnableList) {
            if (runnable != null) {
                try {
                    net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
                    if (net.easyconn.carman.common.base.o0.z().O()) {
                        L.d(TAG, "runOnEasyConnect ec isConnected");
                        if (z6) {
                            b0VarM.f1(" runOnEasyConnect ec is not sure foreground ");
                        }
                        runnable.run();
                    } else if (b0VarM.k0()) {
                        runnable.run();
                    } else if (b0VarM.n()) {
                        L.d(TAG, "runOnEasyConnect ec isConnecting ");
                        if (!this.runnableList.contains(runnable)) {
                            this.runnableList.add(runnable);
                        }
                        if (z6) {
                            b0VarM.f1(" runOnEasyConnect ec isConnecting ");
                        }
                        if (b0VarM.k0()) {
                            net.easyconn.carman.j.i().g(this.delayRunnable, 2000);
                        } else {
                            net.easyconn.carman.j.i().g(this.delayClear, 10000);
                        }
                    } else {
                        runnable.run();
                        L.d(TAG, "runOnEasyConnect ec is not connect ");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void runOnMain(Runnable runnable) {
        if (runnable != null) {
            net.easyconn.carman.j.p(runnable);
        }
    }

    public void runOnProjectDisConnect(Runnable runnable) {
        synchronized (this.projectDisconnectRunnableList) {
            if (runnable != null) {
                try {
                    net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
                    if (!net.easyconn.carman.common.base.o0.z().O()) {
                        L.d(TAG, "runOnProjectDisConnect ec isConnected");
                        runnable.run();
                    } else if (b0VarM.k0()) {
                        runnable.run();
                    } else {
                        L.d(TAG, "runOnProjectDisConnect ec isConnecting ");
                        if (!this.projectDisconnectRunnableList.contains(runnable)) {
                            this.projectDisconnectRunnableList.add(runnable);
                        }
                        net.easyconn.carman.j.i().g(this.delayDisConnectRunnable, 2000);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setSafeDriveShowed(boolean z6) {
        this.isSafeDriveShowed = z6;
    }

    public void openSafe(@Nullable final Context context, @Nullable final Runnable runnable, @Nullable final Runnable runnable2, @Nullable final Runnable runnable3, final int i7) {
        if (getConnectState() == ConnectState.ECCONNECT_NOT_CONNECTED) {
            runOnMain(runnable2);
            return;
        }
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.not_support_operation_unlock_screen);
            return;
        }
        if (!MirrorSafeDriveDialog.needShow()) {
            openSafeNext(context, runnable, runnable2, runnable3, i7);
            return;
        }
        MirrorSafeDriveDialog mirrorSafeDriveDialog = this.dialog;
        if (mirrorSafeDriveDialog != null && mirrorSafeDriveDialog.isShowing()) {
            this.dialog.dismiss();
        }
        MirrorSafeDriveDialog mirrorSafeDriveDialog2 = i7 == 6 ? (MirrorSafeDriveDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorSafeDriveDialog.class) : (MirrorSafeDriveDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorSafeDriveDialog.class);
        if (mirrorSafeDriveDialog2 != null) {
            mirrorSafeDriveDialog2.show();
            this.dialog = mirrorSafeDriveDialog2;
        } else {
            this.dialog = null;
        }
        MirrorSafeDriveDialog mirrorSafeDriveDialog3 = this.dialog;
        if (mirrorSafeDriveDialog3 != null) {
            mirrorSafeDriveDialog3.setOnDialogActionListener(new MirrorSafeDriveDialog.b() { // from class: net.easyconn.carman.utils.OpenAndSafeDriveAppState.1
                @Override // net.easyconn.carman.common.view.MirrorSafeDriveDialog.b
                public void onSure() {
                    OpenAndSafeDriveAppState.this.openSafeNext(context, runnable, runnable2, runnable3, i7);
                }
            });
        }
    }
}
