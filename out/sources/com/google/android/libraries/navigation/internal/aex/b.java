package com.google.android.libraries.navigation.internal.aex;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements ak {
    protected b() {
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak, com.google.android.libraries.navigation.internal.aex.ap
    public /* synthetic */ Byte a() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak
    public /* synthetic */ void b(ah ahVar) {
        throw null;
    }

    @Override // java.util.PrimitiveIterator
    public /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        b((ah) obj);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        aj.d(this, consumer);
    }
}
