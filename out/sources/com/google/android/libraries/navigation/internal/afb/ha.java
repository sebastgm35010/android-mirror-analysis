package com.google.android.libraries.navigation.internal.afb;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public interface ha extends ListIterator, gb {
    @Deprecated
    Long b();

    void c(long j7);

    @Deprecated
    void d(Long l6);

    void e(long j7);

    @Deprecated
    void f(Long l6);

    @Override // java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    @Deprecated
    Long next();

    @Override // java.util.ListIterator, java.util.Iterator
    void remove();
}
