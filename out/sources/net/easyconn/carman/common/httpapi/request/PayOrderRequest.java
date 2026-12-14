package net.easyconn.carman.common.httpapi.request;

import net.easyconn.carman.common.httpapi.model.GoogleOrder;

/* JADX INFO: loaded from: classes7.dex */
public class PayOrderRequest extends BaseRequest {
    private String action_name;
    private GoogleOrder data;

    public String getAction_name() {
        return this.action_name;
    }

    public GoogleOrder getData() {
        return this.data;
    }

    public void setAction_name(String str) {
        this.action_name = str;
    }

    public void setData(GoogleOrder googleOrder) {
        this.data = googleOrder;
    }
}
