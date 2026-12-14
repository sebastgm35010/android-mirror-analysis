package com.google.android.libraries.navigation.internal.ps;

import android.graphics.Color;
import com.google.android.libraries.navigation.internal.ace.hz;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bm {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f32543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f32544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f32547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.internal.vector.gl.n f32548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.internal.vector.gl.n f32549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.internal.vector.gl.n f32550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f32551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f32552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f32540n = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bm f32539a = new bm(0, 1.0f, new int[0], 0.0f);

    /* JADX WARN: Illegal instructions before constructor call */
    public bm(int i7, float f7, int[] iArr, float f8) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b;
        this(i7, i7, f7, iArr, 0.0f, nVar, 0.0f, 0.0f, nVar, nVar);
    }

    public static bm a(hz hzVar, com.google.android.libraries.navigation.internal.acf.b bVar) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b;
        return b(hzVar, bVar, nVar, nVar, nVar);
    }

    public static bm b(hz hzVar, com.google.android.libraries.navigation.internal.acf.b bVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar2, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar3) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n aVar;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar4 = nVar == null ? com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b : nVar;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar5 = nVar2 == null ? com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b : nVar2;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n aVar2 = nVar3 == null ? com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b : nVar3;
        int i7 = hzVar.f12263c;
        if ((hzVar.f12262b & 64) != 0) {
            i7 = -1;
        }
        int i8 = i7;
        float fA = ay.a(hzVar.f12265e);
        int[] iArr = f32540n;
        if (hzVar.f12266f.size() > 0) {
            iArr = new int[hzVar.f12266f.size()];
            for (int i9 = 0; i9 < hzVar.f12266f.size(); i9++) {
                iArr[i9] = hzVar.f12266f.d(i9);
            }
        }
        int[] iArr2 = iArr;
        float fA2 = ay.a(hzVar.f12267g);
        float fA3 = ay.a(hzVar.f12269i);
        float fA4 = ay.a(hzVar.f12270j);
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar6 = com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n aVar3 = (nVar4 != nVar6 || (hzVar.f12262b & 64) == 0) ? nVar4 : new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(hzVar.f12268h, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.WRAP_T);
        if (nVar5 != nVar6 || (hzVar.f12262b & 1024) == 0) {
            aVar = nVar5;
        } else {
            com.google.android.libraries.navigation.internal.ace.bw bwVar = hzVar.f12271k;
            if (bwVar == null) {
                bwVar = com.google.android.libraries.navigation.internal.ace.bw.f11642a;
            }
            aVar = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(cf.a(bwVar.f11645c, (bwVar.f11644b & 2) != 0, bwVar.f11646d, bVar), com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP);
        }
        if (aVar2 == nVar6 && (hzVar.f12262b & 2048) != 0) {
            com.google.android.libraries.navigation.internal.ace.bw bwVar2 = hzVar.f12272l;
            if (bwVar2 == null) {
                bwVar2 = com.google.android.libraries.navigation.internal.ace.bw.f11642a;
            }
            aVar2 = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(cf.a(bwVar2.f11645c, (bwVar2.f11644b & 2) != 0, bwVar2.f11646d, bVar), com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP);
        }
        return new bm(i8, (hzVar.f12262b & 4) != 0 ? hzVar.f12264d : i8, fA, iArr2, fA2, aVar3, fA3, fA4, aVar, aVar2);
    }

    public final boolean c() {
        return this.f32544e.length > 0;
    }

    public final boolean d() {
        if (this.f32543d <= 0.0f) {
            return false;
        }
        if (Color.alpha(this.f32541b) > 0 || Color.alpha(this.f32542c) > 0) {
            return true;
        }
        return (this.f32548i.c() && this.f32549j.c() && this.f32550k.c()) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof bm)) {
            return false;
        }
        bm bmVar = (bm) obj;
        if (this.f32541b != bmVar.f32541b || this.f32542c != bmVar.f32542c || !Arrays.equals(this.f32544e, bmVar.f32544e)) {
            return false;
        }
        if (Float.floatToIntBits(this.f32547h) == Float.floatToIntBits(bmVar.f32547h) && this.f32549j.equals(bmVar.f32549j) && this.f32550k.equals(bmVar.f32550k) && this.f32548i.equals(bmVar.f32548i)) {
            return Float.floatToIntBits(this.f32543d) == Float.floatToIntBits(bmVar.f32543d);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f32541b + 31) * 31) + this.f32542c) * 31) + Arrays.hashCode(this.f32544e)) * 31) + Float.floatToIntBits(this.f32547h)) * 31) + Float.floatToIntBits(this.f32543d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stroke{color=");
        sb.append(Integer.toHexString(this.f32541b));
        if (this.f32541b != this.f32542c) {
            sb.append(", endColor=");
            sb.append(Integer.toHexString(this.f32542c));
        }
        sb.append(", width=");
        sb.append(this.f32543d);
        sb.append(", offset=");
        sb.append(this.f32547h);
        sb.append(", dashes=");
        sb.append(Arrays.toString(this.f32544e));
        if (!this.f32548i.c()) {
            sb.append(", stampTextureKey=");
            sb.append(this.f32548i);
        }
        if (!this.f32549j.c()) {
            sb.append(", startCapMaskTextureKey=");
            sb.append(this.f32549j);
        }
        if (!this.f32550k.c()) {
            sb.append(", endCapMaskTextureKey=");
            sb.append(this.f32550k);
        }
        sb.append("}");
        return sb.toString();
    }

    public bm(int i7, int i8, float f7, int[] iArr, float f8, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, float f9, float f10, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar2, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar3) {
        this.f32541b = i7;
        this.f32542c = i8;
        this.f32543d = f7;
        this.f32544e = iArr;
        this.f32547h = f8;
        this.f32551l = f9;
        this.f32552m = f10;
        this.f32548i = nVar;
        this.f32549j = nVar2;
        this.f32550k = nVar3;
        int i9 = 1;
        if (iArr.length != 0) {
            int iG = 0;
            for (int i10 : iArr) {
                iG = iG == 0 ? i10 : iG;
                if (i10 > 0) {
                    iG = com.google.android.libraries.navigation.internal.hp.l.g(iG, i10);
                }
            }
            if (iG != 0) {
                i9 = iG;
            }
        }
        this.f32546g = i9;
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        this.f32545f = i11;
    }
}
