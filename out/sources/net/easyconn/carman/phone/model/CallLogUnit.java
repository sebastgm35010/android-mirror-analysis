package net.easyconn.carman.phone.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class CallLogUnit implements Parcelable, Serializable {
    public static final Parcelable.Creator<CallLogUnit> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f56670b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f56671f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f56672g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f56673h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private String f56674i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f56675j0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallLogUnit createFromParcel(Parcel parcel) {
            return new CallLogUnit(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CallLogUnit[] newArray(int i7) {
            return new CallLogUnit[i7];
        }
    }

    public CallLogUnit() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.f56670b;
    }

    public String g() {
        return this.f56673h0;
    }

    public String getName() {
        return this.f56671f0;
    }

    public String h() {
        return this.f56672g0;
    }

    public String i() {
        return this.f56674i0;
    }

    public void j(String str) {
        this.f56671f0 = str;
    }

    public void k(String str) {
        this.f56673h0 = str;
    }

    public void l(String str) {
        this.f56672g0 = str;
    }

    public void m(String str) {
        this.f56674i0 = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f56670b);
        parcel.writeString(this.f56671f0);
        parcel.writeString(this.f56672g0);
        parcel.writeString(this.f56673h0);
        parcel.writeString(this.f56674i0);
        parcel.writeInt(this.f56675j0);
    }

    protected CallLogUnit(Parcel parcel) {
        this.f56670b = parcel.readString();
        this.f56671f0 = parcel.readString();
        this.f56672g0 = parcel.readString();
        this.f56673h0 = parcel.readString();
        this.f56674i0 = parcel.readString();
        this.f56675j0 = parcel.readInt();
    }
}
