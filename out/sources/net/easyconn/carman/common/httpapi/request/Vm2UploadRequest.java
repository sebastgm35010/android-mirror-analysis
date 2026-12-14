package net.easyconn.carman.common.httpapi.request;

/* JADX INFO: loaded from: classes7.dex */
public class Vm2UploadRequest {
    private String action_name;
    private Data data;

    public static class Data {
        public String frequency;
        public String img_url;
        public String phone_info;
        public String problem_type;
        public String sys_version;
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
