package net.easyconn.carman.common.httpapi.request;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import net.easyconn.carman.common.httpapi.model.UserDestinationsEntity;
import net.easyconn.carman.common.httpapi.response.UserAppsEntity;
import net.easyconn.carman.common.httpapi.response.UserFavoritesEntity;
import net.easyconn.carman.common.httpapi.response.UserRemindEntity;

/* JADX INFO: loaded from: classes7.dex */
public class LoginRequest implements Parcelable {
    public static final Parcelable.Creator<LoginRequest> CREATOR = new Parcelable.Creator<LoginRequest>() { // from class: net.easyconn.carman.common.httpapi.request.LoginRequest.1
        @Override // android.os.Parcelable.Creator
        public LoginRequest createFromParcel(Parcel parcel) {
            return new LoginRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LoginRequest[] newArray(int i7) {
            return new LoginRequest[i7];
        }
    };
    private String login_type;
    private String phone_num;
    private String sign_in;
    private String sms_password;
    private String third_avatar;
    private String third_gender;
    private String third_id;
    private String third_nick_name;
    private String union_id;
    private List<UserAppsEntity> user_apps;
    private List<UserDestinationsEntity> user_destinations;
    private List<UserFavoritesEntity> user_favorites;
    private List<UserRemindEntity> user_remind;

    public LoginRequest() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getLogin_type() {
        return this.login_type;
    }

    public String getPhone_num() {
        return this.phone_num;
    }

    public String getSign_in() {
        return this.sign_in;
    }

    public String getSms_password() {
        return this.sms_password;
    }

    public String getThird_avatar() {
        return this.third_avatar;
    }

    public String getThird_gender() {
        return this.third_gender;
    }

    public String getThird_id() {
        return this.third_id;
    }

    public String getThird_nick_name() {
        return this.third_nick_name;
    }

    public String getUnion_id() {
        return this.union_id;
    }

    public List<UserAppsEntity> getUser_apps() {
        return this.user_apps;
    }

    public List<UserDestinationsEntity> getUser_destinations() {
        return this.user_destinations;
    }

    public List<UserFavoritesEntity> getUser_favorites() {
        return this.user_favorites;
    }

    public List<UserRemindEntity> getUser_remind() {
        return this.user_remind;
    }

    public void setLogin_type(String str) {
        this.login_type = str;
    }

    public void setPhone_num(String str) {
        this.phone_num = str;
    }

    public void setSign_in(String str) {
        this.sign_in = str;
    }

    public void setSms_password(String str) {
        this.sms_password = str;
    }

    public void setThird_avatar(String str) {
        this.third_avatar = str;
    }

    public void setThird_gender(String str) {
        this.third_gender = str;
    }

    public void setThird_id(String str) {
        this.third_id = str;
    }

    public void setThird_nick_name(String str) {
        this.third_nick_name = str;
    }

    public void setUnion_id(String str) {
        this.union_id = str;
    }

    public void setUser_apps(List<UserAppsEntity> list) {
        this.user_apps = list;
    }

    public void setUser_destinations(List<UserDestinationsEntity> list) {
        this.user_destinations = list;
    }

    public void setUser_favorites(List<UserFavoritesEntity> list) {
        this.user_favorites = list;
    }

    public void setUser_remind(List<UserRemindEntity> list) {
        this.user_remind = list;
    }

    public String toString() {
        return "LoginRequest{login_type='" + this.login_type + "', third_id='" + this.third_id + "', third_nick_name='" + this.third_nick_name + "', third_gender='" + this.third_gender + "', third_avatar='" + this.third_avatar + "', sign_in='" + this.sign_in + "', user_destinations=" + this.user_destinations + ", user_apps=" + this.user_apps + ", user_remind=" + this.user_remind + ", user_favorites=" + this.user_favorites + ", phone_num='" + this.phone_num + "', sms_password='" + this.sms_password + "', union_id='" + this.union_id + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.login_type);
        parcel.writeString(this.third_id);
        parcel.writeString(this.union_id);
        parcel.writeString(this.third_nick_name);
        parcel.writeString(this.third_gender);
        parcel.writeString(this.third_avatar);
        parcel.writeString(this.sign_in);
        parcel.writeTypedList(this.user_destinations);
        parcel.writeTypedList(this.user_apps);
        parcel.writeTypedList(this.user_remind);
        parcel.writeTypedList(this.user_favorites);
        parcel.writeString(this.phone_num);
        parcel.writeString(this.sms_password);
    }

    protected LoginRequest(Parcel parcel) {
        this.login_type = parcel.readString();
        this.third_id = parcel.readString();
        this.union_id = parcel.readString();
        this.third_nick_name = parcel.readString();
        this.third_gender = parcel.readString();
        this.third_avatar = parcel.readString();
        this.sign_in = parcel.readString();
        this.user_destinations = parcel.createTypedArrayList(UserDestinationsEntity.CREATOR);
        this.user_apps = parcel.createTypedArrayList(UserAppsEntity.CREATOR);
        this.user_remind = parcel.createTypedArrayList(UserRemindEntity.CREATOR);
        this.user_favorites = parcel.createTypedArrayList(UserFavoritesEntity.CREATOR);
        this.phone_num = parcel.readString();
        this.sms_password = parcel.readString();
    }
}
