package net.easyconn.carman.phone.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class PinyinBaseUnit implements Cloneable, Parcelable, Serializable {
    public static final Parcelable.Creator<PinyinBaseUnit> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f56715b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f56716f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f56717g0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PinyinBaseUnit createFromParcel(Parcel parcel) {
            return new PinyinBaseUnit(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PinyinBaseUnit[] newArray(int i7) {
            return new PinyinBaseUnit[i7];
        }
    }

    public PinyinBaseUnit() {
    }

    protected Object clone() {
        return super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.f56717g0;
    }

    public String g() {
        return this.f56715b;
    }

    public String h() {
        return this.f56716f0;
    }

    public void i(String str) {
        this.f56717g0 = str;
    }

    public void j(String str) {
        this.f56715b = str;
    }

    public void k(String str) {
        this.f56716f0 = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f56715b);
        parcel.writeString(this.f56716f0);
        parcel.writeString(this.f56717g0);
    }

    protected PinyinBaseUnit(Parcel parcel) {
        this.f56715b = parcel.readString();
        this.f56716f0 = parcel.readString();
        this.f56717g0 = parcel.readString();
    }
}
