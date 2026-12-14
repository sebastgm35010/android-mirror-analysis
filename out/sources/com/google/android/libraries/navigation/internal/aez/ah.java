package com.google.android.libraries.navigation.internal.aez;

import java.util.function.DoublePredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface ah extends Predicate, DoublePredicate {
    ah a(ah ahVar);

    ah b(DoublePredicate doublePredicate);

    ah c();

    ah d(ah ahVar);

    ah e(DoublePredicate doublePredicate);

    boolean f(float f7);

    @Deprecated
    boolean g(Float f7);
}
