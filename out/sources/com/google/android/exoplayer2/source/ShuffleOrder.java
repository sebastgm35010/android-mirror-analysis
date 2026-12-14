package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public interface ShuffleOrder {

    public static class DefaultShuffleOrder implements ShuffleOrder {
        private final int[] indexInShuffled;
        private final Random random;
        private final int[] shuffled;

        public DefaultShuffleOrder(int i7) {
            this(i7, new Random());
        }

        private static int[] createShuffledList(int i7, Random random) {
            int[] iArr = new int[i7];
            int i8 = 0;
            while (i8 < i7) {
                int i9 = i8 + 1;
                int iNextInt = random.nextInt(i9);
                iArr[i8] = iArr[iNextInt];
                iArr[iNextInt] = i8;
                i8 = i9;
            }
            return iArr;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.random.nextLong()));
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i7, int i8) {
            int[] iArr = new int[i8];
            int[] iArr2 = new int[i8];
            int i9 = 0;
            int i10 = 0;
            while (i10 < i8) {
                iArr[i10] = this.random.nextInt(this.shuffled.length + 1);
                int i11 = i10 + 1;
                int iNextInt = this.random.nextInt(i11);
                iArr2[i10] = iArr2[iNextInt];
                iArr2[iNextInt] = i10 + i7;
                i10 = i11;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.shuffled.length + i8];
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int[] iArr4 = this.shuffled;
                if (i9 >= iArr4.length + i8) {
                    return new DefaultShuffleOrder(iArr3, new Random(this.random.nextLong()));
                }
                if (i12 >= i8 || i13 != iArr[i12]) {
                    int i14 = i13 + 1;
                    int i15 = iArr4[i13];
                    iArr3[i9] = i15;
                    if (i15 >= i7) {
                        iArr3[i9] = i15 + i8;
                    }
                    i13 = i14;
                } else {
                    iArr3[i9] = iArr2[i12];
                    i12++;
                }
                i9++;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int i7, int i8) {
            int i9 = i8 - i7;
            int[] iArr = new int[this.shuffled.length - i9];
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr2 = this.shuffled;
                if (i10 >= iArr2.length) {
                    return new DefaultShuffleOrder(iArr, new Random(this.random.nextLong()));
                }
                int i12 = iArr2[i10];
                if (i12 < i7 || i12 >= i8) {
                    int i13 = i10 - i11;
                    if (i12 >= i7) {
                        i12 -= i9;
                    }
                    iArr[i13] = i12;
                } else {
                    i11++;
                }
                i10++;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.shuffled.length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int i7) {
            int i8 = this.indexInShuffled[i7] + 1;
            int[] iArr = this.shuffled;
            if (i8 < iArr.length) {
                return iArr[i8];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int i7) {
            int i8 = this.indexInShuffled[i7] - 1;
            if (i8 >= 0) {
                return this.shuffled[i8];
            }
            return -1;
        }

        public DefaultShuffleOrder(int i7, long j7) {
            this(i7, new Random(j7));
        }

        public DefaultShuffleOrder(int[] iArr, long j7) {
            this(Arrays.copyOf(iArr, iArr.length), new Random(j7));
        }

        private DefaultShuffleOrder(int i7, Random random) {
            this(createShuffledList(i7, random), random);
        }

        private DefaultShuffleOrder(int[] iArr, Random random) {
            this.shuffled = iArr;
            this.random = random;
            this.indexInShuffled = new int[iArr.length];
            for (int i7 = 0; i7 < iArr.length; i7++) {
                this.indexInShuffled[iArr[i7]] = i7;
            }
        }
    }

    public static final class UnshuffledShuffleOrder implements ShuffleOrder {
        private final int length;

        public UnshuffledShuffleOrder(int i7) {
            this.length = i7;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i7, int i8) {
            return new UnshuffledShuffleOrder(this.length + i8);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int i7, int i8) {
            return new UnshuffledShuffleOrder((this.length - i8) + i7);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            return this.length > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int i7 = this.length;
            if (i7 > 0) {
                return i7 - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int i7) {
            int i8 = i7 + 1;
            if (i8 < this.length) {
                return i8;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int i7) {
            int i8 = i7 - 1;
            if (i8 >= 0) {
                return i8;
            }
            return -1;
        }
    }

    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int i7, int i8);

    ShuffleOrder cloneAndRemove(int i7, int i8);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i7);

    int getPreviousIndex(int i7);
}
