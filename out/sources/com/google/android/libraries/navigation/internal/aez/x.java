package com.google.android.libraries.navigation.internal.aez;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final v f19005a;

    public x(v vVar) {
        this.f19005a = vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    public final float a() {
        return this.f19005a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    public final /* synthetic */ Float b() {
        return u.a(this);
    }

    @Override // java.util.PrimitiveIterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void forEachRemaining(s sVar) {
        this.f19005a.forEachRemaining(sVar);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19005a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return b();
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v, java.util.Iterator
    @Deprecated
    public final void forEachRemaining(Consumer consumer) {
        this.f19005a.forEachRemaining(consumer);
    }
}
