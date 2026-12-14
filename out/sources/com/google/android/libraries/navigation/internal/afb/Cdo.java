package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.afb.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
final class Cdo extends ds implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19424a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cdo(du duVar) {
        super(duVar);
        this.f19424a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gb
    public final long a() {
        return this.f19424a.f19435a[h()];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ds
    public final /* bridge */ /* synthetic */ void aP(Object obj, int i7) {
        ((LongConsumer) obj).accept(this.f19424a.f19435a[i7]);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        d((Long) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ Long b() {
        return ga.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void c(long j7) {
        gz.g();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void d(Long l6) {
        gz.c(this, l6);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void e(long j7) {
        gz.h();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void f(Long l6) {
        gz.e(this, l6);
    }

    @Override // java.util.Iterator, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        gr.c(this, consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfLong
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        return this.f19424a.f19435a[g()];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Long) obj);
    }

    @Override // java.util.PrimitiveIterator.OfLong
    public final /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        super.forEachRemaining((Object) longConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha, java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }
}
