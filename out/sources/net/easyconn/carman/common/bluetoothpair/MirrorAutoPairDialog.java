package net.easyconn.carman.common.bluetoothpair;

import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorAutoPairDialog extends MirrorDialog implements p.h {
    private static final String TAG = "MirrorAutoPairDialog";

    @Nullable
    private MirrorAutoPairView autoPairView;
    private MirrorFloatMirrorBluetoothView floatMirrorBluetoothView;

    public interface a {
    }

    public MirrorAutoPairDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        b0 b0VarM = h0.k(getContext()).m();
        setCancelable(false);
        setClickable(true);
        setCanceledOnTouchOutside(false);
        if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) {
            MirrorFloatMirrorBluetoothView mirrorFloatMirrorBluetoothView = new MirrorFloatMirrorBluetoothView(getContext());
            this.floatMirrorBluetoothView = mirrorFloatMirrorBluetoothView;
            addView(mirrorFloatMirrorBluetoothView, layoutParams);
        } else {
            MirrorAutoPairView mirrorAutoPairView = new MirrorAutoPairView(getContext());
            this.autoPairView = mirrorAutoPairView;
            addView(mirrorAutoPairView, layoutParams);
        }
        p.N().z(this);
        initView();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean cancelable() {
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean canceledOnTouchOutside() {
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return 0;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean initBySelf() {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public boolean onConnected() {
        L.d(TAG, "onConnected");
        net.easyconn.carman.j.p(new t(this));
        return true;
    }

    public void onDisconnected() {
        L.d(TAG, "onDisconnected");
        net.easyconn.carman.j.p(new t(this));
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void onDismiss(int i7) {
        super.onDismiss(i7);
        p.N().v0(this);
        L.d(TAG, " send bt dismiss eventbus");
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void onShow() {
        super.onShow();
        p.N().z(this);
        BacKMirrorTools.INSTANCE.stopSafeDriveOverlay();
        if (net.easyconn.carman.common.base.mirror.h.f().e("MirrorWechatSendLayer") != null) {
            net.easyconn.carman.common.base.mirror.h.f().q();
        }
    }

    public void onStateChange() {
        MirrorAutoPairView mirrorAutoPairView = this.autoPairView;
        if (mirrorAutoPairView != null) {
            mirrorAutoPairView.x();
        }
    }

    @Override // net.easyconn.carman.common.bluetoothpair.p.h
    public void onTimeOut() {
        L.d(TAG, "onTimeOut");
        MirrorAutoPairView mirrorAutoPairView = this.autoPairView;
        if (mirrorAutoPairView != null) {
            mirrorAutoPairView.onTimeOut();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void runShowAnimator() {
        this.vShade.setBackgroundColor(getShadeColor());
    }

    public void setDialogCallBack(a aVar) {
        MirrorAutoPairView mirrorAutoPairView = this.autoPairView;
        if (mirrorAutoPairView != null) {
            mirrorAutoPairView.setDialogCallBack(aVar);
            return;
        }
        MirrorFloatMirrorBluetoothView mirrorFloatMirrorBluetoothView = this.floatMirrorBluetoothView;
        if (mirrorFloatMirrorBluetoothView != null) {
            mirrorFloatMirrorBluetoothView.setDialogCallBack(aVar);
        }
    }
}
