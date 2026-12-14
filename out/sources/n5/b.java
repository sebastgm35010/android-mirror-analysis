package n5;

import java.util.List;
import net.easyconn.carman.common.httpapi.response.BaseResponse;

/* JADX INFO: loaded from: classes8.dex */
public class b extends BaseResponse {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f53616b;

    public void a(List list) {
        this.f53616b = list;
    }

    public String toString() {
        return "GetDeviceFunctionResponse{function_list=" + this.f53616b + '}';
    }
}
