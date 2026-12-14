package net.easyconn.carman.common.httpapi.response;

/* JADX INFO: loaded from: classes7.dex */
public class ExpiredDateResponse extends BaseResponse {
    private String expired_date;
    private int expired_days;
    private int is_valid;

    public String getExpired_date() {
        return this.expired_date;
    }

    public int getExpired_days() {
        return this.expired_days;
    }

    public int getIs_valid() {
        return this.is_valid;
    }

    public void setExpired_date(String str) {
        this.expired_date = str;
    }

    public void setExpired_days(int i7) {
        this.expired_days = i7;
    }

    public void setIs_valid(int i7) {
        this.is_valid = i7;
    }
}
