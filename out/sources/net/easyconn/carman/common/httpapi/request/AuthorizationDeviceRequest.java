package net.easyconn.carman.common.httpapi.request;

import net.easyconn.carman.common.httpapi.model.AuthorizationDeviceEntity;

/* JADX INFO: loaded from: classes7.dex */
public class AuthorizationDeviceRequest extends BaseRequest {
    private String action_name;
    private AuthorizationDeviceEntity data;

    public String getAction_name() {
        return this.action_name;
    }

    public AuthorizationDeviceEntity getData() {
        return this.data;
    }

    public void setAction_name(String str) {
        this.action_name = str;
    }

    public void setData(AuthorizationDeviceEntity authorizationDeviceEntity) {
        this.data = authorizationDeviceEntity;
    }
}
