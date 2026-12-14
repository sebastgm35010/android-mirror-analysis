package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public final class ScanFilter implements Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f58845b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f58846f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ParcelUuid f58847g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ParcelUuid f58848h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final ParcelUuid f58849i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final byte[] f58850j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final byte[] f58851k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final int f58852l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final byte[] f58853m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final byte[] f58854n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final ScanFilter f58844o0 = new b().a();
    public static final Parcelable.Creator<ScanFilter> CREATOR = new a();

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScanFilter createFromParcel(Parcel parcel) {
            b bVar = new b();
            if (parcel.readInt() == 1) {
                bVar.c(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                bVar.b(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                bVar.h(parcelUuid);
                if (parcel.readInt() == 1) {
                    bVar.i(parcelUuid, (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid2 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                if (parcel.readInt() == 1) {
                    byte[] bArr = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr);
                    if (parcel.readInt() == 0) {
                        bVar.f(parcelUuid2, bArr);
                    } else {
                        byte[] bArr2 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr2);
                        bVar.g(parcelUuid2, bArr, bArr2);
                    }
                }
            }
            int i7 = parcel.readInt();
            if (parcel.readInt() == 1) {
                byte[] bArr3 = new byte[parcel.readInt()];
                parcel.readByteArray(bArr3);
                if (parcel.readInt() == 0) {
                    bVar.d(i7, bArr3);
                } else {
                    byte[] bArr4 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr4);
                    bVar.e(i7, bArr3, bArr4);
                }
            }
            return bVar.a();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScanFilter[] newArray(int i7) {
            return new ScanFilter[i7];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f58855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f58856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ParcelUuid f58857c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ParcelUuid f58858d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ParcelUuid f58859e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f58860f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f58861g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f58862h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f58863i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f58864j;

        public ScanFilter a() {
            return new ScanFilter(this.f58855a, this.f58856b, this.f58857c, this.f58858d, this.f58859e, this.f58860f, this.f58861g, this.f58862h, this.f58863i, this.f58864j, null);
        }

        public b b(String str) {
            if (str == null || BluetoothAdapter.checkBluetoothAddress(str)) {
                this.f58856b = str;
                return this;
            }
            throw new IllegalArgumentException("invalid device address " + str);
        }

        public b c(String str) {
            this.f58855a = str;
            return this;
        }

        public b d(int i7, byte[] bArr) {
            if (bArr != null && i7 < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            this.f58862h = i7;
            this.f58863i = bArr;
            this.f58864j = null;
            return this;
        }

        public b e(int i7, byte[] bArr, byte[] bArr2) {
            if (bArr != null && i7 < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            if (bArr2 != null) {
                if (bArr == null) {
                    throw new IllegalArgumentException("manufacturerData is null while manufacturerDataMask is not null");
                }
                if (bArr.length != bArr2.length) {
                    throw new IllegalArgumentException("size mismatch for manufacturerData and manufacturerDataMask");
                }
            }
            this.f58862h = i7;
            this.f58863i = bArr;
            this.f58864j = bArr2;
            return this;
        }

        public b f(ParcelUuid parcelUuid, byte[] bArr) {
            if (parcelUuid == null) {
                throw new IllegalArgumentException("serviceDataUuid is null!");
            }
            this.f58859e = parcelUuid;
            this.f58860f = bArr;
            this.f58861g = null;
            return this;
        }

        public b g(ParcelUuid parcelUuid, byte[] bArr, byte[] bArr2) {
            if (parcelUuid == null) {
                throw new IllegalArgumentException("serviceDataUuid is null");
            }
            if (bArr2 != null) {
                if (bArr == null) {
                    throw new IllegalArgumentException("serviceData is null while serviceDataMask is not null");
                }
                if (bArr.length != bArr2.length) {
                    throw new IllegalArgumentException("size mismatch for service data and service data mask");
                }
            }
            this.f58859e = parcelUuid;
            this.f58860f = bArr;
            this.f58861g = bArr2;
            return this;
        }

        public b h(ParcelUuid parcelUuid) {
            this.f58857c = parcelUuid;
            this.f58858d = null;
            return this;
        }

        public b i(ParcelUuid parcelUuid, ParcelUuid parcelUuid2) {
            if (parcelUuid2 != null && parcelUuid == null) {
                throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
            }
            this.f58857c = parcelUuid;
            this.f58858d = parcelUuid2;
            return this;
        }
    }

    /* synthetic */ ScanFilter(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, byte[] bArr, byte[] bArr2, int i7, byte[] bArr3, byte[] bArr4, a aVar) {
        this(str, str2, parcelUuid, parcelUuid2, parcelUuid3, bArr, bArr2, i7, bArr3, bArr4);
    }

    private boolean l(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return bArr3 != null;
        }
        if (bArr3 == null || bArr3.length < bArr.length) {
            return false;
        }
        if (bArr2 == null) {
            for (int i7 = 0; i7 < bArr.length; i7++) {
                if (bArr3[i7] != bArr[i7]) {
                    return false;
                }
            }
            return true;
        }
        for (int i8 = 0; i8 < bArr.length; i8++) {
            byte b7 = bArr2[i8];
            if ((bArr3[i8] & b7) != (b7 & bArr[i8])) {
                return false;
            }
        }
        return true;
    }

    private static boolean m(UUID uuid, UUID uuid2, UUID uuid3) {
        if (uuid2 == null) {
            return uuid.equals(uuid3);
        }
        if ((uuid.getLeastSignificantBits() & uuid2.getLeastSignificantBits()) != (uuid3.getLeastSignificantBits() & uuid2.getLeastSignificantBits())) {
            return false;
        }
        return (uuid.getMostSignificantBits() & uuid2.getMostSignificantBits()) == (uuid2.getMostSignificantBits() & uuid3.getMostSignificantBits());
    }

    private static boolean n(ParcelUuid parcelUuid, ParcelUuid parcelUuid2, List list) {
        if (parcelUuid == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m(parcelUuid.getUuid(), parcelUuid2 == null ? null : parcelUuid2.getUuid(), ((ParcelUuid) it.next()).getUuid())) {
                return true;
            }
        }
        return false;
    }

    public String a() {
        return this.f58846f0;
    }

    public String b() {
        return this.f58845b;
    }

    public byte[] c() {
        return this.f58853m0;
    }

    public byte[] d() {
        return this.f58854n0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f58852l0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ScanFilter.class != obj.getClass()) {
            return false;
        }
        ScanFilter scanFilter = (ScanFilter) obj;
        return k.b(this.f58845b, scanFilter.f58845b) && k.b(this.f58846f0, scanFilter.f58846f0) && this.f58852l0 == scanFilter.f58852l0 && k.a(this.f58853m0, scanFilter.f58853m0) && k.a(this.f58854n0, scanFilter.f58854n0) && k.b(this.f58849i0, scanFilter.f58849i0) && k.a(this.f58850j0, scanFilter.f58850j0) && k.a(this.f58851k0, scanFilter.f58851k0) && k.b(this.f58847g0, scanFilter.f58847g0) && k.b(this.f58848h0, scanFilter.f58848h0);
    }

    public byte[] f() {
        return this.f58850j0;
    }

    public byte[] g() {
        return this.f58851k0;
    }

    public ParcelUuid h() {
        return this.f58849i0;
    }

    public int hashCode() {
        return k.c(this.f58845b, this.f58846f0, Integer.valueOf(this.f58852l0), Integer.valueOf(Arrays.hashCode(this.f58853m0)), Integer.valueOf(Arrays.hashCode(this.f58854n0)), this.f58849i0, Integer.valueOf(Arrays.hashCode(this.f58850j0)), Integer.valueOf(Arrays.hashCode(this.f58851k0)), this.f58847g0, this.f58848h0);
    }

    public ParcelUuid i() {
        return this.f58847g0;
    }

    public ParcelUuid j() {
        return this.f58848h0;
    }

    public boolean k(ScanResult scanResult) {
        if (scanResult == null) {
            return false;
        }
        BluetoothDevice bluetoothDeviceA = scanResult.a();
        String str = this.f58846f0;
        if (str != null && !str.equals(bluetoothDeviceA.getAddress())) {
            return false;
        }
        n nVarB = scanResult.b();
        if (nVarB == null && (this.f58845b != null || this.f58847g0 != null || this.f58853m0 != null || this.f58850j0 != null)) {
            return false;
        }
        String str2 = this.f58845b;
        if (str2 != null && !str2.equals(nVarB.c())) {
            return false;
        }
        ParcelUuid parcelUuid = this.f58847g0;
        if (parcelUuid != null && !n(parcelUuid, this.f58848h0, nVarB.f())) {
            return false;
        }
        ParcelUuid parcelUuid2 = this.f58849i0;
        if (parcelUuid2 != null && nVarB != null && !l(this.f58850j0, this.f58851k0, nVarB.e(parcelUuid2))) {
            return false;
        }
        int i7 = this.f58852l0;
        return i7 < 0 || nVarB == null || l(this.f58853m0, this.f58854n0, nVarB.d(i7));
    }

    public String toString() {
        return "BluetoothLeScanFilter [deviceName=" + this.f58845b + ", deviceAddress=" + this.f58846f0 + ", mUuid=" + this.f58847g0 + ", uuidMask=" + this.f58848h0 + ", serviceDataUuid=" + k.d(this.f58849i0) + ", serviceData=" + Arrays.toString(this.f58850j0) + ", serviceDataMask=" + Arrays.toString(this.f58851k0) + ", manufacturerId=" + this.f58852l0 + ", manufacturerData=" + Arrays.toString(this.f58853m0) + ", manufacturerDataMask=" + Arrays.toString(this.f58854n0) + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f58845b == null ? 0 : 1);
        String str = this.f58845b;
        if (str != null) {
            parcel.writeString(str);
        }
        parcel.writeInt(this.f58846f0 == null ? 0 : 1);
        String str2 = this.f58846f0;
        if (str2 != null) {
            parcel.writeString(str2);
        }
        parcel.writeInt(this.f58847g0 == null ? 0 : 1);
        ParcelUuid parcelUuid = this.f58847g0;
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i7);
            parcel.writeInt(this.f58848h0 == null ? 0 : 1);
            ParcelUuid parcelUuid2 = this.f58848h0;
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i7);
            }
        }
        parcel.writeInt(this.f58849i0 == null ? 0 : 1);
        ParcelUuid parcelUuid3 = this.f58849i0;
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i7);
            parcel.writeInt(this.f58850j0 == null ? 0 : 1);
            byte[] bArr = this.f58850j0;
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(this.f58850j0);
                parcel.writeInt(this.f58851k0 == null ? 0 : 1);
                byte[] bArr2 = this.f58851k0;
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(this.f58851k0);
                }
            }
        }
        parcel.writeInt(this.f58852l0);
        parcel.writeInt(this.f58853m0 == null ? 0 : 1);
        byte[] bArr3 = this.f58853m0;
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(this.f58853m0);
            parcel.writeInt(this.f58854n0 == null ? 0 : 1);
            byte[] bArr4 = this.f58854n0;
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(this.f58854n0);
            }
        }
    }

    private ScanFilter(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, byte[] bArr, byte[] bArr2, int i7, byte[] bArr3, byte[] bArr4) {
        this.f58845b = str;
        this.f58847g0 = parcelUuid;
        this.f58848h0 = parcelUuid2;
        this.f58846f0 = str2;
        this.f58849i0 = parcelUuid3;
        this.f58850j0 = bArr;
        this.f58851k0 = bArr2;
        this.f58852l0 = i7;
        this.f58853m0 = bArr3;
        this.f58854n0 = bArr4;
    }
}
