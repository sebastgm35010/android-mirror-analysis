package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E> {

    @Beta
    protected class StandardDescendingSet extends Sets.DescendingSet<E> {
        public StandardDescendingSet(ForwardingNavigableSet forwardingNavigableSet) {
            super(forwardingNavigableSet);
        }
    }

    protected ForwardingNavigableSet() {
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public E ceiling(@ParametricNullness E e7) {
        return delegate().ceiling(e7);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public abstract NavigableSet<E> delegate();

    @Override // java.util.NavigableSet
    public Iterator<E> descendingIterator() {
        return delegate().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> descendingSet() {
        return delegate().descendingSet();
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public E floor(@ParametricNullness E e7) {
        return delegate().floor(e7);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> headSet(@ParametricNullness E e7, boolean z6) {
        return delegate().headSet(e7, z6);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public E higher(@ParametricNullness E e7) {
        return delegate().higher(e7);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public E lower(@ParametricNullness E e7) {
        return delegate().lower(e7);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public E pollFirst() {
        return delegate().pollFirst();
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public E pollLast() {
        return delegate().pollLast();
    }

    @CheckForNull
    protected E standardCeiling(@ParametricNullness E e7) {
        return (E) Iterators.getNext(tailSet(e7, true).iterator(), null);
    }

    @ParametricNullness
    protected E standardFirst() {
        return iterator().next();
    }

    @CheckForNull
    protected E standardFloor(@ParametricNullness E e7) {
        return (E) Iterators.getNext(headSet(e7, true).descendingIterator(), null);
    }

    protected SortedSet<E> standardHeadSet(@ParametricNullness E e7) {
        return headSet(e7, false);
    }

    @CheckForNull
    protected E standardHigher(@ParametricNullness E e7) {
        return (E) Iterators.getNext(tailSet(e7, false).iterator(), null);
    }

    @ParametricNullness
    protected E standardLast() {
        return descendingIterator().next();
    }

    @CheckForNull
    protected E standardLower(@ParametricNullness E e7) {
        return (E) Iterators.getNext(headSet(e7, false).descendingIterator(), null);
    }

    @CheckForNull
    protected E standardPollFirst() {
        return (E) Iterators.pollNext(iterator());
    }

    @CheckForNull
    protected E standardPollLast() {
        return (E) Iterators.pollNext(descendingIterator());
    }

    @Beta
    protected NavigableSet<E> standardSubSet(@ParametricNullness E e7, boolean z6, @ParametricNullness E e8, boolean z7) {
        return tailSet(e7, z6).headSet(e8, z7);
    }

    protected SortedSet<E> standardTailSet(@ParametricNullness E e7) {
        return tailSet(e7, true);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> subSet(@ParametricNullness E e7, boolean z6, @ParametricNullness E e8, boolean z7) {
        return delegate().subSet(e7, z6, e8, z7);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> tailSet(@ParametricNullness E e7, boolean z6) {
        return delegate().tailSet(e7, z6);
    }

    @Override // com.google.common.collect.ForwardingSortedSet
    protected SortedSet<E> standardSubSet(@ParametricNullness E e7, @ParametricNullness E e8) {
        return subSet(e7, true, e8, false);
    }
}
