package com.carbit.carboxcore.core.system.accounts;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class BAccount implements Parcelable {
    public static final Parcelable.Creator<BAccount> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Account f938O8oO888;
    public long Oo0;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public HashMap<String, String> f939O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String f940Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public HashMap<String, Integer> f941o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public HashMap<String, String> f942oO;

    public class IL1Iii implements Parcelable.Creator<BAccount> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BAccount createFromParcel(Parcel parcel) {
            return new BAccount(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BAccount[] newArray(int i7) {
            return new BAccount[i7];
        }
    }

    public BAccount() {
        this.f939O8 = new LinkedHashMap();
        this.f941o0o0 = new LinkedHashMap();
        this.f942oO = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m840O8oO888(String str, String str2) {
        this.f939O8.put(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f938O8oO888, i7);
        parcel.writeString(this.f940Ooo);
        parcel.writeSerializable(this.f939O8);
        parcel.writeSerializable(this.f941o0o0);
        parcel.writeSerializable(this.f942oO);
        parcel.writeLong(this.Oo0);
    }

    public BAccount(Parcel parcel) {
        this.f939O8 = new LinkedHashMap();
        this.f941o0o0 = new LinkedHashMap();
        this.f942oO = new LinkedHashMap();
        this.f938O8oO888 = (Account) parcel.readParcelable(Account.class.getClassLoader());
        this.f940Ooo = parcel.readString();
        this.f939O8 = (HashMap) parcel.readSerializable();
        this.f941o0o0 = (HashMap) parcel.readSerializable();
        this.f942oO = (HashMap) parcel.readSerializable();
        this.Oo0 = parcel.readLong();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m841O8oO888(Account account) {
        if (account == null) {
            return false;
        }
        return account.equals(this.f938O8oO888);
    }
}
