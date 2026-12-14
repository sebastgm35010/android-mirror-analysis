package net.easyconn.carman.common.httpapi.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class DrivingRequest extends BaseRequest {

    @SerializedName("action_name")
    private String actionName;

    public String getActionName() {
        return this.actionName;
    }

    public void setActionName(String str) {
        this.actionName = str;
    }
}
