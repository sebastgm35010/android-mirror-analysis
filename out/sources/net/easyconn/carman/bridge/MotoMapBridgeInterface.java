package net.easyconn.carman.bridge;

/* JADX INFO: loaded from: classes7.dex */
public interface MotoMapBridgeInterface {

    public interface OnResultCallBack {
        void onFailure(int i7, String str);

        void onSuccess();
    }

    int getLicenseState();

    void setupLicense(String str, String str2, OnResultCallBack onResultCallBack);

    void unBindDevice(String str, OnResultCallBack onResultCallBack);
}
