package com.google.android.libraries.navigation.internal.afa;

import java.util.Collection;
import java.util.function.IntPredicate;
import java.util.stream.Stream;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.afa.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public interface Cdo extends Collection, Iterable {
    eh a();

    fg b();

    boolean c(int i7);

    @Override // java.util.Collection
    @Deprecated
    boolean contains(Object obj);

    boolean e(Cdo cdo);

    boolean f(int i7);

    boolean h(int i7);

    boolean j(IntPredicate intPredicate);

    int[] l();

    @Override // java.util.Collection
    @Deprecated
    Stream parallelStream();

    @Override // java.util.Collection
    @Deprecated
    Stream stream();
}
