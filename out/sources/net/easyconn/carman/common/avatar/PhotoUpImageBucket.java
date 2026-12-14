package net.easyconn.carman.common.avatar;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class PhotoUpImageBucket implements Comparable<PhotoUpImageBucket>, Parcelable, Serializable {
    public static final Parcelable.Creator<PhotoUpImageBucket> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54111b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f54112f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public List f54113g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f54114h0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PhotoUpImageBucket createFromParcel(Parcel parcel) {
            return new PhotoUpImageBucket(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PhotoUpImageBucket[] newArray(int i7) {
            return new PhotoUpImageBucket[i7];
        }
    }

    protected PhotoUpImageBucket(Parcel parcel) {
        this.f54111b = 0;
        this.f54111b = parcel.readInt();
        this.f54112f0 = parcel.readString();
        this.f54114h0 = parcel.readString();
        this.f54113g0 = parcel.createTypedArrayList(PhotoUpImageItem.CREATOR);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(PhotoUpImageBucket photoUpImageBucket) {
        int i7 = this.f54111b;
        int i8 = photoUpImageBucket.f54111b;
        if (i7 < i8) {
            return -1;
        }
        if (i7 > i8) {
            return 1;
        }
        String str = this.f54112f0;
        if (str == null) {
            return 0;
        }
        if (str.compareTo(photoUpImageBucket.f54112f0) < 0) {
            return -1;
        }
        return this.f54112f0.compareTo(photoUpImageBucket.f54112f0) > 0 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.f54112f0;
    }

    public String g() {
        return this.f54114h0;
    }

    public List k() {
        return this.f54113g0;
    }

    public String toString() {
        return "PhotoUpImageBucket{count=" + this.f54111b + ", bucketName='" + this.f54112f0 + "', imageList=" + this.f54113g0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f54111b);
        parcel.writeString(this.f54112f0);
        parcel.writeString(this.f54114h0);
        parcel.writeTypedList(this.f54113g0);
    }
}
