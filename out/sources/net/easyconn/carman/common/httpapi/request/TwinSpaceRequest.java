package net.easyconn.carman.common.httpapi.request;

/* JADX INFO: loaded from: classes7.dex */
public class TwinSpaceRequest {
    private String action_name;
    private Data data;

    public static class Data {
        public String device_id;
        public String model_id;
    }

    public String getAction_name() {
        return this.action_name;
    }

    public Data getData() {
        return this.data;
    }

    public void setAction_name(String str) {
        this.action_name = str;
    }

    public void setData(Data data) {
        this.data = data;
    }
}
