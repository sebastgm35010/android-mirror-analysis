package net.easyconn.carman.common.database.model;

/* JADX INFO: loaded from: classes7.dex */
public class NativeSetting {
    private int id;
    private String setting_name;
    private int setting_value;
    private int sync_service;
    private long time;
    private String user_id;
    private String uuid;

    public boolean getBooleanValue() {
        return this.setting_value == 1;
    }

    public int getId() {
        return this.id;
    }

    public String getSetting_name() {
        return this.setting_name;
    }

    public int getSetting_value() {
        return this.setting_value;
    }

    public int getSync_service() {
        return this.sync_service;
    }

    public long getTime() {
        return this.time;
    }

    public String getUser_id() {
        return this.user_id;
    }

    public String getUuid() {
        return this.uuid;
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

    public void setSync_service(int i7) {
        this.sync_service = i7;
    }

    public void setTime(long j7) {
        this.time = j7;
    }

    public void setUser_id(String str) {
        this.user_id = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String toString() {
        return " setting_value=" + this.setting_value + '}';
    }
}
