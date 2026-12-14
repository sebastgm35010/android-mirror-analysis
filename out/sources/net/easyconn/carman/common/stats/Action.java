package net.easyconn.carman.common.stats;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Action {
    public int _id;
    public JSONObject data;
    public String name;
    public String time;
    public int uploaded = 0;
    public String uploadedTime;

    public Action() {
    }

    public JSONObject getData() {
        if (this.data == null) {
            this.data = new JSONObject();
        }
        return this.data;
    }

    public int getId() {
        return this._id;
    }

    public String getName() {
        return this.name;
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

    public void setName(String str) {
        this.name = str;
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

    public Action(String str, JSONObject jSONObject, String str2) {
        this.name = str;
        this.data = jSONObject;
        this.time = str2;
    }
}
