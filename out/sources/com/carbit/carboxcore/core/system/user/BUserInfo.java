package com.carbit.carboxcore.core.system.user;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BUserInfo implements Parcelable {
    public static final Parcelable.Creator<BUserInfo> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1155O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String f1156O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.m.IL1Iii f1157Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public long f1158o0o0;

    public class IL1Iii implements Parcelable.Creator<BUserInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BUserInfo createFromParcel(Parcel parcel) {
            return new BUserInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BUserInfo[] newArray(int i7) {
            return new BUserInfo[i7];
        }
    }

    public BUserInfo() {
    }

    public BUserInfo(Parcel parcel) {
        this.f1155O8oO888 = parcel.readInt();
        int i7 = parcel.readInt();
        this.f1157Ooo = i7 == -1 ? null : com.carbit.carbox.CBCore.m.IL1Iii.values()[i7];
        this.f1156O8 = parcel.readString();
        this.f1158o0o0 = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "BUserInfo{id=" + this.f1155O8oO888 + ", status=" + this.f1157Ooo + ", name='" + this.f1156O8 + "', createTime=" + this.f1158o0o0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1155O8oO888);
        com.carbit.carbox.CBCore.m.IL1Iii iL1Iii = this.f1157Ooo;
        parcel.writeInt(iL1Iii == null ? -1 : iL1Iii.ordinal());
        parcel.writeString(this.f1156O8);
        parcel.writeLong(this.f1158o0o0);
    }
}
