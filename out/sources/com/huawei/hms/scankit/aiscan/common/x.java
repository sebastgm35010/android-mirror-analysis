package com.huawei.hms.scankit.aiscan.common;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.scankit.p.L;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements Parcelable {
    public static final Parcelable.Creator<x> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f43814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z[] f43816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BarcodeFormat f43817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f43818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f43819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f43820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f43821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f43822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<Rect> f43823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f43824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f43825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<Rect> f43826n;

    public x(float f7) {
        this.f43819g = false;
        this.f43821i = f7;
        this.f43813a = null;
        this.f43814b = new byte[0];
        this.f43815c = 0;
        this.f43816d = new z[0];
        this.f43817e = BarcodeFormat.NONE;
        this.f43818f = 0L;
        this.f43820h = false;
        this.f43822j = 0;
        this.f43824l = false;
        this.f43825m = 0;
        this.f43823k = new ArrayList();
        this.f43826n = new ArrayList();
    }

    public void a(float f7) {
        if (f7 < 20.0f) {
            this.f43822j = 0;
            return;
        }
        if (f7 < 50.0f) {
            this.f43822j = 2;
            return;
        }
        if (f7 < 90.0f) {
            this.f43822j = 1;
            return;
        }
        if (f7 < 140.0f) {
            this.f43822j = 0;
        } else if (f7 < 190.0f) {
            this.f43822j = -1;
        } else if (f7 <= 255.0f) {
            this.f43822j = -2;
        }
    }

    public void b(boolean z6) {
        this.f43819g = z6;
    }

    public List<Rect> c() {
        return this.f43823k;
    }

    public int d() {
        return this.f43822j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Rect> e() {
        return this.f43826n;
    }

    public int f() {
        return this.f43825m;
    }

    public byte[] g() {
        return this.f43814b;
    }

    public z[] h() {
        return this.f43816d;
    }

    public String i() {
        return this.f43813a;
    }

    public float j() {
        return this.f43821i;
    }

    public boolean k() {
        return this.f43824l;
    }

    public String toString() {
        return this.f43813a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f43813a);
        parcel.writeByteArray(this.f43814b);
        parcel.writeInt(this.f43815c);
        parcel.writeTypedArray(this.f43816d, i7);
        parcel.writeParcelable(this.f43817e, i7);
        parcel.writeLong(this.f43818f);
        parcel.writeInt(this.f43819g ? 1 : 0);
        parcel.writeInt(this.f43820h ? 1 : 0);
        parcel.writeFloat(this.f43821i);
        parcel.writeInt(this.f43822j);
        parcel.writeList(this.f43823k);
    }

    public void b(float f7) {
        if (f7 < 50.0f) {
            this.f43825m = 2;
            return;
        }
        if (f7 < 90.0f) {
            this.f43825m = 1;
            return;
        }
        if (f7 < 140.0f) {
            this.f43825m = 0;
        } else if (f7 < 190.0f) {
            this.f43825m = -1;
        } else if (f7 <= 255.0f) {
            this.f43825m = -2;
        }
    }

    public void a(L l6) {
        int iD = (int) l6.d();
        int iE = (int) l6.e();
        this.f43823k.add(new Rect(iD, iE, ((int) l6.f()) + iD, ((int) l6.c()) + iE));
    }

    public void b(L l6) {
        int iD = (int) l6.d();
        int iE = (int) l6.e();
        this.f43826n.add(new Rect(iD, iE, ((int) l6.f()) + iD, ((int) l6.c()) + iE));
    }

    public void a(boolean z6) {
        this.f43824l = z6;
    }

    public BarcodeFormat b() {
        return this.f43817e;
    }

    public void a(int i7) {
        this.f43825m = i7;
    }

    public void b(z[] zVarArr) {
        this.f43816d = zVarArr;
    }

    public void a(z[] zVarArr) {
        z[] zVarArr2 = this.f43816d;
        if (zVarArr2 == null) {
            this.f43816d = zVarArr;
            return;
        }
        if (zVarArr == null || zVarArr.length <= 0) {
            return;
        }
        z[] zVarArr3 = new z[zVarArr2.length + zVarArr.length];
        System.arraycopy(zVarArr2, 0, zVarArr3, 0, zVarArr2.length);
        System.arraycopy(zVarArr, 0, zVarArr3, zVarArr2.length, zVarArr.length);
        this.f43816d = zVarArr3;
    }

    public x(String str, byte[] bArr, z[] zVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, zVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public x(String str, byte[] bArr, z[] zVarArr, BarcodeFormat barcodeFormat, long j7) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, zVarArr, barcodeFormat, j7);
    }

    public x(String str, byte[] bArr, int i7, z[] zVarArr, BarcodeFormat barcodeFormat, long j7) {
        this.f43819g = false;
        this.f43813a = str;
        this.f43814b = bArr;
        this.f43815c = i7;
        this.f43816d = zVarArr;
        this.f43817e = barcodeFormat;
        this.f43818f = j7;
        this.f43821i = 1.0f;
        this.f43820h = false;
    }

    public void a() {
        this.f43816d = new z[0];
    }

    protected x(Parcel parcel) {
        this.f43819g = false;
        this.f43813a = parcel.readString();
        this.f43814b = parcel.createByteArray();
        this.f43815c = parcel.readInt();
        this.f43816d = (z[]) parcel.createTypedArray(z.CREATOR);
        this.f43817e = (BarcodeFormat) parcel.readParcelable(x.class.getClassLoader());
        this.f43818f = parcel.readLong();
        this.f43819g = parcel.readInt() == 1;
        this.f43820h = parcel.readInt() == 1;
        this.f43821i = parcel.readFloat();
        this.f43822j = parcel.readInt();
        if (this.f43823k == null) {
            this.f43823k = new ArrayList();
        }
        parcel.readList(this.f43823k, x.class.getClassLoader());
    }
}
