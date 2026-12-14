package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
final class LongArrayList extends AbstractProtobufList<Long> implements Internal.LongList, RandomAccess {
    private static final LongArrayList EMPTY_LIST;
    private long[] array;
    private int size;

    static {
        LongArrayList longArrayList = new LongArrayList();
        EMPTY_LIST = longArrayList;
        longArrayList.makeImmutable();
    }

    LongArrayList() {
        this(new long[10], 0);
    }

    public static LongArrayList emptyList() {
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

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        ensureIsMutable();
        collection.getClass();
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i7 = longArrayList.size;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.size;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        long[] jArr = this.array;
        if (i9 > jArr.length) {
            this.array = Arrays.copyOf(jArr, i9);
        }
        System.arraycopy(longArrayList.array, 0, this.array, this.size, longArrayList.size);
        this.size = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public void addLong(long j7) {
        addLong(this.size, j7);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongArrayList)) {
            return super.equals(obj);
        }
        LongArrayList longArrayList = (LongArrayList) obj;
        if (this.size != longArrayList.size) {
            return false;
        }
        long[] jArr = longArrayList.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (this.array[i7] != jArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long getLong(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i7 = 0; i7 < this.size; i7++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(this.array[i7]);
        }
        return iHashLong;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long setLong(int i7, long j7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        long[] jArr = this.array;
        long j8 = jArr[i7];
        jArr[i7] = j7;
        return j8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private LongArrayList(long[] jArr, int i7) {
        this.array = jArr;
        this.size = i7;
    }

    private void addLong(int i7, long j7) {
        int i8;
        ensureIsMutable();
        if (i7 < 0 || i7 > (i8 = this.size)) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
        }
        long[] jArr = this.array;
        if (i8 < jArr.length) {
            System.arraycopy(jArr, i7, jArr, i7 + 1, i8 - i7);
        } else {
            long[] jArr2 = new long[((i8 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            System.arraycopy(this.array, i7, jArr2, i7 + 1, this.size - i7);
            this.array = jArr2;
        }
        this.array[i7] = j7;
        this.size++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i7, Long l6) {
        addLong(i7, l6.longValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i7) {
        return Long.valueOf(getLong(i7));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Long> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new LongArrayList(Arrays.copyOf(this.array, i7), this.size);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        ensureIsMutable();
        for (int i7 = 0; i7 < this.size; i7++) {
            if (obj.equals(Long.valueOf(this.array[i7]))) {
                long[] jArr = this.array;
                System.arraycopy(jArr, i7 + 1, jArr, i7, this.size - i7);
                this.size--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Long set(int i7, Long l6) {
        return Long.valueOf(setLong(i7, l6.longValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Long remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        long[] jArr = this.array;
        long j7 = jArr[i7];
        System.arraycopy(jArr, i7 + 1, jArr, i7, this.size - i7);
        this.size--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j7);
    }
}
