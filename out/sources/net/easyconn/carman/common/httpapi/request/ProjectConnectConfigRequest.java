package net.easyconn.carman.common.httpapi.request;

/* JADX INFO: loaded from: classes7.dex */
public class ProjectConnectConfigRequest extends BaseRequest {
    private String channel_code;
    private int flavor;
    private String project_name;

    public ProjectConnectConfigRequest(String str, String str2, int i7) {
        this.project_name = str;
        this.channel_code = str2;
        this.flavor = i7;
    }

    public ProjectConnectConfigRequest() {
    }
}
