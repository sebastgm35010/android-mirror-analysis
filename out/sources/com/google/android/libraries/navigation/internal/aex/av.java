package com.google.android.libraries.navigation.internal.aex;

import java.util.function.IntPredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class av implements az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IntPredicate f18920a;

    public /* synthetic */ av(IntPredicate intPredicate) {
        this.f18920a = intPredicate;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.az
    public final /* synthetic */ az a(az azVar) {
        return ay.a(this, azVar);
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
    public final /* synthetic */ az d(az azVar) {
        return ay.c(this, azVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.az
    public final /* synthetic */ az e(IntPredicate intPredicate) {
        return ay.d(this, intPredicate);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.az
    public final boolean f(byte b7) {
        return this.f18920a.test(b7);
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
}
