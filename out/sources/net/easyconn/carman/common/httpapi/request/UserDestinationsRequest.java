package net.easyconn.carman.common.httpapi.request;

import java.util.List;
import net.easyconn.carman.common.httpapi.model.UserDestinationsEntity;

/* JADX INFO: loaded from: classes7.dex */
public class UserDestinationsRequest {
    private String actions;
    private List<UserDestinationsEntity> data;

    public String getActions() {
        return this.actions;
    }

    public List<UserDestinationsEntity> getData() {
        return this.data;
    }

    public void setActions(String str) {
        this.actions = str;
    }

    public void setData(List<UserDestinationsEntity> list) {
        this.data = list;
    }
}
