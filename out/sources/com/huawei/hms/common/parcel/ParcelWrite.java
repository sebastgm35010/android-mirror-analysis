package com.huawei.hms.common.parcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.core.internal.view.SupportMenu;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ParcelWrite {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f43088a = 65262;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Parcel f43089b;

    public ParcelWrite(Parcel parcel) {
        this.f43089b = parcel;
    }

    private int a(int i7) {
        this.f43089b.writeInt(i7 | SupportMenu.CATEGORY_MASK);
        this.f43089b.writeInt(0);
        return this.f43089b.dataPosition();
    }

    private void b(int i7) {
        int iDataPosition = this.f43089b.dataPosition();
        this.f43089b.setDataPosition(i7 - 4);
        this.f43089b.writeInt(iDataPosition - i7);
        this.f43089b.setDataPosition(iDataPosition);
    }

    public int beginObjectHeader() {
        return a(f43088a);
    }

    public void finishObjectHeader(int i7) {
        b(i7);
    }

    public void writeBigDecimal(int i7, BigDecimal bigDecimal, boolean z6) {
        if (bigDecimal == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            this.f43089b.writeInt(bigDecimal.scale());
            b(iA);
        }
    }

    public void writeBigDecimalArray(int i7, BigDecimal[] bigDecimalArr, boolean z6) {
        if (bigDecimalArr == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int length = bigDecimalArr.length;
        this.f43089b.writeInt(length);
        for (int i8 = 0; i8 < length; i8++) {
            this.f43089b.writeByteArray(bigDecimalArr[i8].unscaledValue().toByteArray());
            this.f43089b.writeInt(bigDecimalArr[i8].scale());
        }
        b(iA);
    }

    public void writeBigInteger(int i7, BigInteger bigInteger, boolean z6) {
        if (bigInteger == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeByteArray(bigInteger.toByteArray());
            b(iA);
        }
    }

    public void writeBigIntegerArray(int i7, BigInteger[] bigIntegerArr, boolean z6) {
        if (bigIntegerArr == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        this.f43089b.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            this.f43089b.writeByteArray(bigInteger.toByteArray());
        }
        b(iA);
    }

    public void writeBoolean(int i7, boolean z6) {
        a(i7, 4);
        this.f43089b.writeInt(z6 ? 1 : 0);
    }

    public void writeBooleanArray(int i7, boolean[] zArr, boolean z6) {
        if (zArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeBooleanArray(zArr);
            b(iA);
        }
    }

    public void writeBooleanList(int i7, List<Boolean> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = list.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(list.get(i8).booleanValue() ? 1 : 0);
        }
        b(iA);
    }

    public void writeBooleanObject(int i7, Boolean bool) {
        writeBooleanObject(i7, bool, false);
    }

    public void writeBundle(int i7, Bundle bundle, boolean z6) {
        if (bundle == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeBundle(bundle);
            b(iA);
        }
    }

    public void writeByte(int i7, byte b7) {
        a(i7, 4);
        this.f43089b.writeInt(b7);
    }

    public void writeByteArray(int i7, byte[] bArr, boolean z6) {
        if (bArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeByteArray(bArr);
            b(iA);
        }
    }

    public void writeByteArrayArray(int i7, byte[][] bArr, boolean z6) {
        if (bArr == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        this.f43089b.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            this.f43089b.writeByteArray(bArr2);
        }
        b(iA);
    }

    public void writeByteArraySparseArray(int i7, SparseArray<byte[]> sparseArray, boolean z6) {
        if (sparseArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseArray.keyAt(i8));
            this.f43089b.writeByteArray(sparseArray.valueAt(i8));
        }
        b(iA);
    }

    public void writeChar(int i7, char c7) {
        a(i7, 4);
        this.f43089b.writeInt(c7);
    }

    public void writeCharArray(int i7, char[] cArr, boolean z6) {
        if (cArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeCharArray(cArr);
            b(iA);
        }
    }

    public void writeDouble(int i7, double d7) {
        a(i7, 8);
        this.f43089b.writeDouble(d7);
    }

    public void writeDoubleArray(int i7, double[] dArr, boolean z6) {
        if (dArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeDoubleArray(dArr);
            b(iA);
        }
    }

    public void writeDoubleList(int i7, List<Double> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = list.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeDouble(list.get(i8).doubleValue());
        }
        b(iA);
    }

    public void writeDoubleObject(int i7, Double d7, boolean z6) {
        if (d7 != null) {
            a(i7, 8);
            this.f43089b.writeDouble(d7.doubleValue());
        } else if (z6) {
            a(i7, 0);
        }
    }

    public void writeDoubleSparseArray(int i7, SparseArray<Double> sparseArray, boolean z6) {
        if (sparseArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseArray.keyAt(i8));
            this.f43089b.writeDouble(sparseArray.valueAt(i8).doubleValue());
        }
        b(iA);
    }

    public void writeFloat(int i7, float f7) {
        a(i7, 4);
        this.f43089b.writeFloat(f7);
    }

    public void writeFloatArray(int i7, float[] fArr, boolean z6) {
        if (fArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeFloatArray(fArr);
            b(iA);
        }
    }

    public void writeFloatList(int i7, List<Float> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = list.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeFloat(list.get(i8).floatValue());
        }
        b(iA);
    }

    public void writeFloatObject(int i7, Float f7, boolean z6) {
        if (f7 != null) {
            a(i7, 4);
            this.f43089b.writeFloat(f7.floatValue());
        } else if (z6) {
            a(i7, 0);
        }
    }

    public void writeFloatSparseArray(int i7, SparseArray<Float> sparseArray, boolean z6) {
        if (sparseArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseArray.keyAt(i8));
            this.f43089b.writeFloat(sparseArray.valueAt(i8).floatValue());
        }
        b(iA);
    }

    public void writeIBinder(int i7, IBinder iBinder, boolean z6) {
        if (iBinder == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeStrongBinder(iBinder);
            b(iA);
        }
    }

    public void writeIBinderArray(int i7, IBinder[] iBinderArr, boolean z6) {
        if (iBinderArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeBinderArray(iBinderArr);
            b(iA);
        }
    }

    public void writeIBinderList(int i7, List<IBinder> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeBinderList(list);
            b(iA);
        }
    }

    public void writeIBinderSparseArray(int i7, SparseArray<IBinder> sparseArray, boolean z6) {
        if (sparseArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseArray.keyAt(i8));
            this.f43089b.writeStrongBinder(sparseArray.valueAt(i8));
        }
        b(iA);
    }

    public void writeInt(int i7, int i8) {
        a(i7, 4);
        this.f43089b.writeInt(i8);
    }

    public void writeIntArray(int i7, int[] iArr, boolean z6) {
        if (iArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeIntArray(iArr);
            b(iA);
        }
    }

    public void writeIntegerList(int i7, List<Integer> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = list.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(list.get(i8).intValue());
        }
        b(iA);
    }

    public void writeIntegerObject(int i7, Integer num, boolean z6) {
        if (num != null) {
            a(i7, 4);
            this.f43089b.writeInt(num.intValue());
        } else if (z6) {
            a(i7, 0);
        }
    }

    public void writeList(int i7, List list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeList(list);
            b(iA);
        }
    }

    public void writeLong(int i7, long j7) {
        a(i7, 8);
        this.f43089b.writeLong(j7);
    }

    public void writeLongArray(int i7, long[] jArr, boolean z6) {
        if (jArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeLongArray(jArr);
            b(iA);
        }
    }

    public void writeLongList(int i7, List<Long> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = list.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeLong(list.get(i8).longValue());
        }
        b(iA);
    }

    public void writeLongObject(int i7, Long l6, boolean z6) {
        if (l6 != null) {
            a(i7, 8);
            this.f43089b.writeLong(l6.longValue());
        } else if (z6) {
            a(i7, 0);
        }
    }

    public void writeParcel(int i7, Parcel parcel, boolean z6) {
        if (parcel == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.appendFrom(parcel, 0, parcel.dataSize());
            b(iA);
        }
    }

    public void writeParcelArray(int i7, Parcel[] parcelArr, boolean z6) {
        if (parcelArr == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        this.f43089b.writeInt(parcelArr.length);
        for (Parcel parcel : parcelArr) {
            if (parcel != null) {
                this.f43089b.writeInt(parcel.dataSize());
                this.f43089b.appendFrom(parcel, 0, parcel.dataSize());
            } else {
                this.f43089b.writeInt(0);
            }
        }
        b(iA);
    }

    public void writeParcelList(int i7, List<Parcel> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = list.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            Parcel parcel = list.get(i8);
            if (parcel != null) {
                this.f43089b.writeInt(parcel.dataSize());
                this.f43089b.appendFrom(parcel, 0, parcel.dataSize());
            } else {
                this.f43089b.writeInt(0);
            }
        }
        b(iA);
    }

    public void writeParcelSparseArray(int i7, SparseArray<Parcel> sparseArray, boolean z6) {
        if (sparseArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseArray.keyAt(i8));
            Parcel parcelValueAt = sparseArray.valueAt(i8);
            if (parcelValueAt != null) {
                this.f43089b.writeInt(parcelValueAt.dataSize());
                this.f43089b.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            } else {
                this.f43089b.writeInt(0);
            }
        }
        b(iA);
    }

    public void writeParcelable(int i7, Parcelable parcelable, int i8, boolean z6) {
        if (parcelable == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            parcelable.writeToParcel(this.f43089b, i8);
            b(iA);
        }
    }

    public void writeShort(int i7, short s6) {
        a(i7, 4);
        this.f43089b.writeInt(s6);
    }

    public void writeSparseBooleanArray(int i7, SparseBooleanArray sparseBooleanArray, boolean z6) {
        if (sparseBooleanArray == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeSparseBooleanArray(sparseBooleanArray);
            b(iA);
        }
    }

    public void writeSparseIntArray(int i7, SparseIntArray sparseIntArray, boolean z6) {
        if (sparseIntArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseIntArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseIntArray.keyAt(i8));
            this.f43089b.writeInt(sparseIntArray.valueAt(i8));
        }
        b(iA);
    }

    public void writeSparseLongArray(int i7, SparseLongArray sparseLongArray, boolean z6) {
        if (sparseLongArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseLongArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseLongArray.keyAt(i8));
            this.f43089b.writeLong(sparseLongArray.valueAt(i8));
        }
        b(iA);
    }

    public void writeString(int i7, String str, boolean z6) {
        if (str == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeString(str);
            b(iA);
        }
    }

    public void writeStringArray(int i7, String[] strArr, boolean z6) {
        if (strArr == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeStringArray(strArr);
            b(iA);
        }
    }

    public void writeStringList(int i7, List<String> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
            }
        } else {
            int iA = a(i7);
            this.f43089b.writeStringList(list);
            b(iA);
        }
    }

    public void writeStringSparseArray(int i7, SparseArray<String> sparseArray, boolean z6) {
        if (sparseArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseArray.keyAt(i8));
            this.f43089b.writeString(sparseArray.valueAt(i8));
        }
        b(iA);
    }

    public <T extends Parcelable> void writeTypedArray(int i7, T[] tArr, int i8, boolean z6) {
        if (tArr == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        this.f43089b.writeInt(tArr.length);
        for (T t6 : tArr) {
            if (t6 == null) {
                this.f43089b.writeInt(0);
            } else {
                a(t6, i8);
            }
        }
        b(iA);
    }

    public <T extends Parcelable> void writeTypedList(int i7, List<T> list, boolean z6) {
        if (list == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = list.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            T t6 = list.get(i8);
            if (t6 == null) {
                this.f43089b.writeInt(0);
            } else {
                a(t6, 0);
            }
        }
        b(iA);
    }

    public <T extends Parcelable> void writeTypedSparseArray(int i7, SparseArray<T> sparseArray, boolean z6) {
        if (sparseArray == null) {
            if (z6) {
                a(i7, 0);
                return;
            }
            return;
        }
        int iA = a(i7);
        int size = sparseArray.size();
        this.f43089b.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            this.f43089b.writeInt(sparseArray.keyAt(i8));
            T tValueAt = sparseArray.valueAt(i8);
            if (tValueAt == null) {
                this.f43089b.writeInt(0);
            } else {
                a(tValueAt, 0);
            }
        }
        b(iA);
    }

    private void a(int i7, int i8) {
        if (i8 < 65535) {
            this.f43089b.writeInt(i7 | (i8 << 16));
        } else {
            this.f43089b.writeInt(i7 | SupportMenu.CATEGORY_MASK);
            this.f43089b.writeInt(i8);
        }
    }

    public void writeBooleanObject(int i7, Boolean bool, boolean z6) {
        if (bool != null) {
            a(i7, 4);
            this.f43089b.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z6) {
            a(i7, 0);
        }
    }

    private <T extends Parcelable> void a(T t6, int i7) {
        int iDataPosition = this.f43089b.dataPosition();
        this.f43089b.writeInt(1);
        int iDataPosition2 = this.f43089b.dataPosition();
        t6.writeToParcel(this.f43089b, i7);
        int iDataPosition3 = this.f43089b.dataPosition();
        this.f43089b.setDataPosition(iDataPosition);
        this.f43089b.writeInt(iDataPosition3 - iDataPosition2);
        this.f43089b.setDataPosition(iDataPosition3);
    }
}
