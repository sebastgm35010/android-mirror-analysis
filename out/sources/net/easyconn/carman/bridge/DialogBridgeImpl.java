package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.FloatViewUtil;

/* JADX INFO: loaded from: classes7.dex */
public class DialogBridgeImpl implements DialogBridgeInterface {
    @Override // net.easyconn.carman.bridge.DialogBridgeInterface
    public void showFloatToast(String str) {
        FloatViewUtil.get().addFloatToast(str);
    }

    @Override // net.easyconn.carman.bridge.DialogBridgeInterface
    public boolean showPermissionDialog(String str, String str2, i2.h hVar) {
        return false;
    }
}
