package com.google.android.libraries.navigation.internal.aau;

import android.util.LruCache;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class a extends LruCache {
    public a(int i7) {
        super(i7);
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z6, Object obj, Object obj2, Object obj3) {
        b bVar = (b) obj2;
        b bVar2 = (b) obj3;
        if (bVar == null || bVar2 != null) {
            return;
        }
        bVar.f8338a.delete();
    }
}
