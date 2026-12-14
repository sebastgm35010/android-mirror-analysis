package net.easyconn.carman.thirdapp.entity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public class AppBaseEntity implements Parcelable {
    public static final int APP_START_PAGE = 100000;
    public static final Parcelable.Creator<AppBaseEntity> CREATOR = new Parcelable.Creator<AppBaseEntity>() { // from class: net.easyconn.carman.thirdapp.entity.AppBaseEntity.1
        @Override // android.os.Parcelable.Creator
        public AppBaseEntity createFromParcel(Parcel parcel) {
            return new AppBaseEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public AppBaseEntity[] newArray(int i7) {
            return new AppBaseEntity[i7];
        }
    };
    private static AtomicInteger mPageCode = new AtomicInteger(100000);
    private static Map<String, Integer> mPageCodeMap = new HashMap();
    int ecpAppPage;

    @Nullable
    String name;

    @Nullable
    String package_name;
    int progress;
    int status;
    int type;
    int versionCode;
    String versionName;

    public AppBaseEntity() {
    }

    static synchronized int generateAppPage(@NonNull String str) {
        if (mPageCodeMap.containsKey(str)) {
            return mPageCodeMap.get(str).intValue();
        }
        int iIncrementAndGet = mPageCode.incrementAndGet();
        mPageCodeMap.put(str, Integer.valueOf(iIncrementAndGet));
        return iIncrementAndGet;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getEcpAppPage() {
        return this.ecpAppPage;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @Nullable
    public String getPackage_name() {
        return this.package_name;
    }

    public int getProgress() {
        return this.progress;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setName(@Nullable String str) {
        this.name = str;
    }

    public void setPackage_name(@Nullable String str) {
        this.package_name = str;
        if (str == null || str.length() <= 0) {
            return;
        }
        this.ecpAppPage = generateAppPage(str);
    }

    public void setProgress(int i7) {
        this.progress = i7;
    }

    public void setStatus(int i7) {
        this.status = i7;
    }

    public void setType(int i7) {
        this.type = i7;
    }

    public void setVersionCode(int i7) {
        this.versionCode = i7;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        parcel.writeString(this.name);
        parcel.writeString(this.package_name);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.versionName);
        parcel.writeInt(this.progress);
        parcel.writeInt(this.status);
        parcel.writeInt(this.type);
        parcel.writeInt(this.ecpAppPage);
    }

    protected AppBaseEntity(Parcel parcel) {
        this.name = parcel.readString();
        this.package_name = parcel.readString();
        this.versionCode = parcel.readInt();
        this.versionName = parcel.readString();
        this.progress = parcel.readInt();
        this.status = parcel.readInt();
        this.type = parcel.readInt();
        this.ecpAppPage = parcel.readInt();
    }
}
