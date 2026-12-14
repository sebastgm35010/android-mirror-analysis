package net.easyconn.carman.phone.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class Contacts extends d4.a implements Cloneable, Parcelable {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f56683g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f56684h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private List f56685i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private h f56686j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private StringBuffer f56687k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f56688l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f56689m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f56690n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f56691o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f56692p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f56693q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f56694r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Contacts f56695s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final i f56676t0 = i.CallTimes;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static Comparator f56677u0 = Collator.getInstance(Locale.CHINA);

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static Comparator f56678v0 = new a();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static Comparator f56679w0 = new b();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static Comparator f56680x0 = new c();

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static Comparator f56681y0 = new d();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static Comparator f56682z0 = new e();
    public static Comparator A0 = new f();
    public static final Parcelable.Creator<Contacts> CREATOR = new g();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Contacts contacts, Contacts contacts2) {
            long j7 = Long.parseLong(contacts.j());
            long j8 = Long.parseLong(contacts2.j());
            if (j7 < j8) {
                return 1;
            }
            return j7 == j8 ? 0 : -1;
        }
    }

    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Contacts contacts, Contacts contacts2) {
            return contacts2.a().compareTo(contacts.a());
        }
    }

    class c implements Comparator {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Contacts contacts, Contacts contacts2) {
            return Contacts.f56677u0.compare(contacts.f56683g0, contacts2.f56683g0);
        }
    }

    class d implements Comparator {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Contacts contacts, Contacts contacts2) {
            return Contacts.g(contacts, contacts2);
        }
    }

    class e implements Comparator {
        e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Contacts contacts, Contacts contacts2) {
            if (Contacts.e(contacts, contacts2) == 0) {
                return 0;
            }
            return Contacts.e(contacts, contacts2);
        }
    }

    class f implements Comparator {
        f() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Contacts contacts, Contacts contacts2) {
            return Contacts.f(contacts.i(), contacts2.i());
        }
    }

    class g implements Parcelable.Creator {
        g() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Contacts createFromParcel(Parcel parcel) {
            return new Contacts(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Contacts[] newArray(int i7) {
            return new Contacts[i7];
        }
    }

    public enum h {
        SearchByNull,
        SearchByName,
        SearchByPhoneNumber
    }

    public enum i {
        SortKey,
        CallTimes
    }

    protected Contacts(Parcel parcel) {
        this.f56683g0 = parcel.readString();
        this.f56684h0 = parcel.readString();
        this.f56685i0 = parcel.createTypedArrayList(PinyinUnit.CREATOR);
        int i7 = parcel.readInt();
        this.f56686j0 = i7 == -1 ? null : h.values()[i7];
        this.f56687k0 = (StringBuffer) parcel.readSerializable();
        this.f56688l0 = parcel.readInt();
        this.f56689m0 = parcel.readInt();
        this.f56690n0 = parcel.readByte() != 0;
        this.f56691o0 = parcel.readByte() != 0;
        this.f56692p0 = parcel.readByte() != 0;
        this.f56693q0 = parcel.readByte() != 0;
        this.f56694r0 = parcel.readByte() != 0;
        this.f56695s0 = (Contacts) parcel.readParcelable(Contacts.class.getClassLoader());
    }

    public static int e(Contacts contacts, Contacts contacts2) {
        int length = contacts.getName().length();
        int length2 = contacts2.getName().length();
        float fH = contacts.h() / (length * 1.0f);
        float fH2 = contacts2.h() / (length2 * 1.0f);
        if (fH == 1.0f) {
            return fH2 == 1.0f ? 0 : -1;
        }
        return fH2 == 1.0f ? 1 : 0;
    }

    public static int f(int i7, int i8) {
        if (i7 < i8) {
            return -1;
        }
        return i7 == i8 ? 0 : 1;
    }

    public static int g(Contacts contacts, Contacts contacts2) {
        if (Character.isDigit(contacts.getName().charAt(0))) {
            return 1;
        }
        return Character.isDigit(contacts2.getName().charAt(0)) ? -1 : 0;
    }

    @Override // d4.a
    protected Object clone() {
        Contacts contacts = (Contacts) super.clone();
        contacts.f56685i0 = new ArrayList();
        Iterator it = this.f56685i0.iterator();
        while (it.hasNext()) {
            contacts.f56685i0.add((PinyinUnit) ((PinyinUnit) it.next()).clone());
        }
        contacts.f56686j0 = this.f56686j0;
        contacts.f56687k0 = new StringBuffer(this.f56687k0);
        contacts.f56695s0 = this.f56695s0;
        return super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int h() {
        return this.f56689m0;
    }

    public int i() {
        return this.f56688l0;
    }

    public String j() {
        return this.f56684h0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f56683g0);
        parcel.writeString(this.f56684h0);
        parcel.writeTypedList(this.f56685i0);
        h hVar = this.f56686j0;
        parcel.writeInt(hVar == null ? -1 : hVar.ordinal());
        parcel.writeSerializable(this.f56687k0);
        parcel.writeInt(this.f56688l0);
        parcel.writeInt(this.f56689m0);
        parcel.writeByte(this.f56690n0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f56691o0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f56692p0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f56693q0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f56694r0 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f56695s0, i7);
    }
}
