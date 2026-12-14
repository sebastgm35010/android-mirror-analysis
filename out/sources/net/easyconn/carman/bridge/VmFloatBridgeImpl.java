package net.easyconn.carman.bridge;

import android.app.Application;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class VmFloatBridgeImpl implements VmFloatBridgeInterface {
    private static final String TAG = "VmFloatBridgeImpl";
    private boolean isFloatMirror;

    @Override // net.easyconn.carman.bridge.VmFloatBridgeInterface
    public boolean isFloatMirror() {
        return this.isFloatMirror;
    }

    @Override // net.easyconn.carman.bridge.VmFloatBridgeInterface
    public void setFloatMirror(boolean z6) {
        if (this.isFloatMirror != z6) {
            this.isFloatMirror = z6;
            L.ps(TAG, "setFloatMirror: " + z6);
        }
    }

    @Override // net.easyconn.carman.bridge.VmFloatBridgeInterface
    public void syncFloatMirrorState(boolean z6) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        j4.z zVar = new j4.z(applicationA);
        zVar.a(103, z6 ? 1 : 2);
        h0.k(applicationA).m().e(zVar);
    }
}
