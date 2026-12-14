package net.easyconn.carman.common.httpapi.request;

/* JADX INFO: loaded from: classes7.dex */
public class AddFriendRequest extends BaseRequest {
    private String check_message;
    private long f_user_id;

    public String getCheck_message() {
        return this.check_message;
    }

    public long getF_user_id() {
        return this.f_user_id;
    }

    public void setCheck_message(String str) {
        this.check_message = str;
    }

    public void setF_user_id(long j7) {
        this.f_user_id = j7;
    }
}
