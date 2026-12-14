package net.easyconn.carman.common.httpapi.response;

/* JADX INFO: loaded from: classes7.dex */
public class UserSettingsItem {
    private int id;
    private String setting_name;
    private int setting_value;

    public int getId() {
        return this.id;
    }

    public String getSetting_name() {
        return this.setting_name;
    }

    public int getSetting_value() {
        return this.setting_value;
    }

    public void setId(int i7) {
        this.id = i7;
    }

    public void setSetting_name(String str) {
        this.setting_name = str;
    }

    public void setSetting_value(int i7) {
        this.setting_value = i7;
    }

    public String toString() {
        return "UserSettingsItem{id=" + this.id + ", setting_name='" + this.setting_name + "', setting_value=" + this.setting_value + '}';
    }
}
