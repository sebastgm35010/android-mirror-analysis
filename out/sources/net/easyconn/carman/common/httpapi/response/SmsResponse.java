package net.easyconn.carman.common.httpapi.response;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class SmsResponse implements Parcelable {
    public static final Parcelable.Creator<SmsResponse> CREATOR = new Parcelable.Creator<SmsResponse>() { // from class: net.easyconn.carman.common.httpapi.response.SmsResponse.1
        @Override // android.os.Parcelable.Creator
        public SmsResponse createFromParcel(Parcel parcel) {
            return new SmsResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SmsResponse[] newArray(int i7) {
            return new SmsResponse[i7];
        }
    };
    private String regular_expression;

    public SmsResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRegular_expression() {
        return this.regular_expression;
    }

    public void setRegular_expression(String str) {
        this.regular_expression = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.regular_expression);
    }

    protected SmsResponse(Parcel parcel) {
        this.regular_expression = parcel.readString();
    }
}
