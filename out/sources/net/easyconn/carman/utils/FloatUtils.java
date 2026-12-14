package net.easyconn.carman.utils;

import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.VmFloatBridge;
import net.easyconn.carman.mirror.vm.VM2RomPresenter;

/* JADX INFO: loaded from: classes8.dex */
public class FloatUtils {
    public static final String KEY_FLOATING_MIRROR = "key_floating_mirror";
    public static final String TAG = "FloatUtils";
    public static int splitMirrorWidth;

    public static boolean isShowFloatKey() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "key_floating_mirror", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runOnVmFloatStatus$1(OpenAndSafeDriveAppState openAndSafeDriveAppState, final Runnable runnable) {
        openAndSafeDriveAppState.runOnEasyConnect(new Runnable() { // from class: net.easyconn.carman.utils.x
            @Override // java.lang.Runnable
            public final void run() {
                net.easyconn.carman.j.q(runnable, 1000L);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runOnVmFloatStatus$2(final OpenAndSafeDriveAppState openAndSafeDriveAppState, final Runnable runnable) {
        net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.utils.w
            @Override // java.lang.Runnable
            public final void run() {
                FloatUtils.lambda$runOnVmFloatStatus$1(openAndSafeDriveAppState, runnable);
            }
        }, 500L);
    }

    public static void runOnVmFloatStatus(final Runnable runnable) {
        VmFloatBridge.getImpl().setFloatMirror(true);
        VmFloatBridge.getImpl().syncFloatMirrorState(true);
        VM2RomPresenter.f56034i.j(null);
        final OpenAndSafeDriveAppState openAndSafeDriveAppState = OpenAndSafeDriveAppState.getInstance();
        openAndSafeDriveAppState.runOnProjectDisConnect(new Runnable() { // from class: net.easyconn.carman.utils.y
            @Override // java.lang.Runnable
            public final void run() {
                FloatUtils.lambda$runOnVmFloatStatus$2(openAndSafeDriveAppState, runnable);
            }
        });
    }

    public static void setShowFloatKey(boolean z6) {
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "key_floating_mirror", Boolean.valueOf(z6));
    }

    public static boolean supportShowFlotMirror() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) {
            return true;
        }
        return OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.a1();
    }
}
