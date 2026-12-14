package org.apache.mina.util;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: loaded from: classes8.dex */
public class CircularQueue<E> extends AbstractList<E> implements Queue<E>, Serializable {
    private static final int DEFAULT_CAPACITY = 4;
    private static final long serialVersionUID = 3993421269224511264L;
    private int first;
    private boolean full;
    private final int initialCapacity;
    private volatile Object[] items;
    private int last;
    private int mask;
    private int shrinkThreshold;

    public CircularQueue() {
        this(4);
    }

    private void checkIndex(int i7) {
        if (i7 < 0 || i7 >= size()) {
            throw new IndexOutOfBoundsException(String.valueOf(i7));
        }
    }

    private void decreaseSize() {
        this.first = (this.first + 1) & this.mask;
        this.full = false;
    }

    private void expandIfNeeded() {
        if (this.full) {
            int length = this.items.length;
            int i7 = length << 1;
            Object[] objArr = new Object[i7];
            if (this.first < this.last) {
                Object[] objArr2 = this.items;
                int i8 = this.first;
                System.arraycopy(objArr2, i8, objArr, 0, this.last - i8);
            } else {
                Object[] objArr3 = this.items;
                int i9 = this.first;
                System.arraycopy(objArr3, i9, objArr, 0, length - i9);
                System.arraycopy(this.items, 0, objArr, length - this.first, this.last);
            }
            this.first = 0;
            this.last = length;
            this.items = objArr;
            this.mask = i7 - 1;
            int i10 = i7 >>> 3;
            if (i10 > this.initialCapacity) {
                this.shrinkThreshold = i10;
            }
        }
    }

    private int getRealIndex(int i7) {
        return this.mask & (this.first + i7);
    }

    private void increaseSize() {
        int i7 = (this.last + 1) & this.mask;
        this.last = i7;
        this.full = this.first == i7;
    }

    private static int normalizeCapacity(int i7) {
        int i8 = 1;
        while (i8 < i7) {
            i8 <<= 1;
            if (i8 < 0) {
                return 1073741824;
            }
        }
        return i8;
    }

    private void shrinkIfNeeded() {
        int size = size();
        if (size <= this.shrinkThreshold) {
            int length = this.items.length;
            int iNormalizeCapacity = normalizeCapacity(size);
            if (size == iNormalizeCapacity) {
                iNormalizeCapacity <<= 1;
            }
            if (iNormalizeCapacity >= length) {
                return;
            }
            int i7 = this.initialCapacity;
            if (iNormalizeCapacity < i7) {
                if (length == i7) {
                    return;
                } else {
                    iNormalizeCapacity = i7;
                }
            }
            Object[] objArr = new Object[iNormalizeCapacity];
            if (size > 0) {
                if (this.first < this.last) {
                    Object[] objArr2 = this.items;
                    int i8 = this.first;
                    System.arraycopy(objArr2, i8, objArr, 0, this.last - i8);
                } else {
                    Object[] objArr3 = this.items;
                    int i9 = this.first;
                    System.arraycopy(objArr3, i9, objArr, 0, length - i9);
                    System.arraycopy(this.items, 0, objArr, length - this.first, this.last);
                }
            }
            this.first = 0;
            this.last = size;
            this.items = objArr;
            this.mask = iNormalizeCapacity - 1;
            this.shrinkThreshold = 0;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Queue
    public boolean add(E e7) {
        return offer(e7);
    }

    public int capacity() {
        return this.items.length;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (isEmpty()) {
            return;
        }
        Arrays.fill(this.items, (Object) null);
        this.first = 0;
        this.last = 0;
        this.full = false;
        shrinkIfNeeded();
    }

    @Override // java.util.Queue
    public E element() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return peek();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i7) {
        checkIndex(i7);
        return (E) this.items[getRealIndex(i7)];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.first == this.last && !this.full;
    }

    @Override // java.util.Queue
    public boolean offer(E e7) {
        if (e7 == null) {
            throw new IllegalArgumentException("item");
        }
        expandIfNeeded();
        this.items[this.last] = e7;
        increaseSize();
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.items[this.first];
    }

    @Override // java.util.Queue
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        E e7 = (E) this.items[this.first];
        this.items[this.first] = null;
        decreaseSize();
        if (this.first == this.last) {
            this.last = 0;
            this.first = 0;
        }
        shrinkIfNeeded();
        return e7;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i7) {
        if (i7 == 0) {
            return poll();
        }
        checkIndex(i7);
        int realIndex = getRealIndex(i7);
        E e7 = (E) this.items[realIndex];
        int i8 = this.first;
        if (i8 < this.last) {
            Object[] objArr = this.items;
            int i9 = this.first;
            Object[] objArr2 = this.items;
            int i10 = this.first;
            System.arraycopy(objArr, i9, objArr2, i10 + 1, realIndex - i10);
        } else if (realIndex >= i8) {
            Object[] objArr3 = this.items;
            int i11 = this.first;
            Object[] objArr4 = this.items;
            int i12 = this.first;
            System.arraycopy(objArr3, i11, objArr4, i12 + 1, realIndex - i12);
        } else {
            System.arraycopy(this.items, 0, this.items, 1, realIndex);
            this.items[0] = this.items[this.items.length - 1];
            System.arraycopy(this.items, this.first, this.items, this.first + 1, (this.items.length - this.first) - 1);
        }
        this.items[this.first] = null;
        decreaseSize();
        shrinkIfNeeded();
        return e7;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i7, E e7) {
        checkIndex(i7);
        int realIndex = getRealIndex(i7);
        E e8 = (E) this.items[realIndex];
        this.items[realIndex] = e7;
        return e8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        if (this.full) {
            return capacity();
        }
        int i7 = this.last;
        int i8 = this.first;
        return i7 >= i8 ? i7 - i8 : (i7 - i8) + capacity();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return "first=" + this.first + ", last=" + this.last + ", size=" + size() + ", mask = " + this.mask;
    }

    public CircularQueue(int i7) {
        this.first = 0;
        this.last = 0;
        int iNormalizeCapacity = normalizeCapacity(i7);
        this.items = new Object[iNormalizeCapacity];
        this.mask = iNormalizeCapacity - 1;
        this.initialCapacity = iNormalizeCapacity;
        this.shrinkThreshold = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i7, E e7) {
        if (i7 == size()) {
            offer(e7);
            return;
        }
        checkIndex(i7);
        expandIfNeeded();
        int realIndex = getRealIndex(i7);
        int i8 = this.first;
        if (i8 >= this.last && realIndex >= i8) {
            System.arraycopy(this.items, 0, this.items, 1, this.last);
            this.items[0] = this.items[this.items.length - 1];
            System.arraycopy(this.items, realIndex, this.items, realIndex + 1, (this.items.length - realIndex) - 1);
        } else {
            System.arraycopy(this.items, realIndex, this.items, realIndex + 1, this.last - realIndex);
        }
        this.items[realIndex] = e7;
        increaseSize();
    }

    @Override // java.util.Queue
    public E remove() {
        if (!isEmpty()) {
            return poll();
        }
        throw new NoSuchElementException();
    }
}
