package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class cz extends da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterable[] f39814a;

    public cz(Iterable[] iterableArr) {
        this.f39814a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gt(new cy(this, this.f39814a.length));
    }
}
