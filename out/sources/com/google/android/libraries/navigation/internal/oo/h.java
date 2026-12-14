package com.google.android.libraries.navigation.internal.oo;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.x;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ck;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final an f30130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f30131b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g f30132c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected x f30133d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final cm f30134e;

    protected h(an anVar, cm cmVar) {
        this.f30130a = anVar;
        this.f30134e = cmVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final float b(z zVar) {
        e(zVar);
        return 22.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final bx c(bx bxVar, z zVar) {
        int iBinarySearch;
        int i7 = bxVar.f32585a;
        ck ckVarE = e(zVar);
        byte b7 = -1;
        if (i7 <= 127) {
            byte[] bArr = ckVarE.f32661c;
            if (bArr.length != 0 && (iBinarySearch = Arrays.binarySearch(bArr, (byte) i7)) > 0) {
                b7 = ckVarE.f32661c[iBinarySearch - 1];
            }
        }
        if (b7 < 0) {
            return null;
        }
        return bxVar.h(b7);
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final List d(bx bxVar, z zVar) {
        int i7;
        int iBinarySearch;
        ck ckVarE = e(zVar);
        byte[] bArr = ckVarE.f32661c;
        byte b7 = -1;
        if (bArr.length != 0 && (i7 = bxVar.f32585a) <= 127 && (iBinarySearch = Arrays.binarySearch(bArr, (byte) i7)) >= 0) {
            byte[] bArr2 = ckVarE.f32661c;
            if (iBinarySearch != bArr2.length - 1) {
                b7 = bArr2[iBinarySearch + 1];
            }
        }
        if (b7 < 0) {
            int i8 = er.f39868d;
            return lr.f40142a;
        }
        int i9 = b7 - bxVar.f32585a;
        int i10 = 1 << i9;
        ArrayList arrayList = new ArrayList(i10 * i10);
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = 0; i12 < i10; i12++) {
                arrayList.add(new bx(b7, (bxVar.f32586b << i9) + i12, (bxVar.f32587c << i9) + i11, bxVar.f32588d));
            }
        }
        return arrayList;
    }

    protected final ck e(z zVar) {
        return this.f30134e.a(zVar, this.f30130a);
    }

    protected final void f(List list, z zVar) {
        if (list.size() > 1) {
            g gVar = this.f30132c;
            gVar.f30128a = zVar.f3783a;
            gVar.f30129b = zVar.f3784b;
            Collections.sort(list, gVar);
        }
    }
}
