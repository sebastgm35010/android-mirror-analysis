package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public final class ScanResult implements Parcelable {
    public static final Parcelable.Creator<ScanResult> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BluetoothDevice f58865b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private n f58866f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f58867g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final long f58868h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f58869i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f58870j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final int f58871k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final int f58872l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final int f58873m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final int f58874n0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScanResult createFromParcel(Parcel parcel) {
            return new ScanResult(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScanResult[] newArray(int i7) {
            return new ScanResult[i7];
        }
    }

    /* synthetic */ ScanResult(Parcel parcel, a aVar) {
        this(parcel);
    }

    public BluetoothDevice a() {
        return this.f58865b;
    }

    public n b() {
        return this.f58866f0;
    }

    public long c() {
        return this.f58868h0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ScanResult.class != obj.getClass()) {
            return false;
        }
        ScanResult scanResult = (ScanResult) obj;
        return k.b(this.f58865b, scanResult.f58865b) && this.f58867g0 == scanResult.f58867g0 && k.b(this.f58866f0, scanResult.f58866f0) && this.f58868h0 == scanResult.f58868h0 && this.f58869i0 == scanResult.f58869i0 && this.f58870j0 == scanResult.f58870j0 && this.f58871k0 == scanResult.f58871k0 && this.f58872l0 == scanResult.f58872l0 && this.f58873m0 == scanResult.f58873m0 && this.f58874n0 == scanResult.f58874n0;
    }

    public int hashCode() {
        return k.c(this.f58865b, Integer.valueOf(this.f58867g0), this.f58866f0, Long.valueOf(this.f58868h0), Integer.valueOf(this.f58869i0), Integer.valueOf(this.f58870j0), Integer.valueOf(this.f58871k0), Integer.valueOf(this.f58872l0), Integer.valueOf(this.f58873m0), Integer.valueOf(this.f58874n0));
    }

    public String toString() {
        return "ScanResult{device=" + this.f58865b + ", scanRecord=" + k.d(this.f58866f0) + ", rssi=" + this.f58867g0 + ", timestampNanos=" + this.f58868h0 + ", eventType=" + this.f58869i0 + ", primaryPhy=" + this.f58870j0 + ", secondaryPhy=" + this.f58871k0 + ", advertisingSid=" + this.f58872l0 + ", txPower=" + this.f58873m0 + ", periodicAdvertisingInterval=" + this.f58874n0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        this.f58865b.writeToParcel(parcel, i7);
        if (this.f58866f0 != null) {
            parcel.writeInt(1);
            parcel.writeByteArray(this.f58866f0.b());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f58867g0);
        parcel.writeLong(this.f58868h0);
        parcel.writeInt(this.f58869i0);
        parcel.writeInt(this.f58870j0);
        parcel.writeInt(this.f58871k0);
        parcel.writeInt(this.f58872l0);
        parcel.writeInt(this.f58873m0);
        parcel.writeInt(this.f58874n0);
    }

    public ScanResult(BluetoothDevice bluetoothDevice, n nVar, int i7, long j7) {
        this.f58865b = bluetoothDevice;
        this.f58866f0 = nVar;
        this.f58867g0 = i7;
        this.f58868h0 = j7;
        this.f58869i0 = 17;
        this.f58870j0 = 1;
        this.f58871k0 = 0;
        this.f58872l0 = 255;
        this.f58873m0 = 127;
        this.f58874n0 = 0;
    }

    public ScanResult(BluetoothDevice bluetoothDevice, int i7, int i8, int i9, int i10, int i11, int i12, int i13, n nVar, long j7) {
        this.f58865b = bluetoothDevice;
        this.f58869i0 = i7;
        this.f58870j0 = i8;
        this.f58871k0 = i9;
        this.f58872l0 = i10;
        this.f58873m0 = i11;
        this.f58867g0 = i12;
        this.f58874n0 = i13;
        this.f58866f0 = nVar;
        this.f58868h0 = j7;
    }

    private ScanResult(Parcel parcel) {
        this.f58865b = (BluetoothDevice) BluetoothDevice.CREATOR.createFromParcel(parcel);
        if (parcel.readInt() == 1) {
            this.f58866f0 = n.g(parcel.createByteArray());
        }
        this.f58867g0 = parcel.readInt();
        this.f58868h0 = parcel.readLong();
        this.f58869i0 = parcel.readInt();
        this.f58870j0 = parcel.readInt();
        this.f58871k0 = parcel.readInt();
        this.f58872l0 = parcel.readInt();
        this.f58873m0 = parcel.readInt();
        this.f58874n0 = parcel.readInt();
    }
}
