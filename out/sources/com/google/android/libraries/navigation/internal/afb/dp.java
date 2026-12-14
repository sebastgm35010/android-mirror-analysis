package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class dp extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19425a;

    public dp(du duVar) {
        this.f19425a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.w, com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new hr(iterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19425a), 337);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19425a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.w, java.util.SortedSet
    public final /* bridge */ /* synthetic */ Comparator comparator() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19425a.c(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v
    public final boolean l(long j7) {
        du duVar = this.f19425a;
        int i7 = duVar.f19445k;
        duVar.b(j7);
        return this.f19425a.f19445k != i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final long s() {
        du duVar = this.f19425a;
        if (duVar.f19445k != 0) {
            return duVar.f19435a[duVar.f19439e];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19425a.f19445k;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.w, com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final long t() {
        du duVar = this.f19425a;
        if (duVar.f19445k != 0) {
            return duVar.f19435a[duVar.f19440f];
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.w
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final ha iterator() {
        return new Cdo(this.f19425a);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final hi v() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final hi w() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hi
    public final hi x() {
        throw new UnsupportedOperationException();
    }
}
