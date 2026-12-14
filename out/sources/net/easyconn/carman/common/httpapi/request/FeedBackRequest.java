package net.easyconn.carman.common.httpapi.request;

/* JADX INFO: loaded from: classes7.dex */
public class FeedBackRequest extends BaseRequest {
    private Data data;
    private String name;
    private String time;

    public static class Data extends BaseRequest {
        private String area;
        private String content;
        private String contract;
        private String country_name;

        public String getArea() {
            return this.area;
        }

        public String getContent() {
            return this.content;
        }

        public String getContract() {
            return this.contract;
        }

        public String getCountry_name() {
            return this.country_name;
        }

        public void setArea(String str) {
            this.area = str;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setContract(String str) {
            this.contract = str;
        }

        public void setCountry_name(String str) {
            this.country_name = str;
        }

        public String toString() {
            return "Data{contract='" + this.contract + "', content='" + this.content + "', country_name='" + this.country_name + "', area='" + this.area + "'}";
        }
    }

    public Data getData() {
        return this.data;
    }

    public String getName() {
        return this.name;
    }

    public String getTime() {
        return this.time;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public String toString() {
        return "FeedBackRequest{name='" + this.name + "', data=" + this.data + ", time='" + this.time + "'}";
    }
}
