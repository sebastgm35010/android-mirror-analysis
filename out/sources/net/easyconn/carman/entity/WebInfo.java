package net.easyconn.carman.entity;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class WebInfo implements Parcelable {
    public static final Parcelable.Creator<WebInfo> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f55225b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f55226f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f55227g0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebInfo createFromParcel(Parcel parcel) {
            return new WebInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WebInfo[] newArray(int i7) {
            return new WebInfo[i7];
        }
    }

    protected WebInfo(Parcel parcel) {
        this.f55225b = parcel.readString().getBytes();
        this.f55226f0 = parcel.readString();
        this.f55227g0 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        if (Build.VERSION.SDK_INT >= 33) {
            parcel.writeBlob(this.f55225b);
        }
        parcel.writeString(this.f55226f0);
        parcel.writeString(this.f55227g0);
    }
}
