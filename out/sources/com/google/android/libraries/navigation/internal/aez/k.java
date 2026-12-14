package com.google.android.libraries.navigation.internal.aez;

import java.util.function.DoublePredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k {
    @Deprecated
    public static boolean a(l lVar, final Predicate predicate) {
        return lVar.i(predicate instanceof ah ? (ah) predicate : new ah() { // from class: com.google.android.libraries.navigation.internal.aez.i
            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah a(ah ahVar) {
                return ag.a(this, ahVar);
            }

            @Override // java.util.function.DoublePredicate
            public final /* bridge */ /* synthetic */ DoublePredicate and(DoublePredicate doublePredicate) {
                return b(doublePredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah b(DoublePredicate doublePredicate) {
                return ag.b(this, doublePredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah c() {
                return new ac(this);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah d(ah ahVar) {
                return ag.c(this, ahVar);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah e(DoublePredicate doublePredicate) {
                return ag.d(this, doublePredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final boolean f(float f7) {
                return predicate.test(Float.valueOf(com.google.android.libraries.navigation.internal.aew.f.b(f7)));
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ boolean g(Float f7) {
                return ag.j(this, f7);
            }

            @Override // java.util.function.Predicate, java.util.function.DoublePredicate
            public final /* bridge */ /* synthetic */ DoublePredicate negate() {
                return c();
            }

            @Override // java.util.function.DoublePredicate
            public final /* bridge */ /* synthetic */ DoublePredicate or(DoublePredicate doublePredicate) {
                return e(doublePredicate);
            }

            @Override // java.util.function.DoublePredicate
            public final /* synthetic */ boolean test(double d7) {
                return ag.i(this, d7);
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate and(Predicate predicate2) {
                ag.l();
                return null;
            }

            @Override // java.util.function.Predicate, java.util.function.DoublePredicate
            public final /* bridge */ /* synthetic */ Predicate negate() {
                return c();
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate or(Predicate predicate2) {
                ag.m();
                return null;
            }

            @Override // java.util.function.Predicate
            public final /* bridge */ /* synthetic */ boolean test(Object obj) {
                return g((Float) obj);
            }
        });
    }
}
