package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Objects;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class CompactHashing {
    private static final int BYTE_MASK = 255;
    private static final int BYTE_MAX_SIZE = 256;
    static final int DEFAULT_SIZE = 3;
    static final int HASH_TABLE_BITS_MASK = 31;
    private static final int HASH_TABLE_BITS_MAX_BITS = 5;
    static final int MAX_SIZE = 1073741823;
    private static final int MIN_HASH_TABLE_SIZE = 4;
    static final int MODIFICATION_COUNT_INCREMENT = 32;
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_MAX_SIZE = 65536;
    static final byte UNSET = 0;

    private CompactHashing() {
    }

    static Object createTable(int i7) {
        if (i7 >= 2 && i7 <= 1073741824 && Integer.highestOneBit(i7) == i7) {
            if (i7 <= 256) {
                return new byte[i7];
            }
            return i7 <= 65536 ? new short[i7] : new int[i7];
        }
        StringBuilder sb = new StringBuilder(52);
        sb.append("must be power of 2 between 2^1 and 2^30: ");
        sb.append(i7);
        throw new IllegalArgumentException(sb.toString());
    }

    static int getHashPrefix(int i7, int i8) {
        return i7 & (~i8);
    }

    static int getNext(int i7, int i8) {
        return i7 & i8;
    }

    static int maskCombine(int i7, int i8, int i9) {
        return (i7 & (~i9)) | (i8 & i9);
    }

    static int newCapacity(int i7) {
        return (i7 < 32 ? 4 : 2) * (i7 + 1);
    }

    static int remove(@CheckForNull Object obj, @CheckForNull Object obj2, int i7, Object obj3, int[] iArr, Object[] objArr, @CheckForNull Object[] objArr2) {
        int iSmearedHash = Hashing.smearedHash(obj);
        int i8 = iSmearedHash & i7;
        int iTableGet = tableGet(obj3, i8);
        if (iTableGet == 0) {
            return -1;
        }
        int hashPrefix = getHashPrefix(iSmearedHash, i7);
        int i9 = -1;
        while (true) {
            int i10 = iTableGet - 1;
            int i11 = iArr[i10];
            if (getHashPrefix(i11, i7) == hashPrefix && Objects.equal(obj, objArr[i10]) && (objArr2 == null || Objects.equal(obj2, objArr2[i10]))) {
                int next = getNext(i11, i7);
                if (i9 == -1) {
                    tableSet(obj3, i8, next);
                } else {
                    iArr[i9] = maskCombine(iArr[i9], next, i7);
                }
                return i10;
            }
            int next2 = getNext(i11, i7);
            if (next2 == 0) {
                return -1;
            }
            i9 = i10;
            iTableGet = next2;
        }
    }

    static void tableClear(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    static int tableGet(Object obj, int i7) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i7] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i7] & 65535 : ((int[]) obj)[i7];
    }

    static void tableSet(Object obj, int i7, int i8) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i7] = (byte) i8;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i7] = (short) i8;
        } else {
            ((int[]) obj)[i7] = i8;
        }
    }

    static int tableSize(int i7) {
        return Math.max(4, Hashing.closedTableSize(i7 + 1, 1.0d));
    }
}
