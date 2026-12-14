package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends ad implements NavigableSet {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ ae f39719f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(ae aeVar, Object obj, NavigableSet navigableSet, y yVar) {
        super(aeVar, obj, navigableSet, yVar);
        this.f39719f = aeVar;
    }

    private final NavigableSet f(NavigableSet navigableSet) {
        y yVar = this.f40238c;
        if (yVar == null) {
            yVar = this;
        }
        return new ab(this.f39719f, this.f40236a, navigableSet, yVar);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return e().ceiling(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.libraries.navigation.internal.yc.ad
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final NavigableSet e() {
        return (NavigableSet) super.e();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return new x(this, e().descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return f(e().descendingSet());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return e().floor(obj);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z6) {
        return f(e().headSet(obj, z6));
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return e().higher(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return e().lower(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return gx.c(iterator());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return gx.c(descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z6, Object obj2, boolean z7) {
        return f(e().subSet(obj, z6, obj2, z7));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z6) {
        return f(e().tailSet(obj, z6));
    }
}
