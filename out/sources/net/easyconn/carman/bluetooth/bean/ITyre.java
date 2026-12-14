package net.easyconn.carman.bluetooth.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class ITyre implements Parcelable {
    public static final Parcelable.Creator<ITyre> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f53977b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ITPMSDevice.Settings f53978f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public byte[] f53979g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f53980h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public d f53981i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public b f53982j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public e f53983k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f53984l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f53985m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f53986n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public v1.c f53987o0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ITyre createFromParcel(Parcel parcel) {
            return new ITyre(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ITyre[] newArray(int i7) {
            return new ITyre[i7];
        }
    }

    public enum b {
        OK("正常"),
        LOW("电量低");

        public String describe;

        b(String str) {
            this.describe = str;
        }
    }

    public enum c {
        LEFT_FRONT((byte) 1, "左前轮"),
        RIGHT_FRONT((byte) 2, "右前轮"),
        LEFT_BEHIND((byte) 3, "左后轮"),
        RIGHT_BEHIND((byte) 4, "右后轮");

        public byte order;
        public String text;

        c(byte b7, String str) {
            this.order = b7;
            this.text = str;
        }
    }

    public enum d {
        OK("正常"),
        LOW_ALARM("低压报警"),
        HIGH_ALARM("高压报警"),
        SENSOR_INVALID("传感器失效");

        public String describe;

        d(String str) {
            this.describe = str;
        }
    }

    public enum e {
        OK("正常"),
        HIGH("高温报警");

        public String describe;

        e(String str) {
            this.describe = str;
        }
    }

    protected ITyre(Parcel parcel) {
        this.f53981i0 = d.OK;
        this.f53982j0 = b.OK;
        this.f53983k0 = e.OK;
        this.f53984l0 = -1;
        this.f53987o0 = v1.c.BAR;
        int i7 = parcel.readInt();
        this.f53977b = i7 == -1 ? null : c.values()[i7];
        this.f53978f0 = (ITPMSDevice.Settings) parcel.readParcelable(ITPMSDevice.Settings.class.getClassLoader());
        this.f53979g0 = parcel.createByteArray();
        this.f53980h0 = parcel.readString();
        int i8 = parcel.readInt();
        this.f53981i0 = i8 == -1 ? null : d.values()[i8];
        int i9 = parcel.readInt();
        this.f53982j0 = i9 == -1 ? null : b.values()[i9];
        int i10 = parcel.readInt();
        this.f53983k0 = i10 == -1 ? null : e.values()[i10];
        this.f53984l0 = parcel.readInt();
        this.f53985m0 = parcel.readInt();
        this.f53986n0 = parcel.readInt();
        int i11 = parcel.readInt();
        this.f53987o0 = i11 != -1 ? v1.c.values()[i11] : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{orientation=");
        c cVar = this.f53977b;
        sb.append(cVar != null ? cVar.text : "");
        sb.append(", id=");
        sb.append(this.f53980h0);
        sb.append(", pressureState=");
        sb.append(this.f53981i0);
        sb.append(", batteryState=");
        sb.append(this.f53982j0);
        sb.append(", temperatureState=");
        sb.append(this.f53983k0);
        sb.append(", pressure=");
        sb.append(this.f53984l0);
        sb.append(", temperature=");
        sb.append(this.f53985m0);
        sb.append(", battery=");
        sb.append(this.f53986n0);
        sb.append(", unit=");
        sb.append(this.f53987o0);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        c cVar = this.f53977b;
        parcel.writeInt(cVar == null ? -1 : cVar.ordinal());
        parcel.writeParcelable(this.f53978f0, i7);
        parcel.writeByteArray(this.f53979g0);
        parcel.writeString(this.f53980h0);
        d dVar = this.f53981i0;
        parcel.writeInt(dVar == null ? -1 : dVar.ordinal());
        b bVar = this.f53982j0;
        parcel.writeInt(bVar == null ? -1 : bVar.ordinal());
        e eVar = this.f53983k0;
        parcel.writeInt(eVar == null ? -1 : eVar.ordinal());
        parcel.writeInt(this.f53984l0);
        parcel.writeInt(this.f53985m0);
        parcel.writeInt(this.f53986n0);
        v1.c cVar2 = this.f53987o0;
        parcel.writeInt(cVar2 != null ? cVar2.ordinal() : -1);
    }
}
