package org.apache.mina.util;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes8.dex */
public class ConcurrentHashSet<E> extends MapBackedSet<E> {
    private static final long serialVersionUID = 8518578988740277828L;

    public ConcurrentHashSet() {
        super(new ConcurrentHashMap());
    }

    @Override // org.apache.mina.util.MapBackedSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e7) {
        return ((Boolean) ((ConcurrentMap) this.map).putIfAbsent(e7, Boolean.TRUE)) == null;
    }

    public ConcurrentHashSet(Collection<E> collection) {
        super(new ConcurrentHashMap(), collection);
    }
}
