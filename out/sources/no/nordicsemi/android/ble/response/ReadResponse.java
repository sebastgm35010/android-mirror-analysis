package no.nordicsemi.android.ble.response;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import no.nordicsemi.android.ble.data.Data;
import u5.b;

/* JADX INFO: loaded from: classes8.dex */
public class ReadResponse implements b, Parcelable {
    public static final Parcelable.Creator<ReadResponse> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f58807b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Data f58808f0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReadResponse createFromParcel(Parcel parcel) {
            return new ReadResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReadResponse[] newArray(int i7) {
            return new ReadResponse[i7];
        }
    }

    protected ReadResponse(Parcel parcel) {
        this.f58807b = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f58808f0 = (Data) parcel.readParcelable(Data.class.getClassLoader());
    }

    @Override // u5.b
    public void a(BluetoothDevice bluetoothDevice, Data data) {
        this.f58807b = bluetoothDevice;
        this.f58808f0 = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f58807b, i7);
        parcel.writeParcelable(this.f58808f0, i7);
    }
}
