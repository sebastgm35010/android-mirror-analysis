package net.easyconn.carman.thirdapp.entity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class RecommendApp extends AppBaseEntity implements Parcelable {
    public static final Parcelable.Creator<RecommendApp> CREATOR = new Parcelable.Creator<RecommendApp>() { // from class: net.easyconn.carman.thirdapp.entity.RecommendApp.1
        @Override // android.os.Parcelable.Creator
        @NonNull
        public RecommendApp createFromParcel(@NonNull Parcel parcel) {
            return new RecommendApp(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public RecommendApp[] newArray(int i7) {
            return new RecommendApp[i7];
        }
    };
    private int _id;

    @Nullable
    private String icon_path;

    @Nullable
    private String is_recommend;
    private long length;

    @Nullable
    private String package_path;

    @Nullable
    private String package_sum;

    @Nullable
    private String version_code;

    @Nullable
    private String version_name;

    public RecommendApp() {
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        boolean z6 = obj instanceof AppBaseEntity;
        if (z6 && z6) {
            return Objects.equals(this.package_name, ((AppBaseEntity) obj).package_name);
        }
        return false;
    }

    @Nullable
    public String getIcon_path() {
        return this.icon_path;
    }

    @Nullable
    public String getIs_recommend() {
        return this.is_recommend;
    }

    public long getLength() {
        return this.length;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public String getName() {
        return this.name;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public String getPackage_name() {
        return this.package_name;
    }

    @Nullable
    public String getPackage_path() {
        return this.package_path;
    }

    @Nullable
    public String getPackage_sum() {
        return this.package_sum;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public int getProgress() {
        return this.progress;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public int getStatus() {
        return this.status;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public int getType() {
        return this.type;
    }

    @Nullable
    public String getVersion_code() {
        return this.version_code;
    }

    @Nullable
    public String getVersion_name() {
        return this.version_name;
    }

    public int get_id() {
        return this._id;
    }

    public void setIcon_path(String str) {
        this.icon_path = str;
    }

    public void setIs_recommend(String str) {
        this.is_recommend = str;
    }

    public void setLength(long j7) {
        this.length = j7;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public void setName(String str) {
        this.name = str;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public void setPackage_name(String str) {
        this.package_name = str;
    }

    public void setPackage_path(String str) {
        this.package_path = str;
    }

    public void setPackage_sum(String str) {
        this.package_sum = str;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public void setProgress(int i7) {
        this.progress = i7;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public void setStatus(int i7) {
        this.status = i7;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public void setType(int i7) {
        this.type = i7;
    }

    public void setVersion_code(String str) {
        this.version_code = str;
    }

    public void setVersion_name(String str) {
        this.version_name = str;
    }

    public void set_id(int i7) {
        this._id = i7;
    }

    @NonNull
    public String toString() {
        return "RecommendApp{name='" + this.name + "', package_name='" + this.package_name + "'}";
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this._id);
        parcel.writeString(this.version_name);
        parcel.writeString(this.version_code);
        parcel.writeString(this.is_recommend);
        parcel.writeString(this.icon_path);
        parcel.writeString(this.package_path);
        parcel.writeString(this.package_sum);
        parcel.writeLong(this.length);
    }

    protected RecommendApp(@NonNull Parcel parcel) {
        super(parcel);
        this._id = parcel.readInt();
        this.version_name = parcel.readString();
        this.version_code = parcel.readString();
        this.is_recommend = parcel.readString();
        this.icon_path = parcel.readString();
        this.package_path = parcel.readString();
        this.package_sum = parcel.readString();
        this.length = parcel.readLong();
    }
}
