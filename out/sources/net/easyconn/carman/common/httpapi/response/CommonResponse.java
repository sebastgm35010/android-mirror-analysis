package net.easyconn.carman.common.httpapi.response;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class CommonResponse extends BaseResponse implements Parcelable {
    public static final Parcelable.Creator<CommonResponse> CREATOR = new Parcelable.Creator<CommonResponse>() { // from class: net.easyconn.carman.common.httpapi.response.CommonResponse.1
        @Override // android.os.Parcelable.Creator
        public CommonResponse createFromParcel(Parcel parcel) {
            return new CommonResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CommonResponse[] newArray(int i7) {
            return new CommonResponse[i7];
        }
    };
    private int code;
    private String message;

    public CommonResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCode(int i7) {
        this.code = i7;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String toString() {
        return "CommonResponse{code=" + this.code + ", message='" + this.message + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.code);
        parcel.writeString(this.message);
    }

    protected CommonResponse(Parcel parcel) {
        this.code = parcel.readInt();
        this.message = parcel.readString();
    }
}
