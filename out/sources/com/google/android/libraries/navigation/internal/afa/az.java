package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class az extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ be f19065a;

    public az(be beVar) {
        this.f19065a = beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new fn(iterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19065a), 337);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19065a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, java.util.SortedSet
    public final /* bridge */ /* synthetic */ Comparator comparator() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        return this.f19065a.c(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p
    public final boolean m(int i7) {
        be beVar = this.f19065a;
        int i8 = beVar.f19085k;
        beVar.b(i7);
        return this.f19065a.f19085k != i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19065a.f19085k;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final int t() {
        be beVar = this.f19065a;
        if (beVar.f19085k != 0) {
            return beVar.f19075a[beVar.f19079e];
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final int u() {
        be beVar = this.f19065a;
        if (beVar.f19085k != 0) {
            return beVar.f19075a[beVar.f19080f];
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final et iterator() {
        return new ay(this.f19065a);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final fd w() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final fd x() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final fd y() {
        throw new UnsupportedOperationException();
    }
}
