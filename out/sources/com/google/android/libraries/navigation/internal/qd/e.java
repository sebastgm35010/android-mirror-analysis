package com.google.android.libraries.navigation.internal.qd;

import androidx.tracing.Trace;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileProvider;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.nk.d;
import com.google.android.libraries.navigation.internal.nk.e;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.qd.h;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ps.bx f33536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f33537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.qe.i f33538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ k f33539d;

    public e(k kVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, boolean z6, com.google.android.libraries.navigation.internal.qe.i iVar) {
        this.f33536a = bxVar;
        this.f33537b = z6;
        this.f33538c = iVar;
        this.f33539d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f33539d;
        final com.google.android.libraries.navigation.internal.ps.bx bxVar = this.f33536a;
        com.google.android.libraries.navigation.internal.qe.i iVar = this.f33538c;
        com.google.android.libraries.navigation.internal.qe.h hVar = com.google.android.libraries.navigation.internal.qe.h.OK;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ApiTileStore.getFromMemoryCache");
        try {
            com.google.android.libraries.navigation.internal.ps.bw bwVarB = kVar.f33555d.b(bxVar);
            boolean z6 = false;
            if (bwVarB == null) {
                boolean zC = kVar.f33557f.c(bxVar);
                boolean z7 = this.f33537b;
                com.google.android.libraries.navigation.internal.qe.h hVar2 = (!z7 || zC) ? com.google.android.libraries.navigation.internal.qe.h.NOT_FOUND_LOCALLY : com.google.android.libraries.navigation.internal.qe.h.NOT_EXIST;
                if (z7 && zC) {
                    z6 = true;
                }
                hVar = hVar2;
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("ApiTileStore.addTileRequest.notifyTile");
            try {
                kVar.f(bxVar, iVar, com.google.android.libraries.navigation.internal.qe.h.a(hVar, z6), bwVarB);
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("ApiTileStore.addTileRequest.fetchTile");
                if (z6) {
                    try {
                        final com.google.android.libraries.navigation.internal.px.b bVar = kVar.f33556e;
                        final h hVar3 = new h(kVar, bxVar, iVar);
                        bVar.f32954a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.px.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                Tile tile;
                                b bVar2 = bVar;
                                bx bxVar2 = bxVar;
                                d dVarB4 = e.b("ExternalNetworkTileFetcher.fetchTile");
                                try {
                                    if (bVar2.f32955b.add(bxVar2)) {
                                        com.google.android.libraries.navigation.internal.aak.d dVar = bVar2.f32956c;
                                        int i7 = bxVar2.f32586b;
                                        int i8 = bxVar2.f32587c;
                                        int i9 = bxVar2.f32585a;
                                        byte[] bArr = null;
                                        try {
                                            tile = dVar.f7442b.getTile(i7, i8, i9);
                                        } catch (RuntimeException e7) {
                                            p.d(String.format(Locale.US, "Failed to get tile (%d, %d, %d) from TileProvider", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)), e7);
                                            tile = null;
                                        }
                                        if (tile != null) {
                                            int i10 = tile.width;
                                            Tile tile2 = TileProvider.NO_TILE;
                                            bArr = (i10 == tile2.width && tile.height == tile2.height && tile.data == tile2.data) ? new byte[0] : tile.data;
                                        }
                                        bVar2.f32955b.remove(bxVar2);
                                        h hVar4 = hVar3;
                                        if (bArr != null) {
                                            hVar4.b(bArr);
                                        } else {
                                            hVar4.a();
                                        }
                                    }
                                    if (dVarB4 != null) {
                                        Trace.endSection();
                                    }
                                } catch (Throwable th) {
                                    if (dVarB4 != null) {
                                        try {
                                            Trace.endSection();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            }
                        });
                    } catch (Throwable th) {
                        if (dVarB3 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                if (dVarB3 != null) {
                }
            } finally {
                if (dVarB2 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }
}
