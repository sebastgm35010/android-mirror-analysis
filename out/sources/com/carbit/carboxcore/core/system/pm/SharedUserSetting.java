package com.carbit.carboxcore.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AtomicFile;
import com.carbit.carbox.CBCore.x.iILLL1;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SharedUserSetting implements Parcelable {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String f1142O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int f1143O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f1144Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final Map<String, SharedUserSetting> f1141o0o0 = new HashMap();
    public static final Parcelable.Creator<SharedUserSetting> CREATOR = new IL1Iii();

    public class IL1Iii implements Parcelable.Creator<SharedUserSetting> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SharedUserSetting createFromParcel(Parcel parcel) {
            return new SharedUserSetting(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SharedUserSetting[] newArray(int i7) {
            return new SharedUserSetting[i7];
        }
    }

    public SharedUserSetting(Parcel parcel) {
        this.f1142O8oO888 = parcel.readString();
        this.f1144Ooo = parcel.readInt();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m1158O8oO888() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            byte[] bArrM722o0o0 = iILLL1.m722o0o0(com.carbit.carbox.CBCore.e.ILil.m185oO());
            parcelObtain.unmarshall(bArrM722o0o0, 0, bArrM722o0o0.length);
            parcelObtain.setDataPosition(0);
            HashMap hashMap = parcelObtain.readHashMap(SharedUserSetting.class.getClassLoader());
            Map<String, SharedUserSetting> map = f1141o0o0;
            synchronized (map) {
                map.clear();
                map.putAll(hashMap);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
        parcelObtain.recycle();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m1159Ooo() {
        Parcel parcelObtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(com.carbit.carbox.CBCore.e.ILil.m185oO());
        FileOutputStream fileOutputStreamStartWrite = null;
        try {
            try {
                parcelObtain.writeMap(f1141o0o0);
                fileOutputStreamStartWrite = atomicFile.startWrite();
                iILLL1.m712O8oO888(parcelObtain, fileOutputStreamStartWrite);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e7) {
                e7.printStackTrace();
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SharedUserSetting{" + Integer.toHexString(System.identityHashCode(this)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f1142O8oO888 + "/" + this.f1144Ooo + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f1142O8oO888);
        parcel.writeInt(this.f1144Ooo);
        parcel.writeInt(this.f1143O8);
    }

    public SharedUserSetting(String str) {
        this.f1142O8oO888 = str;
    }
}
