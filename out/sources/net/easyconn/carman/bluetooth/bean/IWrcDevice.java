package net.easyconn.carman.bluetooth.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class IWrcDevice extends IDevice {
    public static final Parcelable.Creator<IWrcDevice> CREATOR = new a();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public c f53988q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private b f53989r0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IWrcDevice createFromParcel(Parcel parcel) {
            return new IWrcDevice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IWrcDevice[] newArray(int i7) {
            return new IWrcDevice[i7];
        }
    }

    public enum b {
        BLE_DEFAULT(-1),
        BLE_GATT(0),
        BLE_TOUCH(1);

        private int mode;

        b(int i7) {
            this.mode = i7;
        }
    }

    public enum c {
        APPLICATION,
        BOOTLOADER
    }

    public IWrcDevice(IDevice iDevice) {
        super(iDevice);
        this.f53988q0 = c.APPLICATION;
        this.f53989r0 = b.BLE_DEFAULT;
    }

    @Override // net.easyconn.carman.bluetooth.bean.IDevice, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // net.easyconn.carman.bluetooth.bean.IDevice, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        c cVar = this.f53988q0;
        parcel.writeInt(cVar == null ? -1 : cVar.ordinal());
        b bVar = this.f53989r0;
        parcel.writeInt(bVar != null ? bVar.ordinal() : -1);
    }

    protected IWrcDevice(Parcel parcel) {
        super(parcel);
        this.f53988q0 = c.APPLICATION;
        this.f53989r0 = b.BLE_DEFAULT;
        int i7 = parcel.readInt();
        this.f53988q0 = i7 == -1 ? null : c.values()[i7];
        int i8 = parcel.readInt();
        this.f53989r0 = i8 != -1 ? b.values()[i8] : null;
    }
}
