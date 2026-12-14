package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class IntArrayList extends AbstractProtobufList<Integer> implements Internal.IntList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final IntArrayList EMPTY_LIST;
    private int[] array;
    private int size;

    static {
        IntArrayList intArrayList = new IntArrayList(new int[0], 0);
        EMPTY_LIST = intArrayList;
        intArrayList.makeImmutable();
    }

    IntArrayList() {
        this(new int[10], 0);
    }

    public static IntArrayList emptyList() {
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
    public boolean addAll(Collection<? extends Integer> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i7 = intArrayList.size;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.size;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        int[] iArr = this.array;
        if (i9 > iArr.length) {
            this.array = Arrays.copyOf(iArr, i9);
        }
        System.arraycopy(intArrayList.array, 0, this.array, this.size, intArrayList.size);
        this.size = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.IntList
    public void addInt(int i7) {
        ensureIsMutable();
        int i8 = this.size;
        int[] iArr = this.array;
        if (i8 == iArr.length) {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            this.array = iArr2;
        }
        int[] iArr3 = this.array;
        int i9 = this.size;
        this.size = i9 + 1;
        iArr3[i9] = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntArrayList)) {
            return super.equals(obj);
        }
        IntArrayList intArrayList = (IntArrayList) obj;
        if (this.size != intArrayList.size) {
            return false;
        }
        int[] iArr = intArrayList.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (this.array[i7] != iArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.IntList
    public int getInt(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.size; i8++) {
            i7 = (i7 * 31) + this.array[i8];
        }
        return i7;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        ensureIsMutable();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.array;
        System.arraycopy(iArr, i8, iArr, i7, this.size - i8);
        this.size -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.IntList
    public int setInt(int i7, int i8) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        int[] iArr = this.array;
        int i9 = iArr[i7];
        iArr[i7] = i8;
        return i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private IntArrayList(int[] iArr, int i7) {
        this.array = iArr;
        this.size = i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i7) {
        return Integer.valueOf(getInt(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Integer> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new IntArrayList(Arrays.copyOf(this.array, i7), this.size);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        ensureIsMutable();
        for (int i7 = 0; i7 < this.size; i7++) {
            if (obj.equals(Integer.valueOf(this.array[i7]))) {
                int[] iArr = this.array;
                System.arraycopy(iArr, i7 + 1, iArr, i7, (this.size - i7) - 1);
                this.size--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Integer set(int i7, Integer num) {
        return Integer.valueOf(setInt(i7, num.intValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i7, Integer num) {
        addInt(i7, num.intValue());
    }

    private void addInt(int i7, int i8) {
        int i9;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i9 = this.size)) {
            int[] iArr = this.array;
            if (i9 < iArr.length) {
                System.arraycopy(iArr, i7, iArr, i7 + 1, i9 - i7);
            } else {
                int[] iArr2 = new int[((i9 * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, i7);
                System.arraycopy(this.array, i7, iArr2, i7 + 1, this.size - i7);
                this.array = iArr2;
            }
            this.array[i7] = i8;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Integer remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        int[] iArr = this.array;
        int i8 = iArr[i7];
        int i9 = this.size;
        if (i7 < i9 - 1) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, (i9 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i8);
    }
}
