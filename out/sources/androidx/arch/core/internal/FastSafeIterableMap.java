package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {
    private final HashMap<K, SafeIterableMap.Entry<K, V>> mHashMap = new HashMap<>();

    @Nullable
    public Map.Entry<K, V> ceil(K k7) {
        if (contains(k7)) {
            return this.mHashMap.get(k7).mPrevious;
        }
        return null;
    }

    public boolean contains(K k7) {
        return this.mHashMap.containsKey(k7);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    @Nullable
    protected SafeIterableMap.Entry<K, V> get(K k7) {
        return this.mHashMap.get(k7);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public V putIfAbsent(@NonNull K k7, @NonNull V v6) {
        SafeIterableMap.Entry<K, V> entry = get(k7);
        if (entry != null) {
            return entry.mValue;
        }
        this.mHashMap.put(k7, put(k7, v6));
        return null;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public V remove(@NonNull K k7) {
        V v6 = (V) super.remove(k7);
        this.mHashMap.remove(k7);
        return v6;
    }
}
