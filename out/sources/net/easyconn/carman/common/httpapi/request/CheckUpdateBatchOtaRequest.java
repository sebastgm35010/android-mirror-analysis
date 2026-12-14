package net.easyconn.carman.common.httpapi.request;

import java.util.List;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaRequestData;

/* JADX INFO: loaded from: classes7.dex */
public class CheckUpdateBatchOtaRequest extends BaseRequest {
    private List<CheckUpdateOtaRequestData> data;

    public CheckUpdateBatchOtaRequest(List<CheckUpdateOtaRequestData> list) {
        this.data = list;
    }

    public List<CheckUpdateOtaRequestData> getData() {
        return this.data;
    }

    public void setData(List<CheckUpdateOtaRequestData> list) {
        this.data = list;
    }
}
