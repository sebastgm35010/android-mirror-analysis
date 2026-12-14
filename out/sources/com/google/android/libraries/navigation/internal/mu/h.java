package com.google.android.libraries.navigation.internal.mu;

import android.util.LruCache;

/* JADX INFO: loaded from: classes4.dex */
final class h extends LruCache {
    public h() {
        super(16384);
    }

    @Override // android.util.LruCache
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        return new be(((Integer) obj).intValue());
    }
}
