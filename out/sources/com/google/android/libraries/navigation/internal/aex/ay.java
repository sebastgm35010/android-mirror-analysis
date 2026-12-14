package com.google.android.libraries.navigation.internal.aex;

import java.util.Objects;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ay {
    public static az a(final az azVar, final az azVar2) {
        Objects.requireNonNull(azVar2);
        return new az() { // from class: com.google.android.libraries.navigation.internal.aex.aw
            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az a(az azVar3) {
                return ay.a(this, azVar3);
            }

            @Override // java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate and(IntPredicate intPredicate) {
                return b(intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az b(IntPredicate intPredicate) {
                return ay.b(this, intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az c() {
                return new au(this);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az d(az azVar3) {
                return ay.c(this, azVar3);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az e(IntPredicate intPredicate) {
                return ay.d(this, intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final boolean f(byte b7) {
                return azVar.f(b7) && azVar2.f(b7);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ boolean g(Byte b7) {
                return ay.j(this, b7);
            }

            @Override // java.util.function.Predicate, java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate negate() {
                return c();
            }

            @Override // java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate or(IntPredicate intPredicate) {
                return e(intPredicate);
            }

            @Override // java.util.function.IntPredicate
            public final /* synthetic */ boolean test(int i7) {
                return ay.i(this, i7);
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate and(Predicate predicate) {
                ay.l();
                return null;
            }

            @Override // java.util.function.Predicate, java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ Predicate negate() {
                return c();
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate or(Predicate predicate) {
                ay.m();
                return null;
            }

            @Override // java.util.function.Predicate
            public final /* bridge */ /* synthetic */ boolean test(Object obj) {
                return g((Byte) obj);
            }
        };
    }

    public static az b(az azVar, IntPredicate intPredicate) {
        az avVar;
        if (intPredicate instanceof az) {
            avVar = (az) intPredicate;
        } else {
            Objects.requireNonNull(intPredicate);
            avVar = new av(intPredicate);
        }
        return azVar.a(avVar);
    }

    public static az c(final az azVar, final az azVar2) {
        Objects.requireNonNull(azVar2);
        return new az() { // from class: com.google.android.libraries.navigation.internal.aex.at
            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az a(az azVar3) {
                return ay.a(this, azVar3);
            }

            @Override // java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate and(IntPredicate intPredicate) {
                return b(intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az b(IntPredicate intPredicate) {
                return ay.b(this, intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az c() {
                return new au(this);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az d(az azVar3) {
                return ay.c(this, azVar3);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az e(IntPredicate intPredicate) {
                return ay.d(this, intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final boolean f(byte b7) {
                return azVar.f(b7) || azVar2.f(b7);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ boolean g(Byte b7) {
                return ay.j(this, b7);
            }

            @Override // java.util.function.Predicate, java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate negate() {
                return c();
            }

            @Override // java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate or(IntPredicate intPredicate) {
                return e(intPredicate);
            }

            @Override // java.util.function.IntPredicate
            public final /* synthetic */ boolean test(int i7) {
                return ay.i(this, i7);
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate and(Predicate predicate) {
                ay.l();
                return null;
            }

            @Override // java.util.function.Predicate, java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ Predicate negate() {
                return c();
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate or(Predicate predicate) {
                ay.m();
                return null;
            }

            @Override // java.util.function.Predicate
            public final /* bridge */ /* synthetic */ boolean test(Object obj) {
                return g((Byte) obj);
            }
        };
    }

    public static az d(az azVar, IntPredicate intPredicate) {
        az avVar;
        if (intPredicate instanceof az) {
            avVar = (az) intPredicate;
        } else {
            Objects.requireNonNull(intPredicate);
            avVar = new av(intPredicate);
        }
        return azVar.d(avVar);
    }

    @Deprecated
    public static boolean i(az azVar, int i7) {
        return azVar.f(com.google.android.libraries.navigation.internal.aew.f.a(i7));
    }

    @Deprecated
    public static boolean j(az azVar, Byte b7) {
        return azVar.f(b7.byteValue());
    }

    @Deprecated
    public static void l() {
        ax.a();
    }

    @Deprecated
    public static void m() {
        ax.a();
    }
}
