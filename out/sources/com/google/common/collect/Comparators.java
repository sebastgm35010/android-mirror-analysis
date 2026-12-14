package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Comparators {
    private Comparators() {
    }

    public static <T> boolean isInOrder(Iterable<? extends T> iterable, Comparator<T> comparator) {
        Preconditions.checkNotNull(comparator);
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static <T> boolean isInStrictOrder(Iterable<? extends T> iterable, Comparator<T> comparator) {
        Preconditions.checkNotNull(comparator);
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static <T, S extends T> Comparator<Iterable<S>> lexicographical(Comparator<T> comparator) {
        return new LexicographicalOrdering((Comparator) Preconditions.checkNotNull(comparator));
    }

    @Beta
    public static <T extends Comparable<? super T>> T max(T t6, T t7) {
        return t6.compareTo(t7) >= 0 ? t6 : t7;
    }

    @Beta
    public static <T extends Comparable<? super T>> T min(T t6, T t7) {
        return t6.compareTo(t7) <= 0 ? t6 : t7;
    }

    @ParametricNullness
    @Beta
    public static <T> T max(@ParametricNullness T t6, @ParametricNullness T t7, Comparator<T> comparator) {
        return comparator.compare(t6, t7) >= 0 ? t6 : t7;
    }

    @ParametricNullness
    @Beta
    public static <T> T min(@ParametricNullness T t6, @ParametricNullness T t7, Comparator<T> comparator) {
        return comparator.compare(t6, t7) <= 0 ? t6 : t7;
    }
}
