package net.easyconn.carman.phone.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class CustomContact implements Parcelable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f56702b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f56703f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private StringBuffer f56704g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f56705h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f56706i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f56707j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private String f56708k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f56709l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private String f56710m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f56711n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private String f56712o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private List f56713p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private g f56714q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static Comparator f56696r0 = Collator.getInstance(Locale.CHINA);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static Comparator f56697s0 = new a();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static Comparator f56698t0 = new b();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static Comparator f56699u0 = new c();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static Comparator f56700v0 = new d();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static Comparator f56701w0 = new e();
    public static final Parcelable.Creator<CustomContact> CREATOR = new f();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CustomContact customContact, CustomContact customContact2) {
            return CustomContact.f56696r0.compare(customContact.o(), customContact2.o());
        }
    }

    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CustomContact customContact, CustomContact customContact2) {
            return customContact2.s().compareTo(customContact.s());
        }
    }

    class c implements Comparator {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CustomContact customContact, CustomContact customContact2) {
            return CustomContact.j(customContact, customContact2);
        }
    }

    class d implements Comparator {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CustomContact customContact, CustomContact customContact2) {
            if (CustomContact.h(customContact, customContact2) == 0) {
                return 0;
            }
            return CustomContact.h(customContact, customContact2);
        }
    }

    class e implements Comparator {
        e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CustomContact customContact, CustomContact customContact2) {
            return CustomContact.i(customContact.r(), customContact2.r());
        }
    }

    class f implements Parcelable.Creator {
        f() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CustomContact createFromParcel(Parcel parcel) {
            return new CustomContact(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomContact[] newArray(int i7) {
            return new CustomContact[i7];
        }
    }

    public enum g {
        SearchByNull,
        SearchByName,
        SearchByPhoneNumber
    }

    public CustomContact() {
    }

    public static int h(CustomContact customContact, CustomContact customContact2) {
        int length = customContact.getName().length();
        int length2 = customContact2.getName().length();
        float fQ = customContact.q() / (length * 1.0f);
        float fQ2 = customContact2.q() / (length2 * 1.0f);
        if (fQ == 1.0f) {
            return fQ2 == 1.0f ? 0 : -1;
        }
        return fQ2 == 1.0f ? 1 : 0;
    }

    public static int i(int i7, int i8) {
        if (i7 < i8) {
            return -1;
        }
        return i7 == i8 ? 0 : 1;
    }

    public static int j(CustomContact customContact, CustomContact customContact2) {
        if (Character.isDigit(customContact.getName().charAt(0))) {
            return 1;
        }
        return Character.isDigit(customContact2.getName().charAt(0)) ? -1 : 0;
    }

    public void A(StringBuffer stringBuffer) {
        this.f56704g0 = stringBuffer;
    }

    public void B(int i7) {
        this.f56709l0 = i7;
    }

    public void C(int i7) {
        this.f56707j0 = i7;
    }

    public void D(g gVar) {
        this.f56714q0 = gVar;
    }

    public void E(String str) {
        this.f56710m0 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        CustomContact customContact = (CustomContact) obj;
        String str = this.f56702b;
        return str != null && str.equals(customContact.l());
    }

    public void g() {
        StringBuffer stringBuffer = this.f56704g0;
        if (stringBuffer != null) {
            stringBuffer.delete(0, stringBuffer.length());
        }
    }

    public String getName() {
        return this.f56708k0;
    }

    public String k() {
        return this.f56711n0;
    }

    public String l() {
        return this.f56702b;
    }

    public List m() {
        if (this.f56713p0 == null) {
            this.f56713p0 = new ArrayList();
        }
        return this.f56713p0;
    }

    public int n() {
        return this.f56705h0;
    }

    public String o() {
        return this.f56703f0;
    }

    public StringBuffer p() {
        return this.f56704g0;
    }

    public int q() {
        return this.f56709l0;
    }

    public int r() {
        return this.f56707j0;
    }

    public String s() {
        return this.f56710m0;
    }

    public void t(String str) {
        this.f56711n0 = str;
    }

    public void u(String str) {
        this.f56708k0 = str;
    }

    public void v(String str) {
        this.f56702b = str;
    }

    public void w(int i7) {
        this.f56705h0 = i7;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f56702b);
        parcel.writeString(this.f56703f0);
        parcel.writeSerializable(this.f56704g0);
        parcel.writeInt(this.f56705h0);
        parcel.writeInt(this.f56706i0);
        parcel.writeInt(this.f56707j0);
        parcel.writeString(this.f56708k0);
        parcel.writeInt(this.f56709l0);
        parcel.writeString(this.f56710m0);
        parcel.writeString(this.f56711n0);
        parcel.writeString(this.f56712o0);
        parcel.writeTypedList(this.f56713p0);
        g gVar = this.f56714q0;
        parcel.writeInt(gVar == null ? -1 : gVar.ordinal());
    }

    public void x(String str) {
        this.f56703f0 = str;
    }

    public void y(int i7) {
        this.f56706i0 = i7;
    }

    public void z(String str) {
        StringBuffer stringBuffer = this.f56704g0;
        if (stringBuffer != null) {
            stringBuffer.delete(0, stringBuffer.length());
            this.f56704g0.append(str);
        }
    }

    protected CustomContact(Parcel parcel) {
        this.f56702b = parcel.readString();
        this.f56703f0 = parcel.readString();
        this.f56704g0 = (StringBuffer) parcel.readSerializable();
        this.f56705h0 = parcel.readInt();
        this.f56706i0 = parcel.readInt();
        this.f56707j0 = parcel.readInt();
        this.f56708k0 = parcel.readString();
        this.f56709l0 = parcel.readInt();
        this.f56710m0 = parcel.readString();
        this.f56711n0 = parcel.readString();
        this.f56712o0 = parcel.readString();
        this.f56713p0 = parcel.createTypedArrayList(PinyinUnit.CREATOR);
        int i7 = parcel.readInt();
        this.f56714q0 = i7 == -1 ? null : g.values()[i7];
    }
}
