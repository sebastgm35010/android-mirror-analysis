package org.apache.mina.util;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes8.dex */
public class SynchronizedQueue<E> implements Queue<E>, Serializable {
    private static final long serialVersionUID = -1439242290701194806L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Queue<E> f59276q;

    public SynchronizedQueue(Queue<E> queue) {
        this.f59276q = queue;
    }

    @Override // java.util.Queue, java.util.Collection
    public synchronized boolean add(E e7) {
        return this.f59276q.add(e7);
    }

    @Override // java.util.Collection
    public synchronized boolean addAll(Collection<? extends E> collection) {
        return this.f59276q.addAll(collection);
    }

    @Override // java.util.Collection
    public synchronized void clear() {
        this.f59276q.clear();
    }

    @Override // java.util.Collection
    public synchronized boolean contains(Object obj) {
        return this.f59276q.contains(obj);
    }

    @Override // java.util.Collection
    public synchronized boolean containsAll(Collection<?> collection) {
        return this.f59276q.containsAll(collection);
    }

    @Override // java.util.Queue
    public synchronized E element() {
        return this.f59276q.element();
    }

    @Override // java.util.Collection
    public synchronized boolean equals(Object obj) {
        return this.f59276q.equals(obj);
    }

    @Override // java.util.Collection
    public synchronized int hashCode() {
        return this.f59276q.hashCode();
    }

    @Override // java.util.Collection
    public synchronized boolean isEmpty() {
        return this.f59276q.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public synchronized Iterator<E> iterator() {
        return this.f59276q.iterator();
    }

    @Override // java.util.Queue
    public synchronized boolean offer(E e7) {
        return this.f59276q.offer(e7);
    }

    @Override // java.util.Queue
    public synchronized E peek() {
        return this.f59276q.peek();
    }

    @Override // java.util.Queue
    public synchronized E poll() {
        return this.f59276q.poll();
    }

    @Override // java.util.Queue
    public synchronized E remove() {
        return this.f59276q.remove();
    }

    @Override // java.util.Collection
    public synchronized boolean removeAll(Collection<?> collection) {
        return this.f59276q.removeAll(collection);
    }

    @Override // java.util.Collection
    public synchronized boolean retainAll(Collection<?> collection) {
        return this.f59276q.retainAll(collection);
    }

    @Override // java.util.Collection
    public synchronized int size() {
        return this.f59276q.size();
    }

    @Override // java.util.Collection
    public synchronized Object[] toArray() {
        return this.f59276q.toArray();
    }

    public synchronized String toString() {
        return this.f59276q.toString();
    }

    @Override // java.util.Collection
    public synchronized boolean remove(Object obj) {
        return this.f59276q.remove(obj);
    }

    @Override // java.util.Collection
    public synchronized <T> T[] toArray(T[] tArr) {
        return (T[]) this.f59276q.toArray(tArr);
    }
}
