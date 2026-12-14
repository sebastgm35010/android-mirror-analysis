package no.nordicsemi.android.ble.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class Data implements Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f58737b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static char[] f58736f0 = "0123456789ABCDEF".toCharArray();
    public static final Parcelable.Creator<Data> CREATOR = new a();

    @Retention(RetentionPolicy.SOURCE)
    public @interface FloatFormat {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IntFormat {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LongFormat {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ValueFormat {
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Data createFromParcel(Parcel parcel) {
            return new Data(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Data[] newArray(int i7) {
            return new Data[i7];
        }
    }

    public Data(byte[] bArr) {
        this.f58737b = bArr;
    }

    public static int b(int i7) {
        return i7 & 15;
    }

    private static int e(byte b7) {
        return b7 & 255;
    }

    private static int f(byte b7, byte b8) {
        return e(b7) + (e(b8) << 8);
    }

    private static int g(byte b7, byte b8, byte b9, byte b10) {
        return e(b7) + (e(b8) << 8) + (e(b9) << 16) + (e(b10) << 24);
    }

    private static int h(int i7, int i8) {
        int i9 = 1 << (i8 - 1);
        return (i7 & i9) != 0 ? (i9 - (i7 & (i9 - 1))) * (-1) : i7;
    }

    public Integer a(int i7, int i8) {
        if (b(i7) + i8 > d()) {
            return null;
        }
        switch (i7) {
            case 17:
                return Integer.valueOf(e(this.f58737b[i8]));
            case 18:
                byte[] bArr = this.f58737b;
                return Integer.valueOf(f(bArr[i8], bArr[i8 + 1]));
            case 19:
                byte[] bArr2 = this.f58737b;
                return Integer.valueOf(g(bArr2[i8], bArr2[i8 + 1], bArr2[i8 + 2], (byte) 0));
            case 20:
                byte[] bArr3 = this.f58737b;
                return Integer.valueOf(g(bArr3[i8], bArr3[i8 + 1], bArr3[i8 + 2], bArr3[i8 + 3]));
            default:
                switch (i7) {
                    case 33:
                        return Integer.valueOf(h(e(this.f58737b[i8]), 8));
                    case 34:
                        byte[] bArr4 = this.f58737b;
                        return Integer.valueOf(h(f(bArr4[i8], bArr4[i8 + 1]), 16));
                    case 35:
                        byte[] bArr5 = this.f58737b;
                        return Integer.valueOf(h(g(bArr5[i8], bArr5[i8 + 1], bArr5[i8 + 2], (byte) 0), 24));
                    case 36:
                        byte[] bArr6 = this.f58737b;
                        return Integer.valueOf(h(g(bArr6[i8], bArr6[i8 + 1], bArr6[i8 + 2], bArr6[i8 + 3]), 32));
                    default:
                        return null;
                }
        }
    }

    public byte[] c() {
        return this.f58737b;
    }

    public int d() {
        byte[] bArr = this.f58737b;
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        if (d() == 0) {
            return "";
        }
        char[] cArr = new char[(this.f58737b.length * 3) - 1];
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f58737b;
            if (i7 >= bArr.length) {
                return "(0x) " + new String(cArr);
            }
            byte b7 = bArr[i7];
            int i8 = i7 * 3;
            char[] cArr2 = f58736f0;
            cArr[i8] = cArr2[(b7 & 255) >>> 4];
            cArr[i8 + 1] = cArr2[b7 & 15];
            if (i7 != bArr.length - 1) {
                cArr[i8 + 2] = '-';
            }
            i7++;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByteArray(this.f58737b);
    }

    protected Data(Parcel parcel) {
        this.f58737b = parcel.createByteArray();
    }
}
