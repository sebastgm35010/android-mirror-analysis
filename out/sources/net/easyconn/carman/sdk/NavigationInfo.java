package net.easyconn.carman.sdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public class NavigationInfo implements Parcelable {
    public static final Parcelable.Creator<NavigationInfo> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56821b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f56822f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f56823g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f56824h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f56825i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f56826j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f56827k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private String f56828l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f56829m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f56830n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f56831o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f56832p0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavigationInfo createFromParcel(Parcel parcel) {
            return new NavigationInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public NavigationInfo[] newArray(int i7) {
            return new NavigationInfo[i7];
        }
    }

    protected NavigationInfo(Parcel parcel) {
        this.f56821b = parcel.readInt();
        this.f56822f0 = parcel.readString();
        this.f56823g0 = parcel.readInt();
        this.f56824h0 = parcel.readInt();
        this.f56825i0 = parcel.readInt();
        this.f56826j0 = parcel.readInt();
        this.f56827k0 = parcel.readInt();
        this.f56828l0 = parcel.readString();
        this.f56829m0 = parcel.readInt();
        this.f56830n0 = parcel.readInt();
        this.f56831o0 = parcel.readInt();
        this.f56832p0 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f56821b);
        parcel.writeString(this.f56822f0);
        parcel.writeInt(this.f56823g0);
        parcel.writeInt(this.f56824h0);
        parcel.writeInt(this.f56825i0);
        parcel.writeInt(this.f56826j0);
        parcel.writeInt(this.f56827k0);
        parcel.writeString(this.f56828l0);
        parcel.writeInt(this.f56829m0);
        parcel.writeInt(this.f56830n0);
        parcel.writeInt(this.f56831o0);
        parcel.writeInt(this.f56832p0);
    }
}
