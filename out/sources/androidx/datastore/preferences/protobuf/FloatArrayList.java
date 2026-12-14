package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class FloatArrayList extends AbstractProtobufList<Float> implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final FloatArrayList EMPTY_LIST;
    private float[] array;
    private int size;

    static {
        FloatArrayList floatArrayList = new FloatArrayList(new float[0], 0);
        EMPTY_LIST = floatArrayList;
        floatArrayList.makeImmutable();
    }

    FloatArrayList() {
        this(new float[10], 0);
    }

    public static FloatArrayList emptyList() {
        return EMPTY_LIST;
    }

    private void ensureIndexInRange(int i7) {
        if (i7 < 0 || i7 >= this.size) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
        }
    }

    private String makeOutOfBoundsExceptionMessage(int i7) {
        return "Index:" + i7 + ", Size:" + this.size;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i7 = floatArrayList.size;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.size;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        float[] fArr = this.array;
        if (i9 > fArr.length) {
            this.array = Arrays.copyOf(fArr, i9);
        }
        System.arraycopy(floatArrayList.array, 0, this.array, this.size, floatArrayList.size);
        this.size = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.FloatList
    public void addFloat(float f7) {
        ensureIsMutable();
        int i7 = this.size;
        float[] fArr = this.array;
        if (i7 == fArr.length) {
            float[] fArr2 = new float[((i7 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            this.array = fArr2;
        }
        float[] fArr3 = this.array;
        int i8 = this.size;
        this.size = i8 + 1;
        fArr3[i8] = f7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatArrayList)) {
            return super.equals(obj);
        }
        FloatArrayList floatArrayList = (FloatArrayList) obj;
        if (this.size != floatArrayList.size) {
            return false;
        }
        float[] fArr = floatArrayList.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (Float.floatToIntBits(this.array[i7]) != Float.floatToIntBits(fArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.FloatList
    public float getFloat(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i7 = 0; i7 < this.size; i7++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.array[i7]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        ensureIsMutable();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.array;
        System.arraycopy(fArr, i8, fArr, i7, this.size - i8);
        this.size -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.FloatList
    public float setFloat(int i7, float f7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        float[] fArr = this.array;
        float f8 = fArr[i7];
        fArr[i7] = f7;
        return f8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private FloatArrayList(float[] fArr, int i7) {
        this.array = fArr;
        this.size = i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int i7) {
        return Float.valueOf(getFloat(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Float> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new FloatArrayList(Arrays.copyOf(this.array, i7), this.size);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        ensureIsMutable();
        for (int i7 = 0; i7 < this.size; i7++) {
            if (obj.equals(Float.valueOf(this.array[i7]))) {
                float[] fArr = this.array;
                System.arraycopy(fArr, i7 + 1, fArr, i7, (this.size - i7) - 1);
                this.size--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Float set(int i7, Float f7) {
        return Float.valueOf(setFloat(i7, f7.floatValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Float f7) {
        addFloat(f7.floatValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i7, Float f7) {
        addFloat(i7, f7.floatValue());
    }

    private void addFloat(int i7, float f7) {
        int i8;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i8 = this.size)) {
            float[] fArr = this.array;
            if (i8 < fArr.length) {
                System.arraycopy(fArr, i7, fArr, i7 + 1, i8 - i7);
            } else {
                float[] fArr2 = new float[((i8 * 3) / 2) + 1];
                System.arraycopy(fArr, 0, fArr2, 0, i7);
                System.arraycopy(this.array, i7, fArr2, i7 + 1, this.size - i7);
                this.array = fArr2;
            }
            this.array[i7] = f7;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Float remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        float[] fArr = this.array;
        float f7 = fArr[i7];
        int i8 = this.size;
        if (i7 < i8 - 1) {
            System.arraycopy(fArr, i7 + 1, fArr, i7, (i8 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f7);
    }
}
