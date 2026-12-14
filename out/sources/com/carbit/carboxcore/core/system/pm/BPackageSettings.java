package com.carbit.carboxcore.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.e.IL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.entity.pm.InstallOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BPackageSettings implements Parcelable {
    public static final Parcelable.Creator<BPackageSettings> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public BPackage f1063O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public InstallOption f1064O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f1065Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public Map<Integer, BPackageUserState> f1066o0o0;

    public class IL1Iii implements Parcelable.Creator<BPackageSettings> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackageSettings createFromParcel(Parcel parcel) {
            return new BPackageSettings(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackageSettings[] newArray(int i7) {
            return new BPackageSettings[i7];
        }
    }

    public BPackageSettings() {
        this.f1066o0o0 = new HashMap();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m971O8oO888(int i7) {
        return m972O8(i7).f1067O8oO888;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        return "BPackageSettings{pkg=" + this.f1063O8oO888 + ", appId=" + this.f1065Ooo + ", installOption=" + this.f1064O8 + ", userState=" + this.f1066o0o0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f1063O8oO888, i7);
        parcel.writeInt(this.f1065Ooo);
        parcel.writeParcelable(this.f1064O8, i7);
        parcel.writeInt(this.f1066o0o0.size());
        for (Map.Entry<Integer, BPackageUserState> entry : this.f1066o0o0.entrySet()) {
            parcel.writeValue(entry.getKey());
            parcel.writeParcelable(entry.getValue(), i7);
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public BPackageUserState m972O8(int i7) {
        BPackageUserState bPackageUserStateM979O8oO888 = this.f1066o0o0.get(Integer.valueOf(i7));
        if (bPackageUserStateM979O8oO888 == null) {
            bPackageUserStateM979O8oO888 = BPackageUserState.m979O8oO888();
        }
        BPackageUserState bPackageUserState = new BPackageUserState(bPackageUserStateM979O8oO888);
        if (i7 == -1) {
            bPackageUserState.f1067O8oO888 = true;
        }
        return bPackageUserState;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<BPackageUserState> m975Ooo() {
        return new ArrayList(this.f1066o0o0.values());
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m976o0o0(int i7) {
        this.f1066o0o0.remove(Integer.valueOf(i7));
    }

    public BPackageSettings(Parcel parcel) {
        this.f1066o0o0 = new HashMap();
        this.f1063O8oO888 = (BPackage) parcel.readParcelable(BPackage.class.getClassLoader());
        this.f1065Ooo = parcel.readInt();
        this.f1064O8 = (InstallOption) parcel.readParcelable(InstallOption.class.getClassLoader());
        int i7 = parcel.readInt();
        this.f1066o0o0 = new HashMap(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            this.f1066o0o0.put((Integer) parcel.readValue(Integer.class.getClassLoader()), (BPackageUserState) parcel.readParcelable(BPackageUserState.class.getClassLoader()));
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<Integer> m969O8oO888() {
        return new ArrayList(this.f1066o0o0.keySet());
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m973O8() {
        synchronized (this) {
            try {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    writeToParcel(parcelObtain, 0);
                    parcelObtain.setDataPosition(0);
                    IL.m189O8().mo194O8oO888(this.f1063O8oO888.f1030O80Oo0O, "package.conf");
                    com.carbit.carbox.CBCore.e.I1I i1iMo197Ooo = IL.m189O8().mo197Ooo(this.f1063O8oO888.f1030O80Oo0O, "package.conf");
                    if (i1iMo197Ooo != null) {
                        IL.m189O8().mo192O8oO888(i1iMo197Ooo, parcelObtain.marshall());
                    }
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                    } catch (Throwable th2) {
                        parcelObtain.recycle();
                        throw th2;
                    }
                }
                parcelObtain.recycle();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final BPackageUserState m974Ooo(int i7) {
        BPackageUserState bPackageUserStateM979O8oO888 = this.f1066o0o0.get(Integer.valueOf(i7));
        if (bPackageUserStateM979O8oO888 == null) {
            bPackageUserStateM979O8oO888 = BPackageUserState.m979O8oO888();
            this.f1066o0o0.put(Integer.valueOf(i7), bPackageUserStateM979O8oO888);
        }
        LlLLL.m693O8oO888("BPackageSettings", "modifyUserState: userId=" + i7 + " ,state=" + bPackageUserStateM979O8oO888);
        return bPackageUserStateM979O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m970O8oO888(boolean z6, int i7) {
        LlLLL.m693O8oO888("BPackageSettings", "setInstalled: inst=" + z6 + " ,userId=" + i7);
        m974Ooo(i7).f1067O8oO888 = z6;
    }
}
