package net.easyconn.carman.common.httpapi.response;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class BeforeEntity extends BaseResponse implements Parcelable {
    public static final Parcelable.Creator<BeforeEntity> CREATOR = new Parcelable.Creator<BeforeEntity>() { // from class: net.easyconn.carman.common.httpapi.response.BeforeEntity.1
        @Override // android.os.Parcelable.Creator
        public BeforeEntity createFromParcel(Parcel parcel) {
            return new BeforeEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BeforeEntity[] newArray(int i7) {
            return new BeforeEntity[i7];
        }
    };
    private String credits;
    private String experience;
    private String level;

    public BeforeEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCredits() {
        return this.credits;
    }

    public String getExperience() {
        return this.experience;
    }

    public String getLevel() {
        return this.level;
    }

    public void setCredits(String str) {
        this.credits = str;
    }

    public void setExperience(String str) {
        this.experience = str;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public String toString() {
        return "BeforeEntity{credits='" + this.credits + "', experience='" + this.experience + "', level='" + this.level + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.credits);
        parcel.writeString(this.experience);
        parcel.writeString(this.level);
    }

    protected BeforeEntity(Parcel parcel) {
        this.credits = parcel.readString();
        this.experience = parcel.readString();
        this.level = parcel.readString();
    }
}
