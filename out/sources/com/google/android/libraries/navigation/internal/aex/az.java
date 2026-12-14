package com.google.android.libraries.navigation.internal.aex;

import java.util.function.IntPredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface az extends Predicate, IntPredicate {
    az a(az azVar);

    az b(IntPredicate intPredicate);

    az c();

    az d(az azVar);

    az e(IntPredicate intPredicate);

    boolean f(byte b7);

    @Deprecated
    boolean g(Byte b7);
}
