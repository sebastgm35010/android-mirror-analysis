package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {
    private static final ProtobufArrayList<Object> EMPTY_LIST;
    private E[] array;
    private int size;

    static {
        ProtobufArrayList<Object> protobufArrayList = new ProtobufArrayList<>(new Object[0], 0);
        EMPTY_LIST = protobufArrayList;
        protobufArrayList.makeImmutable();
    }

    ProtobufArrayList() {
        this(new Object[10], 0);
    }

    private static <E> E[] createArray(int i7) {
        return (E[]) new Object[i7];
    }

    public static <E> ProtobufArrayList<E> emptyList() {
        return (ProtobufArrayList<E>) EMPTY_LIST;
    }

    private void ensureIndexInRange(int i7) {
        if (i7 < 0 || i7 >= this.size) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
        }
    }

    private String makeOutOfBoundsExceptionMessage(int i7) {
        return "Index:" + i7 + ", Size:" + this.size;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e7) {
        ensureIsMutable();
        int i7 = this.size;
        E[] eArr = this.array;
        if (i7 == eArr.length) {
            this.array = (E[]) Arrays.copyOf(eArr, ((i7 * 3) / 2) + 1);
        }
        E[] eArr2 = this.array;
        int i8 = this.size;
        this.size = i8 + 1;
        eArr2[i8] = e7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        E[] eArr = this.array;
        E e7 = eArr[i7];
        int i8 = this.size;
        if (i7 < i8 - 1) {
            System.arraycopy(eArr, i7 + 1, eArr, i7, (i8 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return e7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E set(int i7, E e7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        E[] eArr = this.array;
        E e8 = eArr[i7];
        eArr[i7] = e7;
        ((AbstractList) this).modCount++;
        return e8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private ProtobufArrayList(E[] eArr, int i7) {
        this.array = eArr;
        this.size = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    public ProtobufArrayList<E> mutableCopyWithCapacity(int i7) {
        if (i7 >= this.size) {
            return new ProtobufArrayList<>(Arrays.copyOf(this.array, i7), this.size);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i7, E e7) {
        int i8;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i8 = this.size)) {
            E[] eArr = this.array;
            if (i8 < eArr.length) {
                System.arraycopy(eArr, i7, eArr, i7 + 1, i8 - i7);
            } else {
                E[] eArr2 = (E[]) createArray(((i8 * 3) / 2) + 1);
                System.arraycopy(this.array, 0, eArr2, 0, i7);
                System.arraycopy(this.array, i7, eArr2, i7 + 1, this.size - i7);
                this.array = eArr2;
            }
            this.array[i7] = e7;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }
}
