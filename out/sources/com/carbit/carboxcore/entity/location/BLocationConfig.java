package com.carbit.carboxcore.entity.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BLocationConfig implements Parcelable {
    public static final Parcelable.Creator<BLocationConfig> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1205O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public List<BCell> f1206O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public BCell f1207Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public List<BCell> f1208o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public BLocation f1209oO;

    public class IL1Iii implements Parcelable.Creator<BLocationConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BLocationConfig createFromParcel(Parcel parcel) {
            return new BLocationConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BLocationConfig[] newArray(int i7) {
            return new BLocationConfig[i7];
        }
    }

    public BLocationConfig() {
    }

    public BLocationConfig(Parcel parcel) {
        m1230O8oO888(parcel);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1230O8oO888(Parcel parcel) {
        this.f1205O8oO888 = parcel.readInt();
        this.f1207Ooo = (BCell) parcel.readParcelable(BCell.class.getClassLoader());
        Parcelable.Creator<BCell> creator = BCell.CREATOR;
        this.f1206O8 = parcel.createTypedArrayList(creator);
        this.f1208o0o0 = parcel.createTypedArrayList(creator);
        this.f1209oO = (BLocation) parcel.readParcelable(BLocation.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1205O8oO888);
        parcel.writeParcelable(this.f1207Ooo, i7);
        parcel.writeTypedList(this.f1206O8);
        parcel.writeTypedList(this.f1208o0o0);
        parcel.writeParcelable(this.f1209oO, i7);
    }
}
