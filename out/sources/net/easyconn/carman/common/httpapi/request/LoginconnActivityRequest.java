package net.easyconn.carman.common.httpapi.request;

import net.easyconn.carman.common.httpapi.model.LoginconnActivityModel;

/* JADX INFO: loaded from: classes7.dex */
public class LoginconnActivityRequest extends BaseRequest {
    private String action_name;
    private LoginconnActivityModel data;

    public String getAction_name() {
        return this.action_name;
    }

    public LoginconnActivityModel getData() {
        return this.data;
    }

    public void setAction_name(String str) {
        this.action_name = str;
    }

    public void setData(LoginconnActivityModel loginconnActivityModel) {
        this.data = loginconnActivityModel;
    }
}
