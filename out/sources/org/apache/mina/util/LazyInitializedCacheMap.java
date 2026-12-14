package org.apache.mina.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes8.dex */
public class LazyInitializedCacheMap<K, V> implements Map<K, V> {
    private ConcurrentMap<K, LazyInitializer<V>> cache;

    public class NoopInitializer extends LazyInitializer<V> {
        private V value;

        public NoopInitializer(V v6) {
            this.value = v6;
        }

        @Override // org.apache.mina.util.LazyInitializer
        public V init() {
            return this.value;
        }
    }

    public LazyInitializedCacheMap() {
        this.cache = new ConcurrentHashMap();
    }

    @Override // java.util.Map
    public void clear() {
        this.cache.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.cache.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        LazyInitializer<V> lazyInitializer = this.cache.get(obj);
        if (lazyInitializer != null) {
            return lazyInitializer.get();
        }
        return null;
    }

    public Collection<LazyInitializer<V>> getValues() {
        return this.cache.values();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.cache.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.cache.keySet();
    }

    @Override // java.util.Map
    public V put(K k7, V v6) {
        LazyInitializer<V> lazyInitializerPut = this.cache.put(k7, new NoopInitializer(v6));
        if (lazyInitializerPut != null) {
            return lazyInitializerPut.get();
        }
        return null;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            this.cache.put(entry.getKey(), new NoopInitializer(entry.getValue()));
        }
    }

    public V putIfAbsent(K k7, LazyInitializer<V> lazyInitializer) {
        LazyInitializer<V> lazyInitializerPutIfAbsent = this.cache.get(k7);
        return (lazyInitializerPutIfAbsent == null && (lazyInitializerPutIfAbsent = this.cache.putIfAbsent(k7, lazyInitializer)) == null) ? lazyInitializer.get() : lazyInitializerPutIfAbsent.get();
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        LazyInitializer<V> lazyInitializerRemove = this.cache.remove(obj);
        if (lazyInitializerRemove != null) {
            return lazyInitializerRemove.get();
        }
        return null;
    }

    @Override // java.util.Map
    public int size() {
        return this.cache.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        throw new UnsupportedOperationException();
    }

    public LazyInitializedCacheMap(ConcurrentHashMap<K, LazyInitializer<V>> concurrentHashMap) {
        this.cache = concurrentHashMap;
    }
}
