package org.apache.mina.util;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class CopyOnWriteMap<K, V> implements Map<K, V>, Cloneable {
    private volatile Map<K, V> internalMap;

    public CopyOnWriteMap() {
        this.internalMap = new HashMap();
    }

    @Override // java.util.Map
    public void clear() {
        synchronized (this) {
            this.internalMap = new HashMap();
        }
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.internalMap.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.internalMap.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return this.internalMap.entrySet();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.internalMap.get(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.internalMap.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.internalMap.keySet();
    }

    @Override // java.util.Map
    public V put(K k7, V v6) {
        V v7;
        synchronized (this) {
            HashMap map = new HashMap(this.internalMap);
            v7 = (V) map.put(k7, v6);
            this.internalMap = map;
        }
        return v7;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        synchronized (this) {
            HashMap map2 = new HashMap(this.internalMap);
            map2.putAll(map);
            this.internalMap = map2;
        }
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        V v6;
        synchronized (this) {
            HashMap map = new HashMap(this.internalMap);
            v6 = (V) map.remove(obj);
            this.internalMap = map;
        }
        return v6;
    }

    @Override // java.util.Map
    public int size() {
        return this.internalMap.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.internalMap.values();
    }

    public CopyOnWriteMap(int i7) {
        this.internalMap = new HashMap(i7);
    }

    public CopyOnWriteMap(Map<K, V> map) {
        this.internalMap = new HashMap(map);
    }
}
