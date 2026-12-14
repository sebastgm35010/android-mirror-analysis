package no.nordicsemi.android.ble.response;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import no.nordicsemi.android.ble.data.Data;
import u5.c;

/* JADX INFO: loaded from: classes8.dex */
public class WriteResponse implements c, Parcelable {
    public static final Parcelable.Creator<WriteResponse> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f58811b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Data f58812f0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WriteResponse createFromParcel(Parcel parcel) {
            return new WriteResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WriteResponse[] newArray(int i7) {
            return new WriteResponse[i7];
        }
    }

    protected WriteResponse(Parcel parcel) {
        this.f58811b = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f58812f0 = (Data) parcel.readParcelable(Data.class.getClassLoader());
    }

    @Override // u5.c
    public void a(BluetoothDevice bluetoothDevice, Data data) {
        this.f58811b = bluetoothDevice;
        this.f58812f0 = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f58811b, i7);
        parcel.writeParcelable(this.f58812f0, i7);
    }
}
