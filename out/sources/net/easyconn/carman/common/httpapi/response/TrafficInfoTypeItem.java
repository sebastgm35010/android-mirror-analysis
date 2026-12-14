package net.easyconn.carman.common.httpapi.response;

/* JADX INFO: loaded from: classes7.dex */
public class TrafficInfoTypeItem {
    private String icon_url;
    private int id;
    private String type_name;

    public String getIcon_url() {
        return this.icon_url;
    }

    public int getId() {
        return this.id;
    }

    public String getType_name() {
        return this.type_name;
    }

    public void setIcon_url(String str) {
        this.icon_url = str;
    }

    public void setId(int i7) {
        this.id = i7;
    }

    public void setType_name(String str) {
        this.type_name = str;
    }

    public String toString() {
        return "TrafficInfoTypeItem{id=" + this.id + ", icon_url='" + this.icon_url + "', type_name='" + this.type_name + "'}";
    }
}
