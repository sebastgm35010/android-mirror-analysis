package no.nordicsemi.android.ble.response;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public class ConnectionPriorityResponse implements Parcelable {
    public static final Parcelable.Creator<ConnectionPriorityResponse> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f58798b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f58799f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f58800g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f58801h0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectionPriorityResponse createFromParcel(Parcel parcel) {
            return new ConnectionPriorityResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConnectionPriorityResponse[] newArray(int i7) {
            return new ConnectionPriorityResponse[i7];
        }
    }

    protected ConnectionPriorityResponse(Parcel parcel) {
        this.f58798b = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f58799f0 = parcel.readInt();
        this.f58800g0 = parcel.readInt();
        this.f58801h0 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f58798b, i7);
        parcel.writeInt(this.f58799f0);
        parcel.writeInt(this.f58800g0);
        parcel.writeInt(this.f58801h0);
    }
}
