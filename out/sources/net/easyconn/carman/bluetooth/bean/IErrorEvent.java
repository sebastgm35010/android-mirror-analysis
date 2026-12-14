package net.easyconn.carman.bluetooth.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class IErrorEvent implements Parcelable {
    public static final Parcelable.Creator<IErrorEvent> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53962b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f53963f0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IErrorEvent createFromParcel(Parcel parcel) {
            return new IErrorEvent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IErrorEvent[] newArray(int i7) {
            return new IErrorEvent[i7];
        }
    }

    public IErrorEvent(v1.a aVar) {
        this.f53962b = aVar.code;
        this.f53963f0 = aVar.message;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f53962b);
        parcel.writeString(this.f53963f0);
    }

    protected IErrorEvent(Parcel parcel) {
        this.f53962b = parcel.readInt();
        this.f53963f0 = parcel.readString();
    }
}
