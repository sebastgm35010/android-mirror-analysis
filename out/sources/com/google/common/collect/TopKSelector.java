package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class TopKSelector<T> {
    private final T[] buffer;
    private int bufferSize;
    private final Comparator<? super T> comparator;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f42893k;

    @CheckForNull
    private T threshold;

    private TopKSelector(Comparator<? super T> comparator, int i7) {
        this.comparator = (Comparator) Preconditions.checkNotNull(comparator, "comparator");
        this.f42893k = i7;
        Preconditions.checkArgument(i7 >= 0, "k (%s) must be >= 0", i7);
        Preconditions.checkArgument(i7 <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i7);
        this.buffer = (T[]) new Object[IntMath.checkedMultiply(i7, 2)];
        this.bufferSize = 0;
        this.threshold = null;
    }

    public static <T extends Comparable<? super T>> TopKSelector<T> greatest(int i7) {
        return greatest(i7, Ordering.natural());
    }

    public static <T extends Comparable<? super T>> TopKSelector<T> least(int i7) {
        return least(i7, Ordering.natural());
    }

    private int partition(int i7, int i8, int i9) {
        Object objUncheckedCastNullableTToT = NullnessCasts.uncheckedCastNullableTToT(this.buffer[i9]);
        T[] tArr = this.buffer;
        tArr[i9] = tArr[i8];
        int i10 = i7;
        while (i7 < i8) {
            if (this.comparator.compare((Object) NullnessCasts.uncheckedCastNullableTToT(this.buffer[i7]), objUncheckedCastNullableTToT) < 0) {
                swap(i10, i7);
                i10++;
            }
            i7++;
        }
        T[] tArr2 = this.buffer;
        tArr2[i8] = tArr2[i10];
        tArr2[i10] = objUncheckedCastNullableTToT;
        return i10;
    }

    private void swap(int i7, int i8) {
        T[] tArr = this.buffer;
        T t6 = tArr[i7];
        tArr[i7] = tArr[i8];
        tArr[i8] = t6;
    }

    private void trim() {
        int i7 = (this.f42893k * 2) - 1;
        int iLog2 = IntMath.log2(i7, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i8 = 0;
        int i9 = 0;
        while (iMax < i7) {
            int iPartition = partition(iMax, i7, ((iMax + i7) + 1) >>> 1);
            int i10 = this.f42893k;
            if (iPartition <= i10) {
                if (iPartition >= i10) {
                    break;
                }
                iMax = Math.max(iPartition, iMax + 1);
                i9 = iPartition;
            } else {
                i7 = iPartition - 1;
            }
            i8++;
            if (i8 >= iLog2) {
                Arrays.sort(this.buffer, iMax, i7 + 1, this.comparator);
                break;
            }
        }
        this.bufferSize = this.f42893k;
        this.threshold = (T) NullnessCasts.uncheckedCastNullableTToT(this.buffer[i9]);
        while (true) {
            i9++;
            if (i9 >= this.f42893k) {
                return;
            }
            if (this.comparator.compare((Object) NullnessCasts.uncheckedCastNullableTToT(this.buffer[i9]), (Object) NullnessCasts.uncheckedCastNullableTToT(this.threshold)) > 0) {
                this.threshold = this.buffer[i9];
            }
        }
    }

    public void offer(@ParametricNullness T t6) {
        int i7 = this.f42893k;
        if (i7 == 0) {
            return;
        }
        int i8 = this.bufferSize;
        if (i8 == 0) {
            this.buffer[0] = t6;
            this.threshold = t6;
            this.bufferSize = 1;
            return;
        }
        if (i8 < i7) {
            T[] tArr = this.buffer;
            this.bufferSize = i8 + 1;
            tArr[i8] = t6;
            if (this.comparator.compare(t6, (Object) NullnessCasts.uncheckedCastNullableTToT(this.threshold)) > 0) {
                this.threshold = t6;
                return;
            }
            return;
        }
        if (this.comparator.compare(t6, (Object) NullnessCasts.uncheckedCastNullableTToT(this.threshold)) < 0) {
            T[] tArr2 = this.buffer;
            int i9 = this.bufferSize;
            int i10 = i9 + 1;
            this.bufferSize = i10;
            tArr2[i9] = t6;
            if (i10 == this.f42893k * 2) {
                trim();
            }
        }
    }

    public void offerAll(Iterable<? extends T> iterable) {
        offerAll(iterable.iterator());
    }

    public List<T> topK() {
        Arrays.sort(this.buffer, 0, this.bufferSize, this.comparator);
        int i7 = this.bufferSize;
        int i8 = this.f42893k;
        if (i7 > i8) {
            T[] tArr = this.buffer;
            Arrays.fill(tArr, i8, tArr.length, (Object) null);
            int i9 = this.f42893k;
            this.bufferSize = i9;
            this.threshold = this.buffer[i9 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(this.buffer, this.bufferSize)));
    }

    public static <T> TopKSelector<T> greatest(int i7, Comparator<? super T> comparator) {
        return new TopKSelector<>(Ordering.from(comparator).reverse(), i7);
    }

    public static <T> TopKSelector<T> least(int i7, Comparator<? super T> comparator) {
        return new TopKSelector<>(comparator, i7);
    }

    public void offerAll(Iterator<? extends T> it) {
        while (it.hasNext()) {
            offer(it.next());
        }
    }
}
