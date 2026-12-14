package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fw extends gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fy f19875a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw(fy fyVar, int i7) {
        super(i7);
        this.f19875a = fyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final int a() {
        fy fyVar = this.f19875a;
        return fyVar.f20107c - fyVar.f20106b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final Object b(int i7) {
        fy fyVar = this.f19875a;
        return fyVar.f19877d.f19878a[fyVar.f20106b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void c(int i7, Object obj) {
        this.f19875a.add(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj
    protected final void d(int i7) {
        this.f19875a.remove(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk
    protected final void e(int i7, Object obj) {
        this.f19875a.set(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj, java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        fy fyVar = this.f19875a;
        int i7 = fyVar.f20107c - fyVar.f20106b;
        while (true) {
            int i8 = this.f19893b;
            if (i8 >= i7) {
                return;
            }
            fy fyVar2 = this.f19875a;
            Object[] objArr = fyVar2.f19877d.f19878a;
            this.f19893b = i8 + 1;
            this.f19894c = i8;
            consumer.accept(objArr[fyVar2.f20106b + i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gj, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        fy fyVar = this.f19875a;
        Object[] objArr = fyVar.f19877d.f19878a;
        int i7 = this.f19893b;
        this.f19893b = i7 + 1;
        this.f19894c = i7;
        return objArr[fyVar.f20106b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gk, java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        fy fyVar = this.f19875a;
        Object[] objArr = fyVar.f19877d.f19878a;
        int i7 = this.f19893b - 1;
        this.f19893b = i7;
        this.f19894c = i7;
        return objArr[fyVar.f20106b + i7];
    }
}
