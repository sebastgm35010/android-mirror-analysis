package com.google.android.libraries.navigation.internal.aez;

import java.util.Objects;
import java.util.function.DoublePredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ag {
    public static ah a(final ah ahVar, final ah ahVar2) {
        Objects.requireNonNull(ahVar2);
        return new ah() { // from class: com.google.android.libraries.navigation.internal.aez.ab
            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah a(ah ahVar3) {
                return ag.a(this, ahVar3);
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
            public final /* synthetic */ ah d(ah ahVar3) {
                return ag.c(this, ahVar3);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah e(DoublePredicate doublePredicate) {
                return ag.d(this, doublePredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final boolean f(float f7) {
                return ahVar.f(f7) && ahVar2.f(f7);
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
            public final /* synthetic */ Predicate and(Predicate predicate) {
                ag.l();
                return null;
            }

            @Override // java.util.function.Predicate, java.util.function.DoublePredicate
            public final /* bridge */ /* synthetic */ Predicate negate() {
                return c();
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate or(Predicate predicate) {
                ag.m();
                return null;
            }

            @Override // java.util.function.Predicate
            public final /* bridge */ /* synthetic */ boolean test(Object obj) {
                return g((Float) obj);
            }
        };
    }

    public static ah b(ah ahVar, DoublePredicate doublePredicate) {
        ah adVar;
        if (doublePredicate instanceof ah) {
            adVar = (ah) doublePredicate;
        } else {
            Objects.requireNonNull(doublePredicate);
            adVar = new ad(doublePredicate);
        }
        return ahVar.a(adVar);
    }

    public static ah c(final ah ahVar, final ah ahVar2) {
        Objects.requireNonNull(ahVar2);
        return new ah() { // from class: com.google.android.libraries.navigation.internal.aez.ae
            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah a(ah ahVar3) {
                return ag.a(this, ahVar3);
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
            public final /* synthetic */ ah d(ah ahVar3) {
                return ag.c(this, ahVar3);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final /* synthetic */ ah e(DoublePredicate doublePredicate) {
                return ag.d(this, doublePredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.ah
            public final boolean f(float f7) {
                return ahVar.f(f7) || ahVar2.f(f7);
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
            public final /* synthetic */ Predicate and(Predicate predicate) {
                ag.l();
                return null;
            }

            @Override // java.util.function.Predicate, java.util.function.DoublePredicate
            public final /* bridge */ /* synthetic */ Predicate negate() {
                return c();
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate or(Predicate predicate) {
                ag.m();
                return null;
            }

            @Override // java.util.function.Predicate
            public final /* bridge */ /* synthetic */ boolean test(Object obj) {
                return g((Float) obj);
            }
        };
    }

    public static ah d(ah ahVar, DoublePredicate doublePredicate) {
        ah adVar;
        if (doublePredicate instanceof ah) {
            adVar = (ah) doublePredicate;
        } else {
            Objects.requireNonNull(doublePredicate);
            adVar = new ad(doublePredicate);
        }
        return ahVar.d(adVar);
    }

    @Deprecated
    public static boolean i(ah ahVar, double d7) {
        return ahVar.f(com.google.android.libraries.navigation.internal.aew.f.b(d7));
    }

    @Deprecated
    public static boolean j(ah ahVar, Float f7) {
        return ahVar.f(f7.floatValue());
    }

    @Deprecated
    public static void l() {
        af.a();
    }

    @Deprecated
    public static void m() {
        af.a();
    }
}
