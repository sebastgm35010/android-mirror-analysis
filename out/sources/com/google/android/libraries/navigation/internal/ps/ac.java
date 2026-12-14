package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aeg.cr;
import com.google.android.libraries.navigation.internal.aeg.cv;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bx f32335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f32336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final er f32338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final er f32339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acg.an f32341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f32342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.dv.s f32343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.az f32344j;

    public ac(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, bx bxVar, byte[] bArr, com.google.android.libraries.geo.mapcore.api.model.az azVar, int i7) throws IOException {
        er erVarG;
        int length;
        int i8;
        er erVarG2;
        int i9;
        this.f32335a = bxVar;
        this.f32341g = anVar;
        this.f32344j = azVar;
        this.f32342h = i7;
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) sVar.H(5);
        bbVar.z(sVar);
        com.google.android.libraries.navigation.internal.dv.r rVar = (com.google.android.libraries.navigation.internal.dv.r) bbVar;
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        com.google.android.libraries.navigation.internal.dv.s sVar2 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
        com.google.android.libraries.navigation.internal.dv.s sVar3 = com.google.android.libraries.navigation.internal.dv.s.f23223a;
        sVar2.f23225b |= 128;
        sVar2.f23233j = 1;
        this.f32343i = (com.google.android.libraries.navigation.internal.dv.s) rVar.v();
        int i10 = er.f39868d;
        er erVar = lr.f40142a;
        int i11 = -1;
        if (bArr == null || (length = bArr.length) == 0) {
            erVarG = erVar;
        } else {
            ax axVar = new ax();
            byte[] bArr2 = ax.f32480b;
            if (length < 5) {
                i8 = 0;
                break;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= 5) {
                    try {
                        byte[] bArr3 = new byte[4];
                        System.arraycopy(bArr, 5, bArr3, 0, 4);
                        com.google.android.libraries.navigation.internal.ya.ar.g(true, "array too small: %s < %s", 4, 4);
                        int iB = com.google.android.libraries.navigation.internal.za.i.b(bArr3[0], bArr3[1], bArr3[2], bArr3[3]);
                        int iAbs = Math.abs(iB);
                        InputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 9, iAbs);
                        byteArrayInputStream = iB < 0 ? new GZIPInputStream(byteArrayInputStream) : byteArrayInputStream;
                        axVar.f32481c = (cv) ((dg) cv.f17955a.H(7)).e(byteArrayInputStream);
                        byteArrayInputStream.close();
                        axVar.f32482d = null;
                        i8 = iAbs + 9;
                        break;
                    } catch (IOException e7) {
                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) ax.f32479a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1037)).p("IOException reading map tile info");
                        i8 = 0;
                        break;
                    }
                }
                if (bArr[i12] == bArr2[i12]) {
                    i12++;
                }
                i8 = 0;
                break;
            }
            this.f32337c = length - i8 < 0 ? -1 : i8;
            cr crVarA = axVar.a();
            if (crVarA == null) {
                erVarG2 = lr.f40142a;
            } else {
                int size = crVarA.f17947c.size();
                em emVarJ = er.j(size);
                for (int i13 = 0; i13 < size; i13++) {
                    emVarJ.h((String) crVarA.f17947c.get(i13));
                }
                erVarG2 = emVarJ.g();
            }
            cr crVarA2 = axVar.a();
            if (crVarA2 == null) {
                erVarG = lr.f40142a;
            } else {
                int size2 = crVarA2.f17948d.size();
                em emVarJ2 = er.j(size2);
                for (int i14 = 0; i14 < size2; i14++) {
                    emVarJ2.h((String) crVarA2.f17948d.get(i14));
                }
                erVarG = emVarJ2.g();
            }
            cr crVarA3 = axVar.a();
            if (crVarA3 != null && (1 & crVarA3.f17946b) != 0 && (i9 = crVarA3.f17949e) != 0) {
                i11 = i9;
            }
            int i15 = this.f32337c;
            if (i15 >= 0 && bArr[i15] == 67) {
                try {
                    bArr = com.google.android.libraries.navigation.internal.aaa.c.b(bArr, i15, bArr.length - i15);
                } catch (UnsupportedOperationException e8) {
                    throw new IOException("Input image is not Compact JPEG", e8);
                }
            }
            erVar = erVarG2;
        }
        this.f32336b = bArr;
        this.f32338d = erVar;
        this.f32339e = erVarG;
        this.f32340f = i11;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final int a() {
        return this.f32342h;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized com.google.android.libraries.navigation.internal.dv.s b() {
        return this.f32343i;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized com.google.android.libraries.geo.mapcore.api.model.az c() {
        return this.f32344j;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final com.google.android.libraries.navigation.internal.acg.an d() {
        return this.f32341g;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized void e(com.google.android.libraries.navigation.internal.dv.s sVar) {
        this.f32343i = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized void f(com.google.android.libraries.geo.mapcore.api.model.az azVar) {
        this.f32344j = azVar;
    }
}
