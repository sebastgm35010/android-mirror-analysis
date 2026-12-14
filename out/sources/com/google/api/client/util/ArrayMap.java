package com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class ArrayMap<K, V> extends AbstractMap<K, V> implements Cloneable {
    private Object[] data;
    int size;

    final class Entry implements Map.Entry<K, V> {
        private int index;

        Entry(int i7) {
            this.index = i7;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Objects.equal(getKey(), entry.getKey()) && Objects.equal(getValue(), entry.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) ArrayMap.this.getKey(this.index);
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return (V) ArrayMap.this.getValue(this.index);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return getKey().hashCode() ^ getValue().hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v6) {
            return (V) ArrayMap.this.set(this.index, v6);
        }
    }

    final class EntryIterator implements Iterator<Map.Entry<K, V>> {
        private int nextIndex;
        private boolean removed;

        EntryIterator() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextIndex < ArrayMap.this.size;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i7 = this.nextIndex - 1;
            if (this.removed || i7 < 0) {
                throw new IllegalArgumentException();
            }
            ArrayMap.this.remove(i7);
            this.removed = true;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            int i7 = this.nextIndex;
            ArrayMap arrayMap = ArrayMap.this;
            if (i7 == arrayMap.size) {
                throw new NoSuchElementException();
            }
            this.nextIndex = i7 + 1;
            return new Entry(i7);
        }
    }

    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ArrayMap.this.size;
        }
    }

    public static <K, V> ArrayMap<K, V> create() {
        return new ArrayMap<>();
    }

    private int getDataIndexOfKey(Object obj) {
        int i7 = this.size << 1;
        Object[] objArr = this.data;
        for (int i8 = 0; i8 < i7; i8 += 2) {
            Object obj2 = objArr[i8];
            if (obj == null) {
                if (obj2 == null) {
                    return i8;
                }
            } else {
                if (obj.equals(obj2)) {
                    return i8;
                }
            }
        }
        return -2;
    }

    public static <K, V> ArrayMap<K, V> of(Object... objArr) {
        ArrayMap<K, V> arrayMapCreate = create(1);
        int length = objArr.length;
        if (1 != length % 2) {
            arrayMapCreate.size = objArr.length / 2;
            Object[] objArr2 = new Object[length];
            ((ArrayMap) arrayMapCreate).data = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, length);
            return arrayMapCreate;
        }
        String strValueOf = String.valueOf(objArr[length - 1]);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 28);
        sb.append("missing value for last key: ");
        sb.append(strValueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    private V removeFromDataIndexOfKey(int i7) {
        int i8 = this.size << 1;
        if (i7 < 0 || i7 >= i8) {
            return null;
        }
        V vValueAtDataIndex = valueAtDataIndex(i7 + 1);
        Object[] objArr = this.data;
        int i9 = (i8 - i7) - 2;
        if (i9 != 0) {
            System.arraycopy(objArr, i7 + 2, objArr, i7, i9);
        }
        this.size--;
        setData(i8 - 2, null, null);
        return vValueAtDataIndex;
    }

    private void setData(int i7, K k7, V v6) {
        Object[] objArr = this.data;
        objArr[i7] = k7;
        objArr[i7 + 1] = v6;
    }

    private void setDataCapacity(int i7) {
        if (i7 == 0) {
            this.data = null;
            return;
        }
        int i8 = this.size;
        Object[] objArr = this.data;
        if (i8 == 0 || i7 != objArr.length) {
            Object[] objArr2 = new Object[i7];
            this.data = objArr2;
            if (i8 != 0) {
                System.arraycopy(objArr, 0, objArr2, 0, i8 << 1);
            }
        }
    }

    private V valueAtDataIndex(int i7) {
        if (i7 < 0) {
            return null;
        }
        return (V) this.data[i7];
    }

    public final void add(K k7, V v6) {
        set(this.size, k7, v6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.size = 0;
        this.data = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return -2 != getDataIndexOfKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i7 = this.size << 1;
        Object[] objArr = this.data;
        for (int i8 = 1; i8 < i7; i8 += 2) {
            Object obj2 = objArr[i8];
            if (obj == null) {
                if (obj2 == null) {
                    return true;
                }
            } else {
                if (obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void ensureCapacity(int i7) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException();
        }
        Object[] objArr = this.data;
        int i8 = i7 << 1;
        int length = objArr == null ? 0 : objArr.length;
        if (i8 > length) {
            int i9 = (length / 2) * 3;
            int i10 = i9 + 1;
            if (i10 % 2 != 0) {
                i10 = i9 + 2;
            }
            if (i10 >= i8) {
                i8 = i10;
            }
            setDataCapacity(i8);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return new EntrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        return valueAtDataIndex(getDataIndexOfKey(obj) + 1);
    }

    public final int getIndexOfKey(K k7) {
        return getDataIndexOfKey(k7) >> 1;
    }

    public final K getKey(int i7) {
        if (i7 < 0 || i7 >= this.size) {
            return null;
        }
        return (K) this.data[i7 << 1];
    }

    public final V getValue(int i7) {
        if (i7 < 0 || i7 >= this.size) {
            return null;
        }
        return valueAtDataIndex((i7 << 1) + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k7, V v6) {
        int indexOfKey = getIndexOfKey(k7);
        if (indexOfKey == -1) {
            indexOfKey = this.size;
        }
        return set(indexOfKey, k7, v6);
    }

    public final V remove(int i7) {
        return removeFromDataIndexOfKey(i7 << 1);
    }

    public final V set(int i7, K k7, V v6) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i8 = i7 + 1;
        ensureCapacity(i8);
        int i9 = i7 << 1;
        V vValueAtDataIndex = valueAtDataIndex(i9 + 1);
        setData(i9, k7, v6);
        if (i8 > this.size) {
            this.size = i8;
        }
        return vValueAtDataIndex;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.size;
    }

    public final void trim() {
        setDataCapacity(this.size << 1);
    }

    public static <K, V> ArrayMap<K, V> create(int i7) {
        ArrayMap<K, V> arrayMapCreate = create();
        arrayMapCreate.ensureCapacity(i7);
        return arrayMapCreate;
    }

    @Override // java.util.AbstractMap
    public ArrayMap<K, V> clone() {
        try {
            ArrayMap<K, V> arrayMap = (ArrayMap) super.clone();
            Object[] objArr = this.data;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                arrayMap.data = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return arrayMap;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        return removeFromDataIndexOfKey(getDataIndexOfKey(obj));
    }

    public final V set(int i7, V v6) {
        int i8 = this.size;
        if (i7 >= 0 && i7 < i8) {
            int i9 = (i7 << 1) + 1;
            V vValueAtDataIndex = valueAtDataIndex(i9);
            this.data[i9] = v6;
            return vValueAtDataIndex;
        }
        throw new IndexOutOfBoundsException();
    }
}
