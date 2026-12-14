package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class kq extends gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ks f20086a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(ks ksVar, int i7) {
        super(i7);
        this.f20086a = ksVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final int a() {
        ks ksVar = this.f20086a;
        return ksVar.f19624c - ksVar.f19623b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final Object b(int i7) {
        ks ksVar = this.f20086a;
        return ksVar.f20088d.f20089a[ksVar.f19623b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void c(int i7, Object obj) {
        this.f20086a.add(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final void d(int i7) {
        this.f20086a.remove(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void e(int i7, Object obj) {
        this.f20086a.set(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj, java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        ks ksVar = this.f20086a;
        int i7 = ksVar.f19624c - ksVar.f19623b;
        while (true) {
            int i8 = this.f19893b;
            if (i8 >= i7) {
                return;
            }
            ks ksVar2 = this.f20086a;
            Object[] objArr = ksVar2.f20088d.f20089a;
            this.f19893b = i8 + 1;
            this.f19894c = i8;
            consumer.accept(objArr[ksVar2.f19623b + i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ks ksVar = this.f20086a;
        Object[] objArr = ksVar.f20088d.f20089a;
        int i7 = this.f19893b;
        this.f19893b = i7 + 1;
        this.f19894c = i7;
        return objArr[ksVar.f19623b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk, java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        ks ksVar = this.f20086a;
        Object[] objArr = ksVar.f20088d.f20089a;
        int i7 = this.f19893b - 1;
        this.f19893b = i7;
        this.f19894c = i7;
        return objArr[ksVar.f19623b + i7];
    }
}
