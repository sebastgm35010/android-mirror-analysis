package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class gl extends da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterable f39941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ya.aa f39942b;

    public gl(Iterable iterable, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        this.f39941a = iterable;
        this.f39942b = aaVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return gx.d(this.f39941a.iterator(), this.f39942b);
    }
}
