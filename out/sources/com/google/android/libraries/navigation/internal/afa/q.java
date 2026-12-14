package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q extends p implements fd {
    protected q() {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ eh iterator() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public /* synthetic */ fg spliterator() {
        throw null;
    }

    public /* bridge */ /* synthetic */ Comparator comparator() {
        return null;
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object first() {
        return r();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return o((Integer) obj);
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object last() {
        return s();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract dk iterator();

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final /* synthetic */ fd o(Integer num) {
        return w();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final /* synthetic */ fd p(Integer num, Integer num2) {
        return x();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final /* synthetic */ fd q(Integer num) {
        return y();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final /* synthetic */ Integer r() {
        return Integer.valueOf(t());
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final /* synthetic */ Integer s() {
        return Integer.valueOf(u());
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return p((Integer) obj, (Integer) obj2);
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
        return q((Integer) obj);
    }
}
