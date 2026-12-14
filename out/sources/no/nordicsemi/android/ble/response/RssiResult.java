package no.nordicsemi.android.ble.response;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public class RssiResult implements Parcelable {
    public static final Parcelable.Creator<RssiResult> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f58809b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f58810f0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssiResult createFromParcel(Parcel parcel) {
            return new RssiResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssiResult[] newArray(int i7) {
            return new RssiResult[i7];
        }
    }

    protected RssiResult(Parcel parcel) {
        this.f58809b = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f58810f0 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f58809b, i7);
        parcel.writeInt(this.f58810f0);
    }
}
