package v1;

/* JADX INFO: loaded from: classes7.dex */
public enum a {
    BLUETOOTH_DISABLE(10005, "蓝牙未开启"),
    ERROR_CONNECTING(10001, "正在连接中"),
    ERROR_CONNECT_TIME_OUT(10002, "连接超时,请重新连接"),
    ERROR_DISCOVER_SERVICE_TIME_OUT(10003, "连接超时,请重新连接"),
    ERROR_REGISTER_NOTIFY(10004, "连接失败,请重新连接"),
    ERROR_GATT_NULL(10005, "连接失败,请重新连接"),
    DMA_CONNECT_FAIL(100011, "连接失败"),
    DMA_VIRTY_SIGN_FAIL(100012, "鉴权失败");

    public int code;
    public String message;

    a(int i7, String str) {
        this.code = i7;
        this.message = str;
    }
}
