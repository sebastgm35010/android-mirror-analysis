package com.google.android.libraries.navigation.internal.afb;

import java.util.Collection;
import java.util.function.LongPredicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public interface gf extends Collection, Iterable {
    gs a();

    hl b();

    boolean c(long j7);

    @Override // java.util.Collection
    @Deprecated
    boolean contains(Object obj);

    boolean d(gf gfVar);

    boolean e(long j7);

    boolean g(long j7);

    boolean i(LongPredicate longPredicate);

    long[] k();

    @Override // java.util.Collection
    @Deprecated
    Stream parallelStream();

    @Override // java.util.Collection
    @Deprecated
    Stream stream();
}
