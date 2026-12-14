package com.google.android.libraries.navigation.internal.afb;

import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ah extends com.google.android.libraries.navigation.internal.aey.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f19298a;

    public ah(ai aiVar) {
        this.f19298a = aiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    /* JADX INFO: renamed from: a */
    public final com.google.android.libraries.navigation.internal.aey.q iterator() {
        return new af(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.aey.aa spliterator() {
        return new ag(this, 0, this.f19298a.f19301d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19298a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    public final boolean e(double d7) {
        return this.f19298a.q(d7);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new af(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19298a.f19301d;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
