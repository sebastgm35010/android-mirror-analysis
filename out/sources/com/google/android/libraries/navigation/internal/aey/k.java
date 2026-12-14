package com.google.android.libraries.navigation.internal.aey;

import java.util.Collection;
import java.util.function.DoublePredicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public interface k extends Collection, Iterable {
    q a();

    aa b();

    boolean c(double d7);

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.aey.k
    @Deprecated
    boolean contains(Object obj);

    boolean e(double d7);

    boolean g(double d7);

    boolean i(DoublePredicate doublePredicate);

    @Override // com.google.android.libraries.navigation.internal.aey.k
    @Deprecated
    Stream parallelStream();

    @Override // com.google.android.libraries.navigation.internal.aey.k
    @Deprecated
    Stream stream();
}
