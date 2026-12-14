package net.easyconn.carman.common.httpapi.response;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UserInfoResponse extends BaseResponse implements Parcelable {
    public static final Parcelable.Creator<UserInfoResponse> CREATOR = new Parcelable.Creator<UserInfoResponse>() { // from class: net.easyconn.carman.common.httpapi.response.UserInfoResponse.1
        @Override // android.os.Parcelable.Creator
        public UserInfoResponse createFromParcel(Parcel parcel) {
            return new UserInfoResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public UserInfoResponse[] newArray(int i7) {
            return new UserInfoResponse[i7];
        }
    };
    private String sign_in;
    private UserInfoEntity user_info;
    private UserRewardInfoEntity user_reward_info;
    private List<UserThirdPartyInfoEntity> user_third_party_info;

    public UserInfoResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getSign_in() {
        return this.sign_in;
    }

    public UserInfoEntity getUser_info() {
        return this.user_info;
    }

    public UserRewardInfoEntity getUser_reward_info() {
        return this.user_reward_info;
    }

    public List<UserThirdPartyInfoEntity> getUser_third_party_info() {
        return this.user_third_party_info;
    }

    public void setSign_in(String str) {
        this.sign_in = str;
    }

    public void setUser_info(UserInfoEntity userInfoEntity) {
        this.user_info = userInfoEntity;
    }

    public void setUser_reward_info(UserRewardInfoEntity userRewardInfoEntity) {
        this.user_reward_info = userRewardInfoEntity;
    }

    public void setUser_third_party_info(List<UserThirdPartyInfoEntity> list) {
        this.user_third_party_info = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.user_info, 0);
        parcel.writeParcelable(this.user_reward_info, 0);
        parcel.writeTypedList(this.user_third_party_info);
    }

    protected UserInfoResponse(Parcel parcel) {
        this.user_info = (UserInfoEntity) parcel.readParcelable(UserInfoEntity.class.getClassLoader());
        this.user_reward_info = (UserRewardInfoEntity) parcel.readParcelable(UserRewardInfoEntity.class.getClassLoader());
        this.user_third_party_info = parcel.createTypedArrayList(UserThirdPartyInfoEntity.CREATOR);
    }
}
