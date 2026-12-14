package com.google.android.gms.maps.model;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UrlTileProvider implements TileProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3593b;

    public UrlTileProvider(int i7, int i8) {
        this.f3592a = i7;
        this.f3593b = i8;
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    public final Tile getTile(int i7, int i8, int i9) {
        URL tileUrl = getTileUrl(i7, i8, i9);
        if (tileUrl == null) {
            return TileProvider.NO_TILE;
        }
        try {
            InputStream inputStreamOpenStream = tileUrl.openStream();
            try {
                int i10 = this.f3592a;
                int i11 = this.f3593b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int i12 = inputStreamOpenStream.read(bArr);
                    if (i12 == -1) {
                        Tile tile = new Tile(i10, i11, byteArrayOutputStream.toByteArray());
                        inputStreamOpenStream.close();
                        return tile;
                    }
                    byteArrayOutputStream.write(bArr, 0, i12);
                    return null;
                }
            } catch (Throwable th) {
                if (inputStreamOpenStream != null) {
                    try {
                        inputStreamOpenStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public abstract URL getTileUrl(int i7, int i8, int i9);
}
