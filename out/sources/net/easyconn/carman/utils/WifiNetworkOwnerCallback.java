package net.easyconn.carman.utils;

/* JADX INFO: loaded from: classes8.dex */
public interface WifiNetworkOwnerCallback {
    void apConnectResult(boolean z6, String str);

    void dismissConnectingDialog();

    void dismissMirroringDialog();

    void onMirroringTimeout();

    void showConnectingDialog();

    void showMirroringDialog();
}
