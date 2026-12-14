package com.google.android.libraries.navigation.internal.aez;

import java.util.Collection;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public interface l extends Collection, Iterable {
    v a();

    ao b();

    boolean c(float f7);

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.aez.l
    @Deprecated
    boolean contains(Object obj);

    boolean e(float f7);

    boolean g(float f7);

    boolean i(ah ahVar);

    @Override // com.google.android.libraries.navigation.internal.aez.l
    @Deprecated
    Stream parallelStream();

    @Override // com.google.android.libraries.navigation.internal.aez.l
    @Deprecated
    Stream stream();
}
