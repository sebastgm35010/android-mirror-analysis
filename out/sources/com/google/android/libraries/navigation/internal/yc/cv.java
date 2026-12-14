package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class cv extends dl implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f39809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue f39810b;

    public cv(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.d(true, "maxSize (%s) must >= 0", 10);
        this.f39810b = new ArrayDeque(10);
        this.f39809a = 10;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dl, com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ Collection aF() {
        return this.f39810b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39810b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        if (size() == 10) {
            this.f39810b.remove();
        }
        this.f39810b.add(obj);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection
    public final boolean addAll(Collection collection) {
        int size = collection.size();
        if (size < 10) {
            return gx.f(this, collection.iterator());
        }
        clear();
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "number to skip cannot be negative");
        return go.f(this, new gn(collection, size - 10));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dl
    protected final Queue b() {
        return this.f39810b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dl, java.util.Queue
    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }
}
