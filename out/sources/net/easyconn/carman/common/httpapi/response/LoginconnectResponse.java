package net.easyconn.carman.common.httpapi.response;

/* JADX INFO: loaded from: classes7.dex */
public class LoginconnectResponse extends BaseResponse {
    private String device_id;
    private String token;

    public String getDevice_id() {
        return this.device_id;
    }

    public String getToken() {
        return this.token;
    }

    public void setDevice_id(String str) {
        this.device_id = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        return "LoginconnectResponse{device_id='" + this.device_id + "', token='" + this.token + "'}";
    }
}
