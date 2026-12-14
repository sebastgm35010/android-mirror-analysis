package rx.internal.util;

import a2.d;
import java.util.Arrays;
import rx.functions.Action1;
import rx.internal.util.unsafe.Pow2;

/* JADX INFO: loaded from: classes8.dex */
public final class OpenHashSet<T> {
    private static final int INT_PHI = -1640531527;
    T[] keys;
    final float loadFactor;
    int mask;
    int maxSize;
    int size;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    static int mix(int i7) {
        int i8 = i7 * INT_PHI;
        return i8 ^ (i8 >>> 16);
    }

    public boolean add(T t6) {
        T t7;
        T[] tArr = this.keys;
        int i7 = this.mask;
        int iMix = mix(t6.hashCode()) & i7;
        T t8 = tArr[iMix];
        if (t8 != null) {
            if (t8.equals(t6)) {
                return false;
            }
            do {
                iMix = (iMix + 1) & i7;
                t7 = tArr[iMix];
                if (t7 == null) {
                }
            } while (!t7.equals(t6));
            return false;
        }
        tArr[iMix] = t6;
        int i8 = this.size + 1;
        this.size = i8;
        if (i8 >= this.maxSize) {
            rehash();
        }
        return true;
    }

    public void clear(Action1<? super T> action1) {
        if (this.size == 0) {
            return;
        }
        T[] tArr = this.keys;
        for (d dVar : tArr) {
            if (dVar != null) {
                action1.call(dVar);
            }
        }
        Arrays.fill(tArr, (Object) null);
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    void rehash() {
        T t6;
        T[] tArr = this.keys;
        int length = tArr.length;
        int i7 = length << 1;
        int i8 = i7 - 1;
        T[] tArr2 = (T[]) new Object[i7];
        int i9 = this.size;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                this.mask = i8;
                this.maxSize = (int) (i7 * this.loadFactor);
                this.keys = tArr2;
                return;
            }
            do {
                length--;
                t6 = tArr[length];
            } while (t6 == null);
            int iMix = mix(t6.hashCode()) & i8;
            if (tArr2[iMix] != null) {
                do {
                    iMix = (iMix + 1) & i8;
                } while (tArr2[iMix] != null);
            }
            tArr2[iMix] = tArr[length];
            i9 = i10;
        }
    }

    public boolean remove(T t6) {
        T t7;
        T[] tArr = this.keys;
        int i7 = this.mask;
        int iMix = mix(t6.hashCode()) & i7;
        T t8 = tArr[iMix];
        if (t8 == null) {
            return false;
        }
        if (t8.equals(t6)) {
            return removeEntry(iMix, tArr, i7);
        }
        do {
            iMix = (iMix + 1) & i7;
            t7 = tArr[iMix];
            if (t7 == null) {
                return false;
            }
        } while (!t7.equals(t6));
        return removeEntry(iMix, tArr, i7);
    }

    boolean removeEntry(int i7, T[] tArr, int i8) {
        int i9;
        T t6;
        this.size--;
        while (true) {
            int i10 = i7 + 1;
            while (true) {
                i9 = i10 & i8;
                t6 = tArr[i9];
                if (t6 != null) {
                    int iMix = mix(t6.hashCode()) & i8;
                    if (i7 > i9) {
                        if (i7 >= iMix && iMix > i9) {
                            break;
                        }
                        i10 = i9 + 1;
                    } else {
                        if (i7 >= iMix || iMix > i9) {
                            break;
                        }
                        i10 = i9 + 1;
                    }
                } else {
                    tArr[i7] = null;
                    return true;
                }
            }
            tArr[i7] = t6;
            i7 = i9;
        }
    }

    public void terminate() {
        this.size = 0;
        this.keys = (T[]) new Object[0];
    }

    public T[] values() {
        return this.keys;
    }

    public OpenHashSet(int i7) {
        this(i7, 0.75f);
    }

    public OpenHashSet(int i7, float f7) {
        this.loadFactor = f7;
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i7);
        this.mask = iRoundToPowerOfTwo - 1;
        this.maxSize = (int) (f7 * iRoundToPowerOfTwo);
        this.keys = (T[]) new Object[iRoundToPowerOfTwo];
    }
}
