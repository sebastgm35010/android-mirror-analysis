package com.carbit.carboxcore.entity.pm;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class XposedConfig implements Parcelable {
    public static final Parcelable.Creator<XposedConfig> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean f1223O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Map<String, Boolean> f1224Ooo;

    public class IL1Iii implements Parcelable.Creator<XposedConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public XposedConfig createFromParcel(Parcel parcel) {
            return new XposedConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public XposedConfig[] newArray(int i7) {
            return new XposedConfig[i7];
        }
    }

    public XposedConfig() {
        this.f1224Ooo = new HashMap();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte(this.f1223O8oO888 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f1224Ooo.size());
        for (Map.Entry<String, Boolean> entry : this.f1224Ooo.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeValue(entry.getValue());
        }
    }

    public XposedConfig(Parcel parcel) {
        this.f1224Ooo = new HashMap();
        this.f1223O8oO888 = parcel.readByte() != 0;
        int i7 = parcel.readInt();
        this.f1224Ooo = new HashMap(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            this.f1224Ooo.put(parcel.readString(), (Boolean) parcel.readValue(Boolean.class.getClassLoader()));
        }
    }
}
