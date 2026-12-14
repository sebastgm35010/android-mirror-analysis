package n5;

import java.util.List;
import net.easyconn.carman.common.httpapi.response.BaseResponse;

/* JADX INFO: loaded from: classes8.dex */
public class c extends BaseResponse {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f53617b;

    public void setOredeListModel(List list) {
        this.f53617b = list;
    }

    public String toString() {
        return "OrderListResponse{oredeListModel=" + this.f53617b + '}';
    }
}
