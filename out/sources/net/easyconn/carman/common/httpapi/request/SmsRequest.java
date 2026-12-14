package net.easyconn.carman.common.httpapi.request;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class SmsRequest implements Parcelable {
    public static final Parcelable.Creator<SmsRequest> CREATOR = new Parcelable.Creator<SmsRequest>() { // from class: net.easyconn.carman.common.httpapi.request.SmsRequest.1
        @Override // android.os.Parcelable.Creator
        public SmsRequest createFromParcel(Parcel parcel) {
            return new SmsRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SmsRequest[] newArray(int i7) {
            return new SmsRequest[i7];
        }
    };
    private String phone_num;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPhone_num() {
        return this.phone_num;
    }

    public void setPhone_num(String str) {
        this.phone_num = str;
    }

    public String toString() {
        return "SmsRequest{phone_num='" + this.phone_num + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.phone_num);
    }

    public SmsRequest() {
    }

    public SmsRequest(String str) {
        this.phone_num = str;
    }

    private SmsRequest(Parcel parcel) {
        this.phone_num = parcel.readString();
    }
}
