package net.easyconn.carman.common.httpapi.response;

import java.util.List;
import net.easyconn.carman.common.httpapi.model.UserDestinationsEntity;

/* JADX INFO: loaded from: classes7.dex */
public class UserDestinationsResponse {
    private List<UserDestinationsEntity> user_destinations;

    public List<UserDestinationsEntity> getUser_destinations() {
        return this.user_destinations;
    }

    public void setUser_destinations(List<UserDestinationsEntity> list) {
        this.user_destinations = list;
    }
}
