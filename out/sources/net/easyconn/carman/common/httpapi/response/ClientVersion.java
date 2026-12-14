package net.easyconn.carman.common.httpapi.response;

/* JADX INFO: loaded from: classes7.dex */
public class ClientVersion {
    private String change_log;
    private String file_sum;
    private String file_url;
    private int forced;
    private String size;
    private String update_time;
    private int version_code;
    private String version_name;

    public String getChange_log() {
        return this.change_log;
    }

    public String getFile_sum() {
        return this.file_sum;
    }

    public String getFile_url() {
        return this.file_url;
    }

    public int getForced() {
        return this.forced;
    }

    public String getSize() {
        return this.size;
    }

    public String getUpdate_time() {
        return this.update_time;
    }

    public int getVersion_code() {
        return this.version_code;
    }

    public String getVersion_name() {
        return this.version_name;
    }

    public void setChange_log(String str) {
        this.change_log = str;
    }

    public void setFile_sum(String str) {
        this.file_sum = str;
    }

    public void setFile_url(String str) {
        this.file_url = str;
    }

    public void setForced(int i7) {
        this.forced = i7;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public void setUpdate_time(String str) {
        this.update_time = str;
    }

    public void setVersion_code(int i7) {
        this.version_code = i7;
    }

    public void setVersion_name(String str) {
        this.version_name = str;
    }

    public String toString() {
        return "ClientVersion{version_name='" + this.version_name + "', version_code=" + this.version_code + ", size='" + this.size + "', forced=" + this.forced + ", change_log='" + this.change_log + "', update_time='" + this.update_time + "', file_url='" + this.file_url + "', file_sum='" + this.file_sum + "'}";
    }
}
