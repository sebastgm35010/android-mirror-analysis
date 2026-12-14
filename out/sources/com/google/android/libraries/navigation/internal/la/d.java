package com.google.android.libraries.navigation.internal.la;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.internal.view.SupportMenu;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static int a(Parcel parcel) {
        return b(parcel, 20293);
    }

    public static int b(Parcel parcel, int i7) {
        parcel.writeInt(i7 | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void c(Parcel parcel, int i7) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i7 - 4);
        parcel.writeInt(iDataPosition - i7);
        parcel.setDataPosition(iDataPosition);
    }

    public static void d(Parcel parcel, int i7, boolean z6) {
        w(parcel, i7, 4);
        parcel.writeInt(z6 ? 1 : 0);
    }

    public static void e(Parcel parcel, int i7, byte b7) {
        w(parcel, i7, 4);
        parcel.writeInt(b7);
    }

    public static void f(Parcel parcel, int i7, double d7) {
        w(parcel, i7, 8);
        parcel.writeDouble(d7);
    }

    public static void g(Parcel parcel, int i7, float f7) {
        w(parcel, i7, 4);
        parcel.writeFloat(f7);
    }

    public static void h(Parcel parcel, int i7, int i8) {
        w(parcel, i7, 4);
        parcel.writeInt(i8);
    }

    public static void i(Parcel parcel, int i7, long j7) {
        w(parcel, i7, 8);
        parcel.writeLong(j7);
    }

    public static void j(Parcel parcel, int i7, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeBundle(bundle);
        c(parcel, iB);
    }

    public static void k(Parcel parcel, int i7, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeByteArray(bArr);
        c(parcel, iB);
    }

    public static void l(Parcel parcel, int i7, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        c(parcel, iB);
    }

    public static void m(Parcel parcel, int i7, Float f7) {
        if (f7 == null) {
            return;
        }
        w(parcel, i7, 4);
        parcel.writeFloat(f7.floatValue());
    }

    public static void n(Parcel parcel, int i7, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeStrongBinder(iBinder);
        c(parcel, iB);
    }

    public static void o(Parcel parcel, int i7, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeIntArray(iArr);
        c(parcel, iB);
    }

    public static void p(Parcel parcel, int i7, Integer num) {
        if (num == null) {
            return;
        }
        w(parcel, i7, 4);
        parcel.writeInt(num.intValue());
    }

    public static void q(Parcel parcel, int i7, Parcelable parcelable, int i8) {
        if (parcelable == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcelable.writeToParcel(parcel, i8);
        c(parcel, iB);
    }

    public static void r(Parcel parcel, int i7, String str) {
        if (str == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeString(str);
        c(parcel, iB);
    }

    public static void s(Parcel parcel, int i7, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeStringArray(strArr);
        c(parcel, iB);
    }

    public static void t(Parcel parcel, int i7, List list) {
        if (list == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeStringList(list);
        c(parcel, iB);
    }

    public static void u(Parcel parcel, int i7, Parcelable[] parcelableArr, int i8) {
        if (parcelableArr == null) {
            return;
        }
        int iB = b(parcel, i7);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, parcelable, i8);
            }
        }
        c(parcel, iB);
    }

    public static void v(Parcel parcel, int i7, List list) {
        if (list == null) {
            return;
        }
        int iB = b(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            Parcelable parcelable = (Parcelable) list.get(i8);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, parcelable, 0);
            }
        }
        c(parcel, iB);
    }

    private static void w(Parcel parcel, int i7, int i8) {
        parcel.writeInt(i7 | (i8 << 16));
    }

    private static void x(Parcel parcel, Parcelable parcelable, int i7) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i7);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
