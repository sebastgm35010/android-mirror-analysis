package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends v implements hi {
    protected w() {
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ gs iterator() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public /* synthetic */ hl spliterator() {
        throw null;
    }

    public /* bridge */ /* synthetic */ Comparator comparator() {
        return null;
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object first() {
        return q();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return n((Long) obj);
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object last() {
        return r();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract gb iterator();

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final /* synthetic */ hi n(Long l6) {
        return v();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final /* synthetic */ hi o(Long l6, Long l7) {
        return w();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final /* synthetic */ hi p(Long l6) {
        return x();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final /* synthetic */ Long q() {
        return Long.valueOf(s());
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final /* synthetic */ Long r() {
        return Long.valueOf(t());
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return o((Long) obj, (Long) obj2);
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
        return p((Long) obj);
    }
}
