package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
final class mk extends dn implements NavigableSet, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NavigableSet f40181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SortedSet f40182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient mk f40183c;

    public mk(NavigableSet navigableSet) {
        com.google.android.libraries.navigation.internal.ya.ar.q(navigableSet);
        this.f40181a = navigableSet;
        this.f40182b = Collections.unmodifiableSortedSet(navigableSet);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm, com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ Collection aF() {
        return this.f40182b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f40182b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dn, com.google.android.libraries.navigation.internal.yc.dm
    /* JADX INFO: renamed from: b */
    protected final /* synthetic */ Set aF() {
        return this.f40182b;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return this.f40181a.ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return gx.a(this.f40181a.descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        mk mkVar = this.f40183c;
        if (mkVar != null) {
            return mkVar;
        }
        mk mkVar2 = new mk(this.f40181a.descendingSet());
        this.f40183c = mkVar2;
        mkVar2.f40183c = this;
        return mkVar2;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return this.f40181a.floor(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dn
    protected final SortedSet h() {
        return this.f40182b;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z6) {
        return ml.g(this.f40181a.headSet(obj, z6));
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return this.f40181a.higher(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return this.f40181a.lower(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z6, Object obj2, boolean z7) {
        return ml.g(this.f40181a.subSet(obj, z6, obj2, z7));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z6) {
        return ml.g(this.f40181a.tailSet(obj, z6));
    }
}
