package net.easyconn.carman.utils;

import android.app.Activity;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorLoadingDialog;

/* JADX INFO: loaded from: classes8.dex */
public class BleConnectPresenter {
    public static final int REQUSET_BLUETOOTH = 100001;
    private static final String TAG = "BleConnectPresenter";
    private static final int WAIT_TIME_OUT = 15000;
    private static BleConnectPresenter mInstance;

    @Nullable
    private String mBleMacAddress;

    @Nullable
    private MirrorLoadingDialog mConnectDialog;
    private boolean mScanDialogShowing = false;
    private final Runnable mTimeoutRunnable = new Runnable() { // from class: net.easyconn.carman.utils.BleConnectPresenter.1
        @Override // java.lang.Runnable
        public void run() {
            L.d(BleConnectPresenter.TAG, "mTimeoutRunnable run");
            BleConnectPresenter.this.dismissDialog();
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.conn_failure_please_retry);
        }
    };

    @NonNull
    private final n1.b hudListener = new n1.b() { // from class: net.easyconn.carman.utils.BleConnectPresenter.2
        @Override // n1.b
        public void onDeviceConnected(@NonNull IDevice iDevice) {
            BleConnectPresenter.this.mBleMacAddress = iDevice.f53955j0;
            if (BleConnectPresenter.this.getTopFragment() instanceof n1.b) {
                ((n1.b) BleConnectPresenter.this.getTopFragment()).onDeviceConnected(iDevice);
            }
        }

        @Override // n1.b
        public void onDeviceDisconnected(@Nullable IDevice iDevice, int i7) {
            L.d(BleConnectPresenter.TAG, "onDeviceDisconnected: " + i7);
        }

        @Override // n1.b
        public void onError(IErrorEvent iErrorEvent) {
            L.e(BleConnectPresenter.TAG, "onError-> " + iErrorEvent);
        }

        @Override // n1.b
        public /* bridge */ /* synthetic */ void onFoundBluetoothGatt(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
            super.onFoundBluetoothGatt(bluetoothGatt, bluetoothGattCharacteristic, z6);
        }

        @Override // n1.b
        public void onReadDeviceInfo(@NonNull IDevice iDevice) {
        }

        @Override // n1.b
        public /* bridge */ /* synthetic */ void onReceiveBleConnected(boolean z6) {
            super.onReceiveBleConnected(z6);
        }

        @Override // n1.b
        public void onScanDevice(@NonNull IDevice iDevice, boolean z6) {
            L.d(BleConnectPresenter.TAG, "onScanDevice-> " + BleConnectPresenter.this.mBleMacAddress);
            if (TextUtils.equals(iDevice.f53955j0, BleConnectPresenter.this.mBleMacAddress)) {
                k1.b.c0().Z(iDevice);
            }
        }

        @Override // n1.b
        public void onScanError(@NonNull String str) {
            L.e(BleConnectPresenter.TAG, "onScanError-> " + str);
        }

        @Override // n1.b
        public void onStartScan() {
            L.d(BleConnectPresenter.TAG, "onStartScan");
        }

        @Override // n1.b
        public void onStopScan() {
            L.d(BleConnectPresenter.TAG, "onStopScan");
        }
    };

    private BleConnectPresenter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f57749b.lambda$dismissDialog$3();
            }
        });
    }

    public static BleConnectPresenter getInstance() {
        if (mInstance == null) {
            synchronized (BleConnectPresenter.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new BleConnectPresenter();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Fragment getTopFragment() {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            return ((BaseActivity) activityO).g0();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissDialog$3() {
        MirrorLoadingDialog mirrorLoadingDialog = this.mConnectDialog;
        if (mirrorLoadingDialog != null) {
            mirrorLoadingDialog.dismiss();
            this.mConnectDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showDialog$2(int i7) {
        L.d(TAG, "onDismiss() dismissType:" + i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showDialog, reason: merged with bridge method [inline-methods] */
    public void lambda$startConnect$1() {
        MirrorLoadingDialog mirrorLoadingDialog = this.mConnectDialog;
        if (mirrorLoadingDialog != null && mirrorLoadingDialog.isShowing()) {
            L.d(TAG, "connect dialog is showing");
            return;
        }
        MirrorLoadingDialog mirrorLoadingDialog2 = (MirrorLoadingDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorLoadingDialog.class);
        this.mConnectDialog = mirrorLoadingDialog2;
        if (mirrorLoadingDialog2 != null) {
            mirrorLoadingDialog2.setCanceledOnTouchOutside(false);
            this.mConnectDialog.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.utils.m
                @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                public final void a(int i7) {
                    BleConnectPresenter.lambda$showDialog$2(i7);
                }
            });
            this.mConnectDialog.show();
        }
    }

    public void clearPairInfo() {
        this.mBleMacAddress = null;
        disconnectDevice();
    }

    public void disconnectDevice() {
        if (k1.b.c0().j0()) {
            k1.b.c0().b0(true);
        }
    }

    public void init() {
        if (!Config.isSdk()) {
            L.d(TAG, "not init");
        } else if (!m2.e.h().z() && !m2.e.h().R()) {
            L.d(TAG, "init not support ble connect");
        } else {
            k1.b.c0().g0(net.easyconn.carman.common.base.x.a(), net.easyconn.carman.bluetooth.b.a.HUD);
            k1.b.c0().v0(this.hudListener);
        }
    }

    public boolean isScanDialogShowing() {
        return this.mScanDialogShowing;
    }

    public boolean isSupport() {
        return !TextUtils.isEmpty(this.mBleMacAddress);
    }

    public void preInit() {
        if (!Config.isSdk()) {
            L.d(TAG, "not preInit");
            return;
        }
        if (!m2.e.h().z() && !m2.e.h().R()) {
            L.d(TAG, "preInit not support ble connect");
            return;
        }
        BuildConfigBridge.setEnvironmentType(f2.b.e().f());
        net.easyconn.carman.h.c().e(net.easyconn.carman.common.base.x.a(), new net.easyconn.carman.h.b() { // from class: net.easyconn.carman.utils.n
            @Override // net.easyconn.carman.h.b
            public final void a(String str) {
                L.d("ble_protocol", str);
            }
        }, BuildConfigBridge.getImpl().getEnvironment().b(), BuildConfigBridge.getImpl().getBuildType().equals("sandbox") ? "https://wxlinktest.sinaapp.com" : "https://wxlink.sinaapp.com");
        net.easyconn.carman.h.c().z(q2.h0.F().x());
    }

    public void reset() {
        net.easyconn.carman.j.i().n(this.mTimeoutRunnable);
        dismissDialog();
    }

    public void setBleMacAddress(String str) {
        this.mBleMacAddress = str;
    }

    public void setScanDialogShowing(boolean z6) {
        this.mScanDialogShowing = z6;
    }

    public void startConnect() {
        net.easyconn.carman.j.i().n(this.mTimeoutRunnable);
        net.easyconn.carman.j.i().g(this.mTimeoutRunnable, 15000);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f57746b.lambda$startConnect$1();
            }
        });
    }

    public void startUIScan() {
        k1.b.c0().z0();
    }
}
