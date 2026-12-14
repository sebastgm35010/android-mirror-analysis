package net.easyconn.carman.common.httpapi.response;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class UserRemindEntity implements Parcelable {
    public static final Parcelable.Creator<UserRemindEntity> CREATOR = new Parcelable.Creator<UserRemindEntity>() { // from class: net.easyconn.carman.common.httpapi.response.UserRemindEntity.1
        @Override // android.os.Parcelable.Creator
        public UserRemindEntity createFromParcel(Parcel parcel) {
            return new UserRemindEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public UserRemindEntity[] newArray(int i7) {
            return new UserRemindEntity[i7];
        }
    };
    private String id;
    private String is_active;
    private String remind_day;
    private String remind_time;
    private String route_direct;
    private String user_id;

    public UserRemindEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.id;
    }

    public String getIs_active() {
        return this.is_active;
    }

    public String getRemind_day() {
        return this.remind_day;
    }

    public String getRemind_time() {
        return this.remind_time;
    }

    public String getRoute_direct() {
        return this.route_direct;
    }

    public String getUser_id() {
        return this.user_id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIs_active(String str) {
        this.is_active = str;
    }

    public void setRemind_day(String str) {
        this.remind_day = str;
    }

    public void setRemind_time(String str) {
        this.remind_time = str;
    }

    public void setRoute_direct(String str) {
        this.route_direct = str;
    }

    public void setUser_id(String str) {
        this.user_id = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.id);
        parcel.writeString(this.user_id);
        parcel.writeString(this.remind_time);
        parcel.writeString(this.remind_day);
        parcel.writeString(this.route_direct);
        parcel.writeString(this.is_active);
    }

    protected UserRemindEntity(Parcel parcel) {
        this.id = parcel.readString();
        this.user_id = parcel.readString();
        this.remind_time = parcel.readString();
        this.remind_day = parcel.readString();
        this.route_direct = parcel.readString();
        this.is_active = parcel.readString();
    }
}
