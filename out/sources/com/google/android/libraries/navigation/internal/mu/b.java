package com.google.android.libraries.navigation.internal.mu;

import android.util.LruCache;

/* JADX INFO: loaded from: classes4.dex */
final class b extends LruCache {
    public b() {
        super(16384);
    }

    @Override // android.util.LruCache
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        return new k(((Integer) obj).intValue());
    }
}
