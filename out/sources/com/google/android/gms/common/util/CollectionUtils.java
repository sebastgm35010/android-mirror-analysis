package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.InlineMe;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class CollectionUtils {
    private CollectionUtils() {
    }

    @KeepForSdk
    public static boolean isEmpty(@Nullable Collection<?> collection) {
        if (collection == null) {
            return true;
        }
        return collection.isEmpty();
    }

    @NonNull
    @Deprecated
    @InlineMe(imports = {"java.util.Collections"}, replacement = "Collections.emptyList()")
    @KeepForSdk
    public static <T> List<T> listOf() {
        return Collections.emptyList();
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K k7, @NonNull V v6, @NonNull K k8, @NonNull V v7, @NonNull K k9, @NonNull V v8) {
        Map mapZza = zza(3, false);
        mapZza.put(k7, v6);
        mapZza.put(k8, v7);
        mapZza.put(k9, v8);
        return Collections.unmodifiableMap(mapZza);
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOfKeyValueArrays(@NonNull K[] kArr, @NonNull V[] vArr) {
        int length = kArr.length;
        int length2 = vArr.length;
        if (length != length2) {
            throw new IllegalArgumentException("Key and values array lengths not equal: " + length + " != " + length2);
        }
        if (length == 0) {
            return Collections.emptyMap();
        }
        if (length == 1) {
            return Collections.singletonMap(kArr[0], vArr[0]);
        }
        Map mapZza = zza(length, false);
        for (int i7 = 0; i7 < kArr.length; i7++) {
            mapZza.put(kArr[i7], vArr[i7]);
        }
        return Collections.unmodifiableMap(mapZza);
    }

    @NonNull
    @KeepForSdk
    public static <T> Set<T> mutableSetOfWithSize(int i7) {
        return i7 == 0 ? new ArraySet() : zzb(i7, true);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T t6, @NonNull T t7, @NonNull T t8) {
        Set setZzb = zzb(3, false);
        setZzb.add(t6);
        setZzb.add(t7);
        setZzb.add(t8);
        return Collections.unmodifiableSet(setZzb);
    }

    private static Map zza(int i7, boolean z6) {
        return i7 <= 256 ? new ArrayMap(i7) : new HashMap(i7, 1.0f);
    }

    private static Set zzb(int i7, boolean z6) {
        if (i7 <= (true != z6 ? 256 : 128)) {
            return new ArraySet(i7);
        }
        return new HashSet(i7, true != z6 ? 1.0f : 0.75f);
    }

    @NonNull
    @Deprecated
    @InlineMe(imports = {"java.util.Collections"}, replacement = "Collections.singletonList(item)")
    @KeepForSdk
    public static <T> List<T> listOf(@NonNull T t6) {
        return Collections.singletonList(t6);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@NonNull T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        if (length != 1) {
            return Collections.unmodifiableList(Arrays.asList(tArr));
        }
        return Collections.singletonList(tArr[0]);
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K k7, @NonNull V v6, @NonNull K k8, @NonNull V v7, @NonNull K k9, @NonNull V v8, @NonNull K k10, @NonNull V v9, @NonNull K k11, @NonNull V v10, @NonNull K k12, @NonNull V v11) {
        Map mapZza = zza(6, false);
        mapZza.put(k7, v6);
        mapZza.put(k8, v7);
        mapZza.put(k9, v8);
        mapZza.put(k10, v9);
        mapZza.put(k11, v10);
        mapZza.put(k12, v11);
        return Collections.unmodifiableMap(mapZza);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.emptySet();
        }
        if (length == 1) {
            return Collections.singleton(tArr[0]);
        }
        if (length == 2) {
            T t6 = tArr[0];
            T t7 = tArr[1];
            Set setZzb = zzb(2, false);
            setZzb.add(t6);
            setZzb.add(t7);
            return Collections.unmodifiableSet(setZzb);
        }
        if (length == 3) {
            return setOf(tArr[0], tArr[1], tArr[2]);
        }
        if (length != 4) {
            Set setZzb2 = zzb(length, false);
            Collections.addAll(setZzb2, tArr);
            return Collections.unmodifiableSet(setZzb2);
        }
        T t8 = tArr[0];
        T t9 = tArr[1];
        T t10 = tArr[2];
        T t11 = tArr[3];
        Set setZzb3 = zzb(4, false);
        setZzb3.add(t8);
        setZzb3.add(t9);
        setZzb3.add(t10);
        setZzb3.add(t11);
        return Collections.unmodifiableSet(setZzb3);
    }
}
