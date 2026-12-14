package com.google.android.apps.gmm.offline.tilefetcher;

import com.google.android.libraries.navigation.internal.yc.ev;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2748a;

    public d(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f2748a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final TileSourcesProvider a() {
        SnaptileTileSourceFactory snaptileTileSourceFactory = (SnaptileTileSourceFactory) this.f2748a.a();
        ev evVar = new ev();
        evVar.e(f.f2750a, snaptileTileSourceFactory);
        return new TileSourcesProvider(evVar.d());
    }
}
