package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LruCache<T, Y> {
    private final Map<T, Entry<Y>> cache = new LinkedHashMap(100, 0.75f, true);
    private long currentSize;
    private final long initialMaxSize;
    private long maxSize;

    static final class Entry<Y> {
        final int size;
        final Y value;

        Entry(Y y6, int i7) {
            this.value = y6;
            this.size = i7;
        }
    }

    public LruCache(long j7) {
        this.initialMaxSize = j7;
        this.maxSize = j7;
    }

    private void evict() {
        trimToSize(this.maxSize);
    }

    public void clearMemory() {
        trimToSize(0L);
    }

    public synchronized boolean contains(@NonNull T t6) {
        return this.cache.containsKey(t6);
    }

    @Nullable
    public synchronized Y get(@NonNull T t6) {
        Entry<Y> entry;
        entry = this.cache.get(t6);
        return entry != null ? entry.value : null;
    }

    protected synchronized int getCount() {
        return this.cache.size();
    }

    public synchronized long getCurrentSize() {
        return this.currentSize;
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    protected int getSize(@Nullable Y y6) {
        return 1;
    }

    protected void onItemEvicted(@NonNull T t6, @Nullable Y y6) {
    }

    @Nullable
    public synchronized Y put(@NonNull T t6, @Nullable Y y6) {
        int size = getSize(y6);
        long j7 = size;
        if (j7 >= this.maxSize) {
            onItemEvicted(t6, y6);
            return null;
        }
        if (y6 != null) {
            this.currentSize += j7;
        }
        Entry<Y> entryPut = this.cache.put(t6, y6 == null ? null : new Entry<>(y6, size));
        if (entryPut != null) {
            this.currentSize -= (long) entryPut.size;
            if (!entryPut.value.equals(y6)) {
                onItemEvicted(t6, entryPut.value);
            }
        }
        evict();
        return entryPut != null ? entryPut.value : null;
    }

    @Nullable
    public synchronized Y remove(@NonNull T t6) {
        Entry<Y> entryRemove = this.cache.remove(t6);
        if (entryRemove == null) {
            return null;
        }
        this.currentSize -= (long) entryRemove.size;
        return entryRemove.value;
    }

    public synchronized void setSizeMultiplier(float f7) {
        try {
            if (f7 < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.maxSize = Math.round(this.initialMaxSize * f7);
            evict();
        } catch (Throwable th) {
            throw th;
        }
    }

    protected synchronized void trimToSize(long j7) {
        while (this.currentSize > j7) {
            Iterator<Map.Entry<T, Entry<Y>>> it = this.cache.entrySet().iterator();
            Map.Entry<T, Entry<Y>> next = it.next();
            Entry<Y> value = next.getValue();
            this.currentSize -= (long) value.size;
            T key = next.getKey();
            it.remove();
            onItemEvicted(key, value.value);
        }
    }
}
