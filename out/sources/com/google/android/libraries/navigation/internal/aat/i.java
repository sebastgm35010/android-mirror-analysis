package com.google.android.libraries.navigation.internal.aat;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.libraries.navigation.internal.aad.ah;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aad.u;
import com.google.android.libraries.navigation.internal.aad.z;
import com.google.android.libraries.navigation.internal.aae.q;
import com.google.android.libraries.navigation.internal.aeg.aq;
import com.google.android.libraries.navigation.internal.aeg.aw;
import com.google.android.libraries.navigation.internal.aeg.bd;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8299a = "i";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f8300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    h f8302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    k f8303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f8304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q f8305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f8306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f8307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f8308j;

    public i(f fVar, q qVar, Runnable runnable) {
        Executor executorA = ah.a();
        z zVar = z.f6127a;
        a aVar = a.f8286b;
        s.k(fVar, "tileCache");
        this.f8304f = fVar;
        s.k(qVar, "drd");
        this.f8305g = qVar;
        s.k(runnable, "reportNetworkSuccessfulRunnable");
        this.f8306h = runnable;
        this.f8307i = executorA;
        s.k(zVar, "uiThreadChecker");
        this.f8300b = zVar;
        s.k(aVar, "depthMapParser");
        this.f8308j = aVar;
        synchronized (this) {
            this.f8301c = false;
            this.f8302d = null;
            this.f8303e = null;
        }
    }

    @VisibleForTesting
    static final com.google.android.libraries.navigation.internal.aas.a f(bd bdVar) {
        com.google.android.libraries.navigation.internal.aas.c[] cVarArr;
        byte[][] bArr;
        com.google.android.libraries.navigation.internal.aas.b[] bVarArr;
        byte[][] bArr2;
        com.google.android.libraries.navigation.internal.aas.a aVar;
        aw awVar = bdVar.f17801g;
        if (awVar == null) {
            awVar = aw.f17768a;
        }
        byte[] bArrB = awVar.f17771c.B();
        aw awVar2 = bdVar.f17801g;
        if (awVar2 == null) {
            awVar2 = aw.f17768a;
        }
        byte[] bArrB2 = awVar2.f17772d.B();
        if (bArrB == null || bArrB2 == null) {
            if (p.f(a.f8285a, 5)) {
                Arrays.toString(bArrB);
                Arrays.toString(bArrB2);
            }
            return com.google.android.libraries.navigation.internal.aas.a.f8268b;
        }
        try {
            b bVarA = a.a(bArrB);
            int unsignedByte = bVarA.readUnsignedByte();
            if (unsignedByte != 8) {
                throw new IOException(com.google.android.libraries.navigation.internal.b.b.b(unsignedByte, "DepthMap has unexpected header size: "));
            }
            int unsignedShort = bVarA.readUnsignedShort();
            int unsignedShort2 = bVarA.readUnsignedShort();
            int unsignedShort3 = bVarA.readUnsignedShort();
            int unsignedByte2 = bVarA.readUnsignedByte();
            if (unsignedByte2 != 8) {
                throw new IOException(com.google.android.libraries.navigation.internal.b.b.b(unsignedByte2, "DepthMap has unexpected plane indices offset: "));
            }
            if (unsignedShort <= 1 || unsignedShort2 == 0 || unsignedShort3 == 0) {
                throw new IOException(String.format("No plane data! [numPlanes,width,height]=[%s,%s,%s]", Integer.valueOf(unsignedShort), Integer.valueOf(unsignedShort2), Integer.valueOf(unsignedShort3)));
            }
            byte[] bArr3 = new byte[unsignedShort2 * unsignedShort3];
            bVarA.readFully(bArr3);
            byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, unsignedShort2, unsignedShort3);
            for (int i7 = 0; i7 < unsignedShort2; i7++) {
                for (int i8 = 0; i8 < unsignedShort3; i8++) {
                    bArr4[i7][i8] = bArr3[(i8 * unsignedShort2) + i7];
                }
            }
            com.google.android.libraries.navigation.internal.aas.c[] cVarArr2 = new com.google.android.libraries.navigation.internal.aas.c[unsignedShort];
            for (int i9 = 0; i9 < 4; i9++) {
                bVarA.readFloat();
            }
            cVarArr2[0] = null;
            for (int i10 = 1; i10 < unsignedShort; i10++) {
                cVarArr2[i10] = new com.google.android.libraries.navigation.internal.aas.c(bVarA.readFloat(), bVarA.readFloat(), bVarA.readFloat(), bVarA.readFloat());
            }
            com.google.android.libraries.navigation.internal.aad.q qVar = new com.google.android.libraries.navigation.internal.aad.q(bArr4, cVarArr2);
            bArr = (byte[][]) qVar.f6118a;
            cVarArr = (com.google.android.libraries.navigation.internal.aas.c[]) qVar.f6119b;
            try {
                b bVarA2 = a.a(bArrB2);
                int unsignedByte3 = bVarA2.readUnsignedByte();
                if (unsignedByte3 != 8) {
                    throw new IOException(com.google.android.libraries.navigation.internal.b.b.b(unsignedByte3, "PanoMap has unexpected header size: "));
                }
                int unsignedShort4 = bVarA2.readUnsignedShort();
                int unsignedShort5 = bVarA2.readUnsignedShort();
                int unsignedShort6 = bVarA2.readUnsignedShort();
                int unsignedByte4 = bVarA2.readUnsignedByte();
                if (unsignedByte4 != 8) {
                    throw new IOException(com.google.android.libraries.navigation.internal.b.b.b(unsignedByte4, "PanoMap has unexpected pano indices offset: "));
                }
                if (unsignedShort4 <= 1 || unsignedShort5 == 0 || unsignedShort6 == 0) {
                    throw new IOException(String.format("No pano data! [numPanos,width,height]=[%s,%s,%s]", Integer.valueOf(unsignedShort4), Integer.valueOf(unsignedShort5), Integer.valueOf(unsignedShort6)));
                }
                byte[] bArr5 = new byte[unsignedShort5 * unsignedShort6];
                bVarA2.readFully(bArr5);
                byte[][] bArr6 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, unsignedShort5, unsignedShort6);
                for (int i11 = 0; i11 < unsignedShort5; i11++) {
                    for (int i12 = 0; i12 < unsignedShort6; i12++) {
                        bArr6[i11][i12] = bArr5[(i12 * unsignedShort5) + i11];
                    }
                }
                String[] strArr = new String[unsignedShort4];
                strArr[0] = null;
                byte[] bArr7 = new byte[22];
                for (int i13 = 1; i13 < unsignedShort4; i13++) {
                    bVarA2.readFully(bArr7);
                    strArr[i13] = new String(bArr7);
                }
                com.google.android.libraries.navigation.internal.aas.b[] bVarArr2 = new com.google.android.libraries.navigation.internal.aas.b[unsignedShort4];
                bVarArr2[0] = null;
                for (int i14 = 1; i14 < unsignedShort4; i14++) {
                    bVarArr2[i14] = new com.google.android.libraries.navigation.internal.aas.b(strArr[i14], bVarA2.readFloat(), bVarA2.readFloat());
                }
                com.google.android.libraries.navigation.internal.aad.q qVar2 = new com.google.android.libraries.navigation.internal.aad.q(bArr6, bVarArr2);
                bArr2 = (byte[][]) qVar2.f6118a;
                bVarArr = (com.google.android.libraries.navigation.internal.aas.b[]) qVar2.f6119b;
                if (bArr != null && bArr2 != null) {
                    s.k(cVarArr, "planes");
                    s.k(bVarArr, "panos");
                    aVar = new com.google.android.libraries.navigation.internal.aas.a(bArr, cVarArr, bArr2, bVarArr);
                } else if (bArr != null) {
                    s.k(cVarArr, "planes");
                    aVar = new com.google.android.libraries.navigation.internal.aas.a(bArr, cVarArr, null, null);
                } else if (bArr2 != null) {
                    s.k(bVarArr, "panos");
                    aVar = new com.google.android.libraries.navigation.internal.aas.a(null, null, bArr2, bVarArr);
                } else {
                    aVar = com.google.android.libraries.navigation.internal.aas.a.f8268b;
                }
                p.f(a.f8285a, 4);
                return aVar;
            } catch (IOException | RuntimeException unused) {
                p.f(a.f8285a, 6);
                bVarArr = null;
                bArr2 = null;
            }
        } catch (IOException | RuntimeException unused2) {
            p.f(a.f8285a, 6);
            cVarArr = null;
            bArr = null;
        }
    }

    public final void a(@Nullable String str, @Nullable LatLng latLng, @Nullable Integer num, @Nullable StreetViewSource streetViewSource) {
        String str2 = f8299a;
        p.f(str2, 4);
        synchronized (this) {
            try {
                if (this.f8301c) {
                    return;
                }
                bd bdVarA = null;
                this.f8303e = null;
                if (str != null) {
                    this.f8303e = new k(str, null, null, null, this, str, u.f6120a, l.f8319b);
                    bdVarA = this.f8304f.a(str);
                } else if (num != null && streetViewSource != null) {
                    s.k(latLng, "latLng");
                    this.f8303e = new k(null, latLng, num, streetViewSource, this, String.format("%s@%sm:%s", latLng, num, streetViewSource), u.f6120a, l.f8319b);
                } else if (num != null) {
                    s.k(latLng, "latLng");
                    this.f8303e = new k(null, latLng, num, null, this, String.format("%s@%sm", latLng, num), u.f6120a, l.f8319b);
                } else if (streetViewSource != null) {
                    s.k(latLng, "latLng");
                    this.f8303e = new k(null, latLng, null, streetViewSource, this, String.format("%s:%s", latLng, streetViewSource), u.f6120a, l.f8319b);
                } else {
                    s.k(latLng, "latLng");
                    this.f8303e = new k(null, latLng, null, null, this, String.valueOf(latLng), u.f6120a, l.f8319b);
                }
                k kVar = this.f8303e;
                if (bdVarA == null) {
                    p.f(str2, 4);
                    this.f8305g.j(kVar);
                    return;
                }
                aq aqVar = bdVarA.f17797c;
                if (aqVar == null) {
                    aqVar = aq.f17734a;
                }
                String str3 = aqVar.f17744j;
                com.google.android.libraries.navigation.internal.aar.c cVar = new com.google.android.libraries.navigation.internal.aar.c(str, bdVarA, f(bdVarA));
                p.f(str2, 4);
                e(kVar, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void b() {
        this.f8300b.a();
        if (this.f8301c) {
            p.f(f8299a, 5);
            return;
        }
        p.f(f8299a, 4);
        this.f8301c = true;
        this.f8302d = null;
        this.f8303e = null;
    }

    @Override // com.google.android.libraries.navigation.internal.aat.j
    public final void c(k kVar, @Nullable bd bdVar, @Nullable byte[] bArr) {
        String str = f8299a;
        p.f(str, 3);
        synchronized (this) {
            try {
                if (this.f8301c) {
                    return;
                }
                if (bdVar == null) {
                    p.f(str, 6);
                    e(kVar, com.google.android.libraries.navigation.internal.aar.c.f8195a);
                    return;
                }
                this.f8306h.run();
                aq aqVar = bdVar.f17797c;
                if (aqVar == null) {
                    aqVar = aq.f17734a;
                }
                f fVar = this.f8304f;
                String str2 = aqVar.f17744j;
                fVar.c(str2, bdVar);
                if (bArr != null) {
                    this.f8304f.b(new com.google.android.libraries.navigation.internal.aar.d(str2, 0, 0, 0), bArr);
                } else {
                    p.f(str, 6);
                }
                String str3 = kVar.f8310b;
                if (str3 != null && !r.a(str3, str2)) {
                    p.f(str, 4);
                    this.f8304f.c(kVar.f8310b, bdVar);
                    if (bArr != null) {
                        this.f8304f.b(new com.google.android.libraries.navigation.internal.aar.d(kVar.f8310b, 0, 0, 0), bArr);
                    }
                }
                e(kVar, new com.google.android.libraries.navigation.internal.aar.c(kVar.f8310b, bdVar, f(bdVar)));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void d(@Nullable h hVar) {
        this.f8300b.a();
        if (this.f8301c) {
            return;
        }
        this.f8302d = hVar;
    }

    @VisibleForTesting
    final void e(final k kVar, final com.google.android.libraries.navigation.internal.aar.c cVar) {
        s.k(kVar, "StreetViewMetadataProtoRequest");
        s.k(cVar, "StreetViewPanoTarget");
        synchronized (this) {
            if (!this.f8301c && r.a(kVar, this.f8303e)) {
                this.f8307i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aat.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        i iVar = this.f8296a;
                        iVar.f8300b.a();
                        k kVar2 = kVar;
                        s.k(kVar2, "StreetViewMetadataProtoRequest");
                        com.google.android.libraries.navigation.internal.aar.c cVar2 = cVar;
                        s.k(cVar2, "StreetViewPanoTarget");
                        synchronized (iVar) {
                            if (!iVar.f8301c && r.a(iVar.f8303e, kVar2)) {
                                iVar.f8303e = null;
                                h hVar = iVar.f8302d;
                                if (hVar != null) {
                                    p.f(i.f8299a, 4);
                                    hVar.q(cVar2);
                                }
                            }
                        }
                    }
                });
            }
        }
    }
}
