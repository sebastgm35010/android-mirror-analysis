package net.easyconn.carman.common.stats;

/* JADX INFO: loaded from: classes7.dex */
public class ConfigProp {
    private int _id;
    private String lastExeTime;
    private String name;
    private String type;
    private String value;

    public ConfigProp() {
    }

    public int getId() {
        return this._id;
    }

    public String getLastExeTime() {
        return this.lastExeTime;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public void setId(int i7) {
        this._id = i7;
    }

    public void setLastExeTime(String str) {
        this.lastExeTime = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public ConfigProp(String str, String str2, String str3) {
        this.type = str;
        this.name = str2;
        this.value = str3;
    }
}
