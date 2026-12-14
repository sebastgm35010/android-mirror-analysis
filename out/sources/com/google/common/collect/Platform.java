package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
final class Platform {
    private Platform() {
    }

    static void checkGwtRpcEnabled() {
    }

    static <T> T[] copy(Object[] objArr, int i7, int i8, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i7, i8, tArr.getClass());
    }

    static <T> T[] newArray(T[] tArr, int i7) {
        return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i7));
    }

    static <K, V> Map<K, V> newHashMapWithExpectedSize(int i7) {
        return CompactHashMap.createWithExpectedSize(i7);
    }

    static <E> Set<E> newHashSetWithExpectedSize(int i7) {
        return CompactHashSet.createWithExpectedSize(i7);
    }

    static <K, V> Map<K, V> newLinkedHashMapWithExpectedSize(int i7) {
        return CompactLinkedHashMap.createWithExpectedSize(i7);
    }

    static <E> Set<E> newLinkedHashSetWithExpectedSize(int i7) {
        return CompactLinkedHashSet.createWithExpectedSize(i7);
    }

    static <E> Set<E> preservesInsertionOrderOnAddsSet() {
        return CompactHashSet.create();
    }

    static <K, V> Map<K, V> preservesInsertionOrderOnPutsMap() {
        return CompactHashMap.create();
    }

    static int reduceExponentIfGwt(int i7) {
        return i7;
    }

    static int reduceIterationsIfGwt(int i7) {
        return i7;
    }

    static MapMaker tryWeakKeys(MapMaker mapMaker) {
        return mapMaker.weakKeys();
    }
}
