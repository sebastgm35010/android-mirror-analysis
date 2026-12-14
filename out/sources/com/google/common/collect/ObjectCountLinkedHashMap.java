package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible(emulated = true, serializable = true)
@ElementTypesAreNonnullByDefault
class ObjectCountLinkedHashMap<K> extends ObjectCountHashMap<K> {
    private static final int ENDPOINT = -2;
    private transient int firstEntry;
    private transient int lastEntry;

    @VisibleForTesting
    transient long[] links;

    ObjectCountLinkedHashMap() {
        this(3);
    }

    static <K> ObjectCountLinkedHashMap<K> create() {
        return new ObjectCountLinkedHashMap<>();
    }

    static <K> ObjectCountLinkedHashMap<K> createWithExpectedSize(int i7) {
        return new ObjectCountLinkedHashMap<>(i7);
    }

    private int getPredecessor(int i7) {
        return (int) (this.links[i7] >>> 32);
    }

    private int getSuccessor(int i7) {
        return (int) this.links[i7];
    }

    private void setPredecessor(int i7, int i8) {
        long[] jArr = this.links;
        jArr[i7] = (jArr[i7] & 4294967295L) | (((long) i8) << 32);
    }

    private void setSucceeds(int i7, int i8) {
        if (i7 == -2) {
            this.firstEntry = i8;
        } else {
            setSuccessor(i7, i8);
        }
        if (i8 == -2) {
            this.lastEntry = i7;
        } else {
            setPredecessor(i8, i7);
        }
    }

    private void setSuccessor(int i7, int i8) {
        long[] jArr = this.links;
        jArr[i7] = (jArr[i7] & (-4294967296L)) | (((long) i8) & 4294967295L);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public void clear() {
        super.clear();
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    int firstIndex() {
        int i7 = this.firstEntry;
        if (i7 == -2) {
            return -1;
        }
        return i7;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void init(int i7, float f7) {
        super.init(i7, f7);
        this.firstEntry = -2;
        this.lastEntry = -2;
        long[] jArr = new long[i7];
        this.links = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void insertEntry(int i7, @ParametricNullness K k7, int i8, int i9) {
        super.insertEntry(i7, k7, i8, i9);
        setSucceeds(this.lastEntry, i7);
        setSucceeds(i7, -2);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void moveLastEntry(int i7) {
        int size = size() - 1;
        setSucceeds(getPredecessor(i7), getSuccessor(i7));
        if (i7 < size) {
            setSucceeds(getPredecessor(size), i7);
            setSucceeds(i7, getSuccessor(size));
        }
        super.moveLastEntry(i7);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    int nextIndex(int i7) {
        int successor = getSuccessor(i7);
        if (successor == -2) {
            return -1;
        }
        return successor;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    int nextIndexAfterRemove(int i7, int i8) {
        return i7 == size() ? i8 : i7;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void resizeEntries(int i7) {
        super.resizeEntries(i7);
        long[] jArr = this.links;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i7);
        this.links = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i7, -1L);
    }

    ObjectCountLinkedHashMap(int i7) {
        this(i7, 1.0f);
    }

    ObjectCountLinkedHashMap(int i7, float f7) {
        super(i7, f7);
    }

    ObjectCountLinkedHashMap(ObjectCountHashMap<K> objectCountHashMap) {
        init(objectCountHashMap.size(), 1.0f);
        int iFirstIndex = objectCountHashMap.firstIndex();
        while (iFirstIndex != -1) {
            put(objectCountHashMap.getKey(iFirstIndex), objectCountHashMap.getValue(iFirstIndex));
            iFirstIndex = objectCountHashMap.nextIndex(iFirstIndex);
        }
    }
}
