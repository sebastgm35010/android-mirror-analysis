package net.easyconn.carman.common.avatar;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class PhotoUpImageItem implements Comparable<PhotoUpImageItem>, Parcelable, Serializable {
    public static final Parcelable.Creator<PhotoUpImageItem> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54115b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f54116f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f54117g0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PhotoUpImageItem createFromParcel(Parcel parcel) {
            return new PhotoUpImageItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PhotoUpImageItem[] newArray(int i7) {
            return new PhotoUpImageItem[i7];
        }
    }

    protected PhotoUpImageItem(Parcel parcel) {
        this.f54117g0 = false;
        this.f54115b = parcel.readString();
        this.f54116f0 = parcel.readString();
        this.f54117g0 = parcel.readByte() != 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(PhotoUpImageItem photoUpImageItem) {
        String str = this.f54115b;
        if (str != null) {
            if (str.compareTo(photoUpImageItem.f54115b) < 0) {
                return -1;
            }
            if (this.f54115b.compareTo(photoUpImageItem.f54115b) > 0) {
                return 1;
            }
        }
        String str2 = this.f54116f0;
        if (str2 == null) {
            return 0;
        }
        if (str2.compareTo(photoUpImageItem.f54116f0) < 0) {
            return -1;
        }
        return this.f54116f0.compareTo(photoUpImageItem.f54116f0) > 0 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.f54116f0;
    }

    public String toString() {
        return "PhotoUpImageItem{imageId='" + this.f54115b + "', imagePath='" + this.f54116f0 + "', isSelected=" + this.f54117g0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f54115b);
        parcel.writeString(this.f54116f0);
        parcel.writeByte(this.f54117g0 ? (byte) 1 : (byte) 0);
    }
}
