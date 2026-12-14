package net.easyconn.carman.common.httpapi.request;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateReportRequest extends BaseRequest {
    private UpdateReportData data;

    public static class UpdateReportData {
        private String ecId;
        private int isSuccess;
        private int preVersionCode;
        private int proVersionCode;
        private String softwareId;

        public String getEcId() {
            return this.ecId;
        }

        public int getIsSuccess() {
            return this.isSuccess;
        }

        public int getPreVersionCode() {
            return this.preVersionCode;
        }

        public int getProVersionCode() {
            return this.proVersionCode;
        }

        public String getSoftwareId() {
            return this.softwareId;
        }

        public void setEcId(String str) {
            this.ecId = str;
        }

        public void setIsSuccess(int i7) {
            this.isSuccess = i7;
        }

        public void setPreVersionCode(int i7) {
            this.preVersionCode = i7;
        }

        public void setProVersionCode(int i7) {
            this.proVersionCode = i7;
        }

        public void setSoftwareId(String str) {
            this.softwareId = str;
        }
    }

    public UpdateReportData getData() {
        return this.data;
    }

    public void setData(UpdateReportData updateReportData) {
        this.data = updateReportData;
    }
}
