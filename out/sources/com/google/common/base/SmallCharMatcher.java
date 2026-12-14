package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class SmallCharMatcher extends CharMatcher.NamedFastMatcher {
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static final double DESIRED_LOAD_FACTOR = 0.5d;
    static final int MAX_SIZE = 1023;
    private final boolean containsZero;
    private final long filter;
    private final char[] table;

    private SmallCharMatcher(char[] cArr, long j7, boolean z6, String str) {
        super(str);
        this.table = cArr;
        this.filter = j7;
        this.containsZero = z6;
    }

    private boolean checkFilter(int i7) {
        return 1 == ((this.filter >> i7) & 1);
    }

    @VisibleForTesting
    static int chooseTableSize(int i7) {
        if (i7 == 1) {
            return 2;
        }
        int iHighestOneBit = Integer.highestOneBit(i7 - 1) << 1;
        while (((double) iHighestOneBit) * 0.5d < i7) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    static CharMatcher from(BitSet bitSet, String str) {
        int i7;
        int iCardinality = bitSet.cardinality();
        boolean z6 = bitSet.get(0);
        int iChooseTableSize = chooseTableSize(iCardinality);
        char[] cArr = new char[iChooseTableSize];
        int i8 = iChooseTableSize - 1;
        int iNextSetBit = bitSet.nextSetBit(0);
        long j7 = 0;
        while (iNextSetBit != -1) {
            long j8 = (1 << iNextSetBit) | j7;
            int iSmear = smear(iNextSetBit);
            while (true) {
                i7 = iSmear & i8;
                if (cArr[i7] == 0) {
                    break;
                }
                iSmear = i7 + 1;
            }
            cArr[i7] = (char) iNextSetBit;
            iNextSetBit = bitSet.nextSetBit(iNextSetBit + 1);
            j7 = j8;
        }
        return new SmallCharMatcher(cArr, j7, z6, str);
    }

    static int smear(int i7) {
        return Integer.rotateLeft(i7 * C1, 15) * C2;
    }

    @Override // com.google.common.base.CharMatcher
    public boolean matches(char c7) {
        if (c7 == 0) {
            return this.containsZero;
        }
        if (!checkFilter(c7)) {
            return false;
        }
        int length = this.table.length - 1;
        int iSmear = smear(c7) & length;
        int i7 = iSmear;
        do {
            char c8 = this.table[i7];
            if (c8 == 0) {
                return false;
            }
            if (c8 == c7) {
                return true;
            }
            i7 = (i7 + 1) & length;
        } while (i7 != iSmear);
        return false;
    }

    @Override // com.google.common.base.CharMatcher
    void setBits(BitSet bitSet) {
        if (this.containsZero) {
            bitSet.set(0);
        }
        for (char c7 : this.table) {
            if (c7 != 0) {
                bitSet.set(c7);
            }
        }
    }
}
