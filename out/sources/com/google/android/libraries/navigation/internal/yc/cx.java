package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class cx extends da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterable f39812a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx(Iterable iterable, Iterable iterable2) {
        super(iterable);
        this.f39812a = iterable2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f39812a.iterator();
    }
}
