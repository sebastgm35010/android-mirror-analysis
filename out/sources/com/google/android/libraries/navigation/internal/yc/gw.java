package com.google.android.libraries.navigation.internal.yc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class gw extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f39962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39963b;

    public gw(Object obj) {
        this.f39962a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f39963b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f39963b) {
            throw new NoSuchElementException();
        }
        this.f39963b = true;
        return this.f39962a;
    }
}
