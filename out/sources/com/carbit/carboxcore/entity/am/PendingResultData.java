package com.carbit.carboxcore.entity.am;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.e0.I1I;
import com.carbit.carbox.CBCore.y.IL;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class PendingResultData implements Parcelable {
    public static final Parcelable.Creator<PendingResultData> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int f1175O8oO888;

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public final boolean f1176OO8;
    public int Oo0;

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public final String f1177oo0OOO8;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public final boolean f117800oOOo;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public int f1179O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final boolean f1180O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final boolean f1181Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final IBinder f1182o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final int f1183oO;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final String f1184o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public final Bundle f1185;

    public class IL1Iii implements Parcelable.Creator<PendingResultData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PendingResultData createFromParcel(Parcel parcel) {
            return new PendingResultData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PendingResultData[] newArray(int i7) {
            return new PendingResultData[i7];
        }
    }

    public PendingResultData(BroadcastReceiver.PendingResult pendingResult) {
        ILil.lLi1LL<Boolean> lli1ll;
        this.f1177oo0OOO8 = UUID.randomUUID().toString();
        if (IL.m762oO()) {
            this.f1175O8oO888 = I1I.ILil.f266oo0OOO8.m125O8oO888(pendingResult).intValue();
            this.f1181Ooo = I1I.ILil.f268O.m125O8oO888(pendingResult).booleanValue();
            this.f1180O8 = I1I.ILil.Oo0.m125O8oO888(pendingResult).booleanValue();
            this.f1182o0o0 = I1I.ILil.f265OO8.m125O8oO888(pendingResult);
            this.f1183oO = I1I.ILil.f26700oOOo.m125O8oO888(pendingResult).intValue();
            this.Oo0 = I1I.ILil.f272oO.m125O8oO888(pendingResult).intValue();
            this.f1184o0O0O = I1I.ILil.f273o0O0O.m125O8oO888(pendingResult);
            this.f1185 = I1I.ILil.f274.m125O8oO888(pendingResult);
            this.f117800oOOo = I1I.ILil.f269O8.m125O8oO888(pendingResult).booleanValue();
            lli1ll = I1I.ILil.f271o0o0;
        } else {
            this.f1175O8oO888 = I1I.IL1Iii.f255OO8.m125O8oO888(pendingResult).intValue();
            this.f1181Ooo = I1I.IL1Iii.Oo0.m125O8oO888(pendingResult).booleanValue();
            this.f1180O8 = I1I.IL1Iii.f261oO.m125O8oO888(pendingResult).booleanValue();
            this.f1182o0o0 = I1I.IL1Iii.f25600oOOo.m125O8oO888(pendingResult);
            this.f1183oO = I1I.IL1Iii.f263.m125O8oO888(pendingResult).intValue();
            this.f1184o0O0O = I1I.IL1Iii.f257O.m125O8oO888(pendingResult);
            this.f1185 = I1I.IL1Iii.f262o0O0O.m125O8oO888(pendingResult);
            this.f117800oOOo = I1I.IL1Iii.f258O8.m125O8oO888(pendingResult).booleanValue();
            lli1ll = I1I.IL1Iii.f260o0o0;
        }
        this.f1176OO8 = lli1ll.m125O8oO888(pendingResult).booleanValue();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public BroadcastReceiver.PendingResult m1214O8oO888() {
        return IL.m762oO() ? I1I.ILil.f270Ooo.m115O8oO888(Integer.valueOf(this.f1179O), this.f1184o0O0O, this.f1185, Integer.valueOf(this.f1175O8oO888), Boolean.valueOf(this.f1181Ooo), Boolean.valueOf(this.f1180O8), this.f1182o0o0, Integer.valueOf(this.f1183oO), Integer.valueOf(this.Oo0)) : I1I.IL1Iii.f259Ooo.m115O8oO888(Integer.valueOf(this.f1179O), this.f1184o0O0O, this.f1185, Integer.valueOf(this.f1175O8oO888), Boolean.valueOf(this.f1181Ooo), Boolean.valueOf(this.f1180O8), this.f1182o0o0, Integer.valueOf(this.f1183oO));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        return "PendingResultData{mType=" + this.f1175O8oO888 + ", mOrderedHint=" + this.f1181Ooo + ", mInitialStickyHint=" + this.f1180O8 + ", mToken=" + this.f1182o0o0 + ", mSendingUser=" + this.f1183oO + ", mFlags=" + this.Oo0 + ", mResultCode=" + this.f1179O + ", mResultData='" + this.f1184o0O0O + "', mResultExtras=" + this.f1185 + ", mAbortBroadcast=" + this.f117800oOOo + ", mFinished=" + this.f1176OO8 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1175O8oO888);
        parcel.writeByte(this.f1181Ooo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1180O8 ? (byte) 1 : (byte) 0);
        parcel.writeStrongBinder(this.f1182o0o0);
        parcel.writeInt(this.f1183oO);
        parcel.writeInt(this.Oo0);
        parcel.writeInt(this.f1179O);
        parcel.writeString(this.f1184o0O0O);
        parcel.writeBundle(this.f1185);
        parcel.writeByte(this.f117800oOOo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1176OO8 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f1177oo0OOO8);
    }

    public PendingResultData(Parcel parcel) {
        this.f1175O8oO888 = parcel.readInt();
        this.f1181Ooo = parcel.readByte() != 0;
        this.f1180O8 = parcel.readByte() != 0;
        this.f1182o0o0 = parcel.readStrongBinder();
        this.f1183oO = parcel.readInt();
        this.Oo0 = parcel.readInt();
        this.f1179O = parcel.readInt();
        this.f1184o0O0O = parcel.readString();
        this.f1185 = parcel.readBundle();
        this.f117800oOOo = parcel.readByte() != 0;
        this.f1176OO8 = parcel.readByte() != 0;
        this.f1177oo0OOO8 = parcel.readString();
    }
}
