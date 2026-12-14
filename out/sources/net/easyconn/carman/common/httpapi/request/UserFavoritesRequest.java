package net.easyconn.carman.common.httpapi.request;

import java.util.List;
import net.easyconn.carman.common.httpapi.response.UserFavoritesEntity;

/* JADX INFO: loaded from: classes7.dex */
public class UserFavoritesRequest {
    private List<UserFavoritesEntity> data;

    public List<UserFavoritesEntity> getData() {
        return this.data;
    }

    public void setData(List<UserFavoritesEntity> list) {
        this.data = list;
    }
}
