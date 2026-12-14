package net.easyconn.carman.thirdapp.entity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class AppInfo extends AppBaseEntity implements Parcelable, Cloneable {
    public static final Parcelable.Creator<AppInfo> CREATOR = new Parcelable.Creator<AppInfo>() { // from class: net.easyconn.carman.thirdapp.entity.AppInfo.1
        @Override // android.os.Parcelable.Creator
        public AppInfo createFromParcel(Parcel parcel) {
            return new AppInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public AppInfo[] newArray(int i7) {
            return new AppInfo[i7];
        }
    };

    @NonNull
    static String TAG = "AppInfo";

    @Nullable
    private String action;
    private boolean isVisible;
    private int is_landscape_srceen;
    private int position;

    @Nullable
    private Uri uri;

    @Nullable
    private String userId;

    protected AppInfo(Parcel parcel) {
        super(parcel);
        this.position = -1;
        this.isVisible = true;
        this.position = parcel.readInt();
        this.is_landscape_srceen = parcel.readInt();
        this.userId = parcel.readString();
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.action = parcel.readString();
        this.isVisible = parcel.readByte() != 0;
    }

    private static String getOrientation(int i7) {
        if (i7 == 1) {
            return "PORT";
        }
        return i7 == 2 ? "LAND" : "UNKNOW";
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBaseEntity)) {
            return false;
        }
        AppBaseEntity appBaseEntity = (AppBaseEntity) obj;
        String str = this.package_name;
        if (str == null) {
            return appBaseEntity.package_name == null;
        }
        return str.equals(appBaseEntity.package_name);
    }

    @Nullable
    public String getAction() {
        return this.action;
    }

    public int getIs_landscape_srceen() {
        return this.is_landscape_srceen;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public String getName() {
        return this.name;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public String getPackage_name() {
        return this.package_name;
    }

    public int getPosition() {
        return this.position;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public int getProgress() {
        if (getType() != 1) {
            return this.progress;
        }
        this.progress = 100;
        return 100;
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
    public Uri getUri() {
        return this.uri;
    }

    @Nullable
    public String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.package_name;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void setAction(@Nullable String str) {
        this.action = str;
    }

    public void setIs_landscape_srceen(int i7) {
        this.is_landscape_srceen = i7;
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity
    public void setName(String str) {
        this.name = str;
    }

    public void setPosition(int i7) {
        this.position = i7;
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

    public void setUri(@Nullable Uri uri) {
        this.uri = uri;
    }

    public void setUserId(@Nullable String str) {
        this.userId = str;
    }

    public void setVisible(boolean z6) {
        this.isVisible = z6;
    }

    @NonNull
    public String toString() {
        return "AppInfo{ name='" + this.name + "', package='" + this.package_name + "', orientation='" + getOrientation(this.is_landscape_srceen) + "', position=" + this.position + ", ecpAppPage=" + this.ecpAppPage + '}';
    }

    @Override // net.easyconn.carman.thirdapp.entity.AppBaseEntity, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.position);
        parcel.writeInt(this.is_landscape_srceen);
        parcel.writeString(this.userId);
        parcel.writeParcelable(this.uri, i7);
        parcel.writeString(this.action);
        parcel.writeByte(this.isVisible ? (byte) 1 : (byte) 0);
    }

    @Nullable
    public AppInfo clone() {
        try {
            return (AppInfo) super.clone();
        } catch (CloneNotSupportedException e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    public AppInfo() {
        this.position = -1;
        this.isVisible = true;
    }

    public AppInfo(String str) {
        this.position = -1;
        this.isVisible = true;
        setPackage_name(str);
    }

    public AppInfo(String str, String str2, int i7) {
        this.position = -1;
        this.isVisible = true;
        setPackage_name(str);
        this.name = str2;
        this.is_landscape_srceen = i7;
    }
}
