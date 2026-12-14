package com.google.android.libraries.navigation.internal.afd;

import java.util.function.IntPredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ar implements av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IntPredicate f20121a;

    public /* synthetic */ ar(IntPredicate intPredicate) {
        this.f20121a = intPredicate;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.av
    public final /* synthetic */ av a(av avVar) {
        return au.a(this, avVar);
    }

    @Override // java.util.function.IntPredicate
    public final /* bridge */ /* synthetic */ IntPredicate and(IntPredicate intPredicate) {
        return b(intPredicate);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.av
    public final /* synthetic */ av b(IntPredicate intPredicate) {
        return au.b(this, intPredicate);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.av
    public final /* synthetic */ av c() {
        return new as(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.av
    public final /* synthetic */ av d(av avVar) {
        return au.c(this, avVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.av
    public final /* synthetic */ av e(IntPredicate intPredicate) {
        return au.d(this, intPredicate);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.av
    public final /* synthetic */ boolean f(Short sh) {
        return au.k(this, sh);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.av
    public final boolean g(short s6) {
        return this.f20121a.test(s6);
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
        return au.i(this, i7);
    }

    @Override // java.util.function.Predicate
    public final /* synthetic */ Predicate and(Predicate predicate) {
        au.l();
        return null;
    }

    @Override // java.util.function.Predicate, java.util.function.IntPredicate
    public final /* bridge */ /* synthetic */ Predicate negate() {
        return c();
    }

    @Override // java.util.function.Predicate
    public final /* synthetic */ Predicate or(Predicate predicate) {
        au.m();
        return null;
    }

    @Override // java.util.function.Predicate
    public final /* bridge */ /* synthetic */ boolean test(Object obj) {
        return f((Short) obj);
    }
}
