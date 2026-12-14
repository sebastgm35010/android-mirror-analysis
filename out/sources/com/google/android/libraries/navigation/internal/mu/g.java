package com.google.android.libraries.navigation.internal.mu;

import android.util.LruCache;

/* JADX INFO: loaded from: classes4.dex */
final class g extends LruCache {
    public g() {
        super(16384);
    }

    @Override // android.util.LruCache
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        j jVar = new j(((Integer) obj).intValue());
        return new i(new Object[]{jVar}, jVar);
    }
}
