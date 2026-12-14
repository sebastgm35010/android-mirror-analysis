package net.easyconn.carman.common.stats;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Error {
    private int _id;
    private JSONObject data;
    private String time;
    private int uploaded = 0;
    private String uploadedTime;

    public Error() {
    }

    public JSONObject getData() {
        return this.data;
    }

    public int getId() {
        return this._id;
    }

    public String getTime() {
        return this.time;
    }

    public int getUploaded() {
        return this.uploaded;
    }

    public String getUploadedTime() {
        return this.uploadedTime;
    }

    public void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public void setId(int i7) {
        this._id = i7;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public void setUploaded(int i7) {
        this.uploaded = i7;
    }

    public void setUploadedTime(String str) {
        this.uploadedTime = str;
    }

    public Error(JSONObject jSONObject, String str) {
        this.data = jSONObject;
        this.time = str;
    }
}
