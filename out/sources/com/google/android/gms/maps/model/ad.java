package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class ad implements TileProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TileOverlayOptions f3594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lr.ab f3595b;

    public ad(TileOverlayOptions tileOverlayOptions) {
        this.f3594a = tileOverlayOptions;
        this.f3595b = tileOverlayOptions.f3586a;
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    @Nullable
    public final Tile getTile(int i7, int i8, int i9) {
        try {
            return ((ae) this.f3595b).f3596a.getTile(i7, i8, i9);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
