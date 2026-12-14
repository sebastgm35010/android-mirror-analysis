package net.easyconn.carman.bluetooth.bean;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public class IDevice implements Parcelable {
    public static final Parcelable.Creator<IDevice> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f53950b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public BluetoothDevice f53951f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f53952g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public UUID f53953h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public byte[] f53954i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String f53955j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public byte f53956k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f53957l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public String f53958m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public String f53959n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f53960o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f53961p0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IDevice createFromParcel(Parcel parcel) {
            return new IDevice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IDevice[] newArray(int i7) {
            return new IDevice[i7];
        }
    }

    public enum b {
        NONE,
        WRC1S,
        MINI,
        TPMS,
        HUD,
        DMA
    }

    public IDevice(b bVar, BluetoothDevice bluetoothDevice, String str, String str2, UUID uuid, byte[] bArr) {
        b bVar2 = b.NONE;
        this.f53960o0 = true;
        this.f53961p0 = false;
        this.f53950b = bVar;
        this.f53951f0 = bluetoothDevice;
        this.f53952g0 = str;
        this.f53955j0 = str2;
        this.f53953h0 = uuid;
        this.f53954i0 = bArr;
    }

    public String a() {
        String str = this.f53955j0;
        return (str == null || str.length() < 6) ? "" : String.format("MAC %s", this.f53955j0.substring(6));
    }

    public String b() {
        return String.format("VER %s", this.f53959n0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f53955j0, ((IDevice) obj).f53955j0);
    }

    public int hashCode() {
        String str = this.f53955j0;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "{name='" + this.f53952g0 + "', address='" + this.f53955j0 + "', type=" + this.f53950b + ", uuid=" + this.f53953h0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f53950b.ordinal());
        parcel.writeParcelable(this.f53951f0, i7);
        parcel.writeString(this.f53952g0);
        parcel.writeSerializable(this.f53953h0);
        parcel.writeByteArray(this.f53954i0);
        parcel.writeString(this.f53955j0);
        parcel.writeByte(this.f53956k0);
        parcel.writeString(this.f53957l0);
        parcel.writeString(this.f53958m0);
        parcel.writeString(this.f53959n0);
        parcel.writeInt(this.f53960o0 ? 1 : 0);
        parcel.writeInt(this.f53961p0 ? 1 : 0);
    }

    public IDevice(IDevice iDevice) {
        this.f53950b = b.NONE;
        this.f53960o0 = true;
        this.f53961p0 = false;
        if (iDevice != null) {
            this.f53951f0 = iDevice.f53951f0;
            this.f53950b = iDevice.f53950b;
            this.f53952g0 = iDevice.f53952g0;
            this.f53953h0 = iDevice.f53953h0;
            this.f53954i0 = iDevice.f53954i0;
            this.f53955j0 = iDevice.f53955j0;
            this.f53956k0 = iDevice.f53956k0;
            this.f53957l0 = iDevice.f53957l0;
            this.f53958m0 = iDevice.f53958m0;
            this.f53959n0 = iDevice.f53959n0;
            this.f53960o0 = iDevice.f53960o0;
            this.f53961p0 = iDevice.f53961p0;
        }
    }

    protected IDevice(Parcel parcel) {
        this.f53950b = b.NONE;
        this.f53960o0 = true;
        this.f53961p0 = false;
        this.f53950b = b.values()[parcel.readInt()];
        this.f53951f0 = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f53952g0 = parcel.readString();
        this.f53953h0 = (UUID) parcel.readSerializable();
        this.f53954i0 = parcel.createByteArray();
        this.f53955j0 = parcel.readString();
        this.f53956k0 = parcel.readByte();
        this.f53957l0 = parcel.readString();
        this.f53958m0 = parcel.readString();
        this.f53959n0 = parcel.readString();
        this.f53960o0 = parcel.readInt() == 1;
        this.f53961p0 = parcel.readInt() == 1;
    }
}
