package net.easyconn.carman.bluetooth.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class IHudDevice extends IDevice {
    public static final Parcelable.Creator<IHudDevice> CREATOR = new a();

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IHudDevice createFromParcel(Parcel parcel) {
            return new IHudDevice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IHudDevice[] newArray(int i7) {
            return new IHudDevice[i7];
        }
    }

    protected IHudDevice(Parcel parcel) {
        super(parcel);
    }

    @Override // net.easyconn.carman.bluetooth.bean.IDevice, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
    }
}
