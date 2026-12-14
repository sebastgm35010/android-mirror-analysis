package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.df;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
final class j extends df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ListIterator f42163a;

    public j(ListIterator listIterator) {
        this.f42163a = listIterator;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.df, com.google.android.libraries.navigation.internal.yc.dd
    protected final /* synthetic */ Iterator a() {
        return this.f42163a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dd, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42163a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.df, java.util.ListIterator
    public final void add(Object obj) {
        ar.r(obj, "this list cannot contain null");
        this.f42163a.add(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.df
    protected final ListIterator b() {
        return this.f42163a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.df, java.util.ListIterator
    public final void set(Object obj) {
        ar.r(obj, "this list cannot contain null");
        this.f42163a.set(obj);
    }
}
