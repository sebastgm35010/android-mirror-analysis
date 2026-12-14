package no.nordicsemi.android.ble.response;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public class PhyResult implements Parcelable {
    public static final Parcelable.Creator<PhyResult> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f58804b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f58805f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f58806g0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PhyResult createFromParcel(Parcel parcel) {
            return new PhyResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PhyResult[] newArray(int i7) {
            return new PhyResult[i7];
        }
    }

    protected PhyResult(Parcel parcel) {
        this.f58804b = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f58805f0 = parcel.readInt();
        this.f58806g0 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f58804b, i7);
        parcel.writeInt(this.f58805f0);
        parcel.writeInt(this.f58806g0);
    }
}
