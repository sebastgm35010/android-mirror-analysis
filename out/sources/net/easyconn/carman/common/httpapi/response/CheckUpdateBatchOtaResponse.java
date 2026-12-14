package net.easyconn.carman.common.httpapi.response;

import java.util.List;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;

/* JADX INFO: loaded from: classes7.dex */
public class CheckUpdateBatchOtaResponse extends BaseResponse {
    private CheckUpdateBatchOtaData data;

    public static class CheckUpdateBatchOtaData {
        private List<CheckUpdateOtaUpdateData> hasUpdateItems;

        public List<CheckUpdateOtaUpdateData> getHasUpdateItems() {
            return this.hasUpdateItems;
        }

        public void setHasUpdateItems(List<CheckUpdateOtaUpdateData> list) {
            this.hasUpdateItems = list;
        }
    }

    public CheckUpdateBatchOtaData getData() {
        return this.data;
    }

    public void setData(CheckUpdateBatchOtaData checkUpdateBatchOtaData) {
        this.data = checkUpdateBatchOtaData;
    }
}
