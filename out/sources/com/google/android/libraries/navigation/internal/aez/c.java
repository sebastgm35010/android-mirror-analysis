package com.google.android.libraries.navigation.internal.aez;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class c implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18989a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f18990b;

    public c(e eVar) {
        this.f18990b = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    public final float a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        float[] fArr = this.f18990b.f18995a;
        int i7 = this.f18989a;
        this.f18989a = i7 + 1;
        return fArr[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    public final /* synthetic */ Float b() {
        return u.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void forEachRemaining(s sVar) {
        u.c(this, sVar);
    }

    @Override // java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        forEachRemaining((s) obj);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18989a < this.f18990b.f18996b;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return b();
    }

    @Override // java.util.Iterator
    public final void remove() {
        e eVar = this.f18990b;
        int i7 = eVar.f18996b;
        eVar.f18996b = i7 - 1;
        int i8 = this.f18989a;
        int i9 = i8 - 1;
        this.f18989a = i9;
        float[] fArr = eVar.f18995a;
        System.arraycopy(fArr, i8, fArr, i9, i7 - i8);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        u.e(this, consumer);
    }
}
