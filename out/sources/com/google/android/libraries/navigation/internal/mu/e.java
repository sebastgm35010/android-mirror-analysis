package com.google.android.libraries.navigation.internal.mu;

import android.util.LruCache;

/* JADX INFO: loaded from: classes4.dex */
final class e extends LruCache {
    public e() {
        super(16384);
    }

    @Override // android.util.LruCache
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        return new af(((Integer) obj).intValue());
    }
}
