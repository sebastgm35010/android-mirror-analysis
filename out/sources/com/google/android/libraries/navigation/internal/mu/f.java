package com.google.android.libraries.navigation.internal.mu;

import android.util.LruCache;

/* JADX INFO: loaded from: classes4.dex */
final class f extends LruCache {
    public f() {
        super(16384);
    }

    @Override // android.util.LruCache
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        return new as(((Integer) obj).intValue());
    }
}
