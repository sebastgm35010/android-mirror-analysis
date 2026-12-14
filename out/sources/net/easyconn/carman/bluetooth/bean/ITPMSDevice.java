package net.easyconn.carman.bluetooth.bean;

import android.os.Parcel;
import android.os.Parcelable;
import v1.b;
import v1.c;

/* JADX INFO: loaded from: classes7.dex */
public class ITPMSDevice extends IDevice {
    public static final Parcelable.Creator<ITPMSDevice> CREATOR = new a();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ITyre f53964q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public ITyre f53965r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public ITyre f53966s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public ITyre f53967t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Settings f53968u0;

    public static class Settings implements Parcelable {
        public static final Parcelable.Creator<Settings> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f53969b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public b f53970f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public b f53971g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public c f53972h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f53973i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f53974j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int f53975k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public int f53976l0;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Settings createFromParcel(Parcel parcel) {
                return new Settings(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Settings[] newArray(int i7) {
                return new Settings[i7];
            }
        }

        protected Settings(Parcel parcel) {
            b bVar = b.OPEN;
            this.f53969b = bVar;
            this.f53970f0 = b.CLOSE;
            this.f53971g0 = bVar;
            this.f53972h0 = c.BAR;
            this.f53973i0 = 32;
            this.f53974j0 = 18;
            this.f53975k0 = 25;
            this.f53976l0 = 90;
            int i7 = parcel.readInt();
            this.f53969b = i7 == -1 ? null : b.values()[i7];
            int i8 = parcel.readInt();
            this.f53970f0 = i8 == -1 ? null : b.values()[i8];
            int i9 = parcel.readInt();
            this.f53972h0 = i9 == -1 ? null : c.values()[i9];
            this.f53973i0 = parcel.readInt();
            this.f53974j0 = parcel.readInt();
            this.f53976l0 = parcel.readInt();
            int i10 = parcel.readInt();
            this.f53971g0 = i10 != -1 ? b.values()[i10] : null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            b bVar = this.f53969b;
            parcel.writeInt(bVar == null ? -1 : bVar.ordinal());
            b bVar2 = this.f53970f0;
            parcel.writeInt(bVar2 == null ? -1 : bVar2.ordinal());
            c cVar = this.f53972h0;
            parcel.writeInt(cVar == null ? -1 : cVar.ordinal());
            parcel.writeInt(this.f53973i0);
            parcel.writeInt(this.f53974j0);
            parcel.writeInt(this.f53976l0);
            b bVar3 = this.f53971g0;
            parcel.writeInt(bVar3 != null ? bVar3.ordinal() : -1);
        }
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ITPMSDevice createFromParcel(Parcel parcel) {
            return new ITPMSDevice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ITPMSDevice[] newArray(int i7) {
            return new ITPMSDevice[i7];
        }
    }

    protected ITPMSDevice(Parcel parcel) {
        super(parcel);
        this.f53964q0 = (ITyre) parcel.readParcelable(ITyre.class.getClassLoader());
        this.f53965r0 = (ITyre) parcel.readParcelable(ITyre.class.getClassLoader());
        this.f53966s0 = (ITyre) parcel.readParcelable(ITyre.class.getClassLoader());
        this.f53967t0 = (ITyre) parcel.readParcelable(ITyre.class.getClassLoader());
        this.f53968u0 = (Settings) parcel.readParcelable(Settings.class.getClassLoader());
    }

    @Override // net.easyconn.carman.bluetooth.bean.IDevice, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // net.easyconn.carman.bluetooth.bean.IDevice, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeParcelable(this.f53964q0, i7);
        parcel.writeParcelable(this.f53965r0, i7);
        parcel.writeParcelable(this.f53966s0, i7);
        parcel.writeParcelable(this.f53967t0, i7);
        parcel.writeParcelable(this.f53968u0, i7);
    }
}
