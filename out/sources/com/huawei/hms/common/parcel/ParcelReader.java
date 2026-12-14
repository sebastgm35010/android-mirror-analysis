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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ParcelReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f43082b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f43083c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f43084d = 65262;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap<Integer, Integer[]> f43085a = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Parcel f43086e;

    public class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            super(str);
        }
    }

    public ParcelReader(Parcel parcel) {
        this.f43086e = parcel;
        a();
    }

    private int a(int i7) {
        Integer[] numArr = this.f43085a.get(Integer.valueOf(i7));
        if (numArr == null) {
            throw new ParseException("Field is null:".concat(String.valueOf(numArr)), this.f43086e);
        }
        this.f43086e.setDataPosition(numArr[0].intValue());
        return numArr[1].intValue();
    }

    private int b(int i7, int i8) {
        Integer[] numArr = this.f43085a.get(Integer.valueOf(i7));
        if (numArr == null) {
            throw new ParseException("Field is null:".concat(String.valueOf(numArr)), this.f43086e);
        }
        this.f43086e.setDataPosition(numArr[0].intValue());
        a(i7, i8);
        return i8;
    }

    public BigDecimal createBigDecimal(int i7, BigDecimal bigDecimal) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bigDecimal;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        byte[] bArrCreateByteArray = this.f43086e.createByteArray();
        int i8 = this.f43086e.readInt();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i8);
    }

    public BigDecimal[] createBigDecimalArray(int i7, BigDecimal[] bigDecimalArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bigDecimalArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        BigDecimal[] bigDecimalArr2 = new BigDecimal[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            byte[] bArrCreateByteArray = this.f43086e.createByteArray();
            bigDecimalArr2[i9] = new BigDecimal(new BigInteger(bArrCreateByteArray), this.f43086e.readInt());
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return bigDecimalArr2;
    }

    public BigInteger createBigInteger(int i7, BigInteger bigInteger) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bigInteger;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        byte[] bArrCreateByteArray = this.f43086e.createByteArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return new BigInteger(bArrCreateByteArray);
    }

    public BigInteger[] createBigIntegerArray(int i7, BigInteger[] bigIntegerArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bigIntegerArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        BigInteger[] bigIntegerArr2 = new BigInteger[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            bigIntegerArr2[i9] = new BigInteger(this.f43086e.createByteArray());
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return bigIntegerArr2;
    }

    public boolean[] createBooleanArray(int i7, boolean[] zArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return zArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        boolean[] zArrCreateBooleanArray = this.f43086e.createBooleanArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return zArrCreateBooleanArray;
    }

    public ArrayList<Boolean> createBooleanList(int i7, ArrayList<Boolean> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<Boolean> arrayList2 = new ArrayList<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList2.add(Boolean.valueOf(this.f43086e.readInt() != 0));
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayList2;
    }

    public byte[] createByteArray(int i7, byte[] bArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        byte[] bArrCreateByteArray = this.f43086e.createByteArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return bArrCreateByteArray;
    }

    public byte[][] createByteArrayArray(int i7, byte[][] bArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        byte[][] bArr2 = new byte[i8][];
        for (int i9 = 0; i9 < i8; i9++) {
            bArr2[i9] = this.f43086e.createByteArray();
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return bArr2;
    }

    public SparseArray<byte[]> createByteArraySparseArray(int i7, SparseArray<byte[]> sparseArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        SparseArray<byte[]> sparseArray2 = new SparseArray<>(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            sparseArray2.append(this.f43086e.readInt(), this.f43086e.createByteArray());
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseArray2;
    }

    public char[] createCharArray(int i7, char[] cArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return cArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        char[] cArrCreateCharArray = this.f43086e.createCharArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return cArrCreateCharArray;
    }

    public double[] createDoubleArray(int i7, double[] dArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return dArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        double[] dArrCreateDoubleArray = this.f43086e.createDoubleArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return dArrCreateDoubleArray;
    }

    public ArrayList<Double> createDoubleList(int i7, ArrayList<Double> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<Double> arrayList2 = new ArrayList<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList2.add(Double.valueOf(this.f43086e.readDouble()));
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayList2;
    }

    public SparseArray<Double> createDoubleSparseArray(int i7, SparseArray<Double> sparseArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        SparseArray<Double> sparseArray2 = new SparseArray<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            sparseArray2.append(this.f43086e.readInt(), Double.valueOf(this.f43086e.readDouble()));
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseArray2;
    }

    public float[] createFloatArray(int i7, float[] fArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return fArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        float[] fArrCreateFloatArray = this.f43086e.createFloatArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return fArrCreateFloatArray;
    }

    public ArrayList<Float> createFloatList(int i7, ArrayList<Float> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<Float> arrayList2 = new ArrayList<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList2.add(Float.valueOf(this.f43086e.readFloat()));
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayList2;
    }

    public SparseArray<Float> createFloatSparseArray(int i7, SparseArray<Float> sparseArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        SparseArray<Float> sparseArray2 = new SparseArray<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            sparseArray2.append(this.f43086e.readInt(), Float.valueOf(this.f43086e.readFloat()));
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseArray2;
    }

    public IBinder[] createIBinderArray(int i7, IBinder[] iBinderArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return iBinderArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        IBinder[] iBinderArrCreateBinderArray = this.f43086e.createBinderArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return iBinderArrCreateBinderArray;
    }

    public ArrayList<IBinder> createIBinderList(int i7, ArrayList<IBinder> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<IBinder> arrayListCreateBinderArrayList = this.f43086e.createBinderArrayList();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayListCreateBinderArrayList;
    }

    public SparseArray<IBinder> createIBinderSparseArray(int i7, SparseArray<IBinder> sparseArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        SparseArray<IBinder> sparseArray2 = new SparseArray<>(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            sparseArray2.append(this.f43086e.readInt(), this.f43086e.readStrongBinder());
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseArray2;
    }

    public int[] createIntArray(int i7, int[] iArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return iArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int[] iArrCreateIntArray = this.f43086e.createIntArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return iArrCreateIntArray;
    }

    public ArrayList<Integer> createIntegerList(int i7, ArrayList<Integer> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList2.add(Integer.valueOf(this.f43086e.readInt()));
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayList2;
    }

    public long[] createLongArray(int i7, long[] jArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return jArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        long[] jArrCreateLongArray = this.f43086e.createLongArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return jArrCreateLongArray;
    }

    public ArrayList<Long> createLongList(int i7, ArrayList<Long> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<Long> arrayList2 = new ArrayList<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList2.add(Long.valueOf(this.f43086e.readLong()));
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayList2;
    }

    public Parcel createParcel(int i7, Parcel parcel) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return parcel;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(this.f43086e, iDataPosition, iA);
        this.f43086e.setDataPosition(iDataPosition + iA);
        return parcelObtain;
    }

    public Parcel[] createParcelArray(int i7, Parcel[] parcelArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return parcelArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        Parcel[] parcelArr2 = new Parcel[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f43086e.readInt();
            if (i10 != 0) {
                int iDataPosition2 = this.f43086e.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(this.f43086e, iDataPosition2, i10);
                parcelArr2[i9] = parcelObtain;
                this.f43086e.setDataPosition(iDataPosition2 + i10);
            } else {
                parcelArr2[i9] = null;
            }
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return parcelArr2;
    }

    public ArrayList<Parcel> createParcelList(int i7, ArrayList<Parcel> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        ArrayList<Parcel> arrayList2 = new ArrayList<>();
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f43086e.readInt();
            if (i10 != 0) {
                int iDataPosition2 = this.f43086e.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(this.f43086e, iDataPosition2, i10);
                arrayList2.add(parcelObtain);
                this.f43086e.setDataPosition(iDataPosition2 + i10);
            } else {
                arrayList2.add(null);
            }
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayList2;
    }

    public SparseArray<Parcel> createParcelSparseArray(int i7, SparseArray<Parcel> sparseArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        SparseArray<Parcel> sparseArray2 = new SparseArray<>();
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f43086e.readInt();
            int i11 = this.f43086e.readInt();
            if (i11 != 0) {
                int iDataPosition2 = this.f43086e.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(this.f43086e, iDataPosition2, i11);
                sparseArray2.append(i10, parcelObtain);
                this.f43086e.setDataPosition(iDataPosition2 + i11);
            } else {
                sparseArray2.append(i10, null);
            }
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseArray2;
    }

    public SparseBooleanArray createSparseBooleanArray(int i7, SparseBooleanArray sparseBooleanArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseBooleanArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        SparseBooleanArray sparseBooleanArray2 = this.f43086e.readSparseBooleanArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseBooleanArray2;
    }

    public SparseIntArray createSparseIntArray(int i7, SparseIntArray sparseIntArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseIntArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            sparseIntArray2.append(this.f43086e.readInt(), this.f43086e.readInt());
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseIntArray2;
    }

    public SparseLongArray createSparseLongArray(int i7, SparseLongArray sparseLongArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseLongArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        SparseLongArray sparseLongArray2 = new SparseLongArray();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            sparseLongArray2.append(this.f43086e.readInt(), this.f43086e.readLong());
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseLongArray2;
    }

    public String createString(int i7, String str) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return str;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        String string = this.f43086e.readString();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return string;
    }

    public String[] createStringArray(int i7, String[] strArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return strArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        String[] strArrCreateStringArray = this.f43086e.createStringArray();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return strArrCreateStringArray;
    }

    public ArrayList<String> createStringList(int i7, ArrayList<String> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<String> arrayListCreateStringArrayList = this.f43086e.createStringArrayList();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayListCreateStringArrayList;
    }

    public SparseArray<String> createStringSparseArray(int i7, SparseArray<String> sparseArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        SparseArray<String> sparseArray2 = new SparseArray<>();
        int i8 = this.f43086e.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            sparseArray2.append(this.f43086e.readInt(), this.f43086e.readString());
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseArray2;
    }

    public <T> T[] createTypedArray(int i7, Parcelable.Creator<T> creator, T[] tArr) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return tArr;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        T[] tArr2 = (T[]) this.f43086e.createTypedArray(creator);
        this.f43086e.setDataPosition(iDataPosition + iA);
        return tArr2;
    }

    public <T> ArrayList<T> createTypedList(int i7, Parcelable.Creator<T> creator, ArrayList<T> arrayList) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return arrayList;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        ArrayList<T> arrayListCreateTypedArrayList = this.f43086e.createTypedArrayList(creator);
        this.f43086e.setDataPosition(iDataPosition + iA);
        return arrayListCreateTypedArrayList;
    }

    public <T> SparseArray<T> createTypedSparseArray(int i7, Parcelable.Creator<T> creator, SparseArray<T> sparseArray) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return sparseArray;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i8 = this.f43086e.readInt();
        SparseArray<T> sparseArray2 = new SparseArray<>();
        for (int i9 = 0; i9 < i8; i9++) {
            sparseArray2.append(this.f43086e.readInt(), this.f43086e.readInt() != 0 ? creator.createFromParcel(this.f43086e) : null);
        }
        this.f43086e.setDataPosition(iDataPosition + iA);
        return sparseArray2;
    }

    public boolean readBoolean(int i7, boolean z6) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return z6;
        }
        b(i7, 4);
        return this.f43086e.readInt() != 0;
    }

    public Boolean readBooleanObject(int i7, Boolean bool) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bool;
        }
        if (a(i7) == 0) {
            return null;
        }
        a(i7, 4);
        int i8 = this.f43086e.readInt();
        if (i8 == 0) {
            return Boolean.FALSE;
        }
        if (i8 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public Bundle readBundle(int i7, Bundle bundle) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return bundle;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        Bundle bundle2 = this.f43086e.readBundle();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return bundle2;
    }

    public byte readByte(int i7, byte b7) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return b7;
        }
        b(i7, 4);
        return (byte) this.f43086e.readInt();
    }

    public char readChar(int i7, char c7) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return c7;
        }
        b(i7, 4);
        return (char) this.f43086e.readInt();
    }

    public double readDouble(int i7, double d7) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return d7;
        }
        b(i7, 8);
        return this.f43086e.readDouble();
    }

    public Double readDoubleObject(int i7, Double d7) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return d7;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        a(iA, 8);
        return Double.valueOf(this.f43086e.readDouble());
    }

    public float readFloat(int i7, float f7) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return f7;
        }
        b(i7, 4);
        return this.f43086e.readFloat();
    }

    public Float readFloatObject(int i7, Float f7) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return f7;
        }
        if (a(i7) == 0) {
            return null;
        }
        a(i7, 4);
        return Float.valueOf(this.f43086e.readFloat());
    }

    public IBinder readIBinder(int i7, IBinder iBinder) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return iBinder;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        IBinder strongBinder = this.f43086e.readStrongBinder();
        this.f43086e.setDataPosition(iDataPosition + iA);
        return strongBinder;
    }

    public int readInt(int i7, int i8) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return i8;
        }
        b(i7, 4);
        return this.f43086e.readInt();
    }

    public Integer readIntegerObject(int i7, Integer num) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return num;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        a(iA, 4);
        return Integer.valueOf(this.f43086e.readInt());
    }

    public void readList(int i7, List list, ClassLoader classLoader) {
        if (this.f43085a.containsKey(Integer.valueOf(i7))) {
            int iA = a(i7);
            int iDataPosition = this.f43086e.dataPosition();
            if (iA != 0) {
                this.f43086e.readList(list, classLoader);
                this.f43086e.setDataPosition(iDataPosition + iA);
            }
        }
    }

    public long readLong(int i7, long j7) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return j7;
        }
        b(i7, 8);
        return this.f43086e.readLong();
    }

    public Long readLongObject(int i7, Long l6) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return l6;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        a(iA, 8);
        return Long.valueOf(this.f43086e.readLong());
    }

    public <T extends Parcelable> T readParcelable(int i7, Parcelable.Creator<T> creator, T t6) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return t6;
        }
        int iA = a(i7);
        if (iA == 0) {
            return null;
        }
        int iDataPosition = this.f43086e.dataPosition();
        T tCreateFromParcel = creator.createFromParcel(this.f43086e);
        this.f43086e.setDataPosition(iDataPosition + iA);
        return tCreateFromParcel;
    }

    public short readShort(int i7, short s6) {
        if (!this.f43085a.containsKey(Integer.valueOf(i7))) {
            return s6;
        }
        b(i7, 4);
        return (short) this.f43086e.readInt();
    }

    private void a() {
        int i7 = this.f43086e.readInt();
        int i8 = i7 & 65535;
        int i9 = (i7 & SupportMenu.CATEGORY_MASK) != -65536 ? (i7 >> 16) & 65535 : this.f43086e.readInt();
        if (i8 != f43084d) {
            throw new ParseException("Parse header error, not 65262. Got 0x".concat(String.valueOf(Integer.toHexString(i8))), this.f43086e);
        }
        int iDataPosition = this.f43086e.dataPosition();
        int i10 = i9 + iDataPosition;
        if (i10 < iDataPosition || i10 > this.f43086e.dataSize()) {
            throw new ParseException("invalid size, start=" + iDataPosition + " end=" + i10, this.f43086e);
        }
        while (this.f43086e.dataPosition() < i10) {
            int i11 = this.f43086e.readInt();
            int i12 = i11 & 65535;
            int i13 = (i11 & SupportMenu.CATEGORY_MASK) != -65536 ? (i11 >> 16) & 65535 : this.f43086e.readInt();
            int iDataPosition2 = this.f43086e.dataPosition();
            this.f43085a.put(Integer.valueOf(i12), new Integer[]{Integer.valueOf(iDataPosition2), Integer.valueOf(i13)});
            this.f43086e.setDataPosition(iDataPosition2 + i13);
        }
        if (this.f43086e.dataPosition() != i10) {
            throw new ParseException("the dataPosition is not".concat(String.valueOf(i10)), this.f43086e);
        }
    }

    private void a(int i7, int i8) {
        Integer[] numArr = this.f43085a.get(Integer.valueOf(i7));
        if (numArr == null) {
            throw new ParseException("Field is null:".concat(String.valueOf(numArr)), this.f43086e);
        }
        int iIntValue = numArr[1].intValue();
        if (iIntValue == i8) {
            return;
        }
        throw new ParseException("the field size is not " + i8 + " got " + iIntValue + " (0x" + Integer.toHexString(iIntValue) + ")", this.f43086e);
    }
}
