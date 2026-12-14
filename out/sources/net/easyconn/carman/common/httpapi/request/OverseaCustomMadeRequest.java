package net.easyconn.carman.common.httpapi.request;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class OverseaCustomMadeRequest extends BaseRequest {
    public static final String CATEGORY_HZ = "hz";
    public static final String CATEGORY_QZ = "qz";

    @SerializedName("category")
    private String category;

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String str) {
        this.category = str;
    }
}
