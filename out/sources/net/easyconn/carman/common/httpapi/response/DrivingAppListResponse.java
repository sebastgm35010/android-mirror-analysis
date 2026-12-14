package net.easyconn.carman.common.httpapi.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DrivingAppListResponse implements Serializable {

    @SerializedName("twin_space")
    private List<WhiteAppListResponse.AppListBean> twinSpaceAppList;

    public List<WhiteAppListResponse.AppListBean> getAppList() {
        return this.twinSpaceAppList;
    }

    public void setAppList(List<WhiteAppListResponse.AppListBean> list) {
        this.twinSpaceAppList = list;
    }
}
