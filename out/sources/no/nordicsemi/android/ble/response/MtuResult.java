package no.nordicsemi.android.ble.response;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import u5.d;

/* JADX INFO: loaded from: classes8.dex */
public class MtuResult implements d, Parcelable {
    public static final Parcelable.Creator<MtuResult> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f58802b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f58803f0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MtuResult createFromParcel(Parcel parcel) {
            return new MtuResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MtuResult[] newArray(int i7) {
            return new MtuResult[i7];
        }
    }

    protected MtuResult(Parcel parcel) {
        this.f58802b = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f58803f0 = parcel.readInt();
    }

    @Override // u5.d
    public void a(BluetoothDevice bluetoothDevice, int i7) {
        this.f58802b = bluetoothDevice;
        this.f58803f0 = i7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f58802b, i7);
        parcel.writeInt(this.f58803f0);
    }
}
