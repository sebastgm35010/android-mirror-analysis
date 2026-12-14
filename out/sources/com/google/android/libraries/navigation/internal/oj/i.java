package com.google.android.libraries.navigation.internal.oj;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.android.libraries.navigation.internal.ok.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ok.b[] f29941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f29942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f29943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f29944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f29945e;

    public i(m mVar) {
        int i7 = com.google.android.libraries.navigation.internal.ol.d.f30053b;
        this.f29941a = new com.google.android.libraries.navigation.internal.ok.b[i7];
        this.f29942b = new int[i7];
        this.f29943c = new HashSet();
        this.f29945e = new h();
        ar.q(mVar);
        this.f29944d = mVar;
    }

    public final synchronized int a(long j7, com.google.android.libraries.navigation.internal.ol.a aVar) {
        int i7;
        try {
            int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
            for (int i8 = 0; i8 < 5; i8++) {
                int i9 = iArrB[i8];
                int i10 = i9 - 1;
                if (i9 == 0) {
                    throw null;
                }
                com.google.android.libraries.navigation.internal.ok.b bVar = this.f29941a[i10];
                if (bVar == null) {
                    this.f29942b[i10] = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                            this.f29942b[i10] = bVar.a(j7);
                            break;
                        }
                        if (this.f29941a[i11] == bVar) {
                            int[] iArr = this.f29942b;
                            iArr[i10] = iArr[i11];
                            break;
                        }
                        i11++;
                    }
                    aVar.c(i9, bVar.g(i9));
                }
            }
            this.f29944d.f(aVar);
            h hVar = this.f29945e;
            long j8 = hVar.f29940c;
            long j9 = j7 - j8;
            if (j8 >= 0) {
                float f7 = j9;
                hVar.f29939b.a(aVar);
                g gVar = hVar.f29939b;
                g gVar2 = hVar.f29938a;
                float f8 = gVar.f30045a - gVar2.f30045a;
                gVar.f30045a = f8;
                float f9 = gVar.f30046b - gVar2.f30046b;
                gVar.f30046b = f9;
                float fE = com.google.android.libraries.navigation.internal.hp.l.e(gVar.f30047c - gVar2.f30047c);
                float f10 = gVar.f30048d - gVar2.f30048d;
                float f11 = gVar.f30049e - gVar2.f30049e;
                float f12 = gVar.f30050f - gVar2.f30050f;
                float f13 = gVar.f30051g - gVar2.f30051g;
                float f14 = 1.0f / (f7 / 1000.0f);
                gVar.f30045a = f8 * f14;
                gVar.f30046b = f9 * f14;
                gVar.f30047c = fE * f14;
                gVar.f30048d = f10 * f14;
                gVar.f30049e = f11 * f14;
                gVar.f30050f = f12 * f14;
                gVar.f30051g = f13 * f14;
            }
            hVar.f29940c = j7;
            hVar.f29938a.a(aVar);
            int[] iArrB2 = com.google.android.libraries.navigation.internal.ol.b.b();
            i7 = 0;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = iArrB2[i12];
                int i14 = i13 - 1;
                if (i13 == 0) {
                    throw null;
                }
                com.google.android.libraries.navigation.internal.ok.b bVar2 = this.f29941a[i14];
                if (bVar2 != null && this.f29942b[i14] == 0) {
                    g(bVar2);
                }
                i7 |= this.f29942b[i14];
            }
        } catch (Throwable th) {
            throw th;
        }
        return i7;
    }

    public final synchronized int b(com.google.android.libraries.navigation.internal.ok.b bVar) {
        ar.q(bVar);
        int iB = bVar.b();
        if (bVar.d()) {
            int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
            for (int i7 = 0; i7 < 5; i7++) {
                int i8 = iArrB[i7];
                int i9 = i8 - 1;
                if (i8 == 0) {
                    throw null;
                }
                com.google.android.libraries.navigation.internal.ok.b bVar2 = this.f29941a[i9];
                if (((1 << i9) & iB) != 0 && bVar2 != null && !bVar2.k(bVar)) {
                    int[] iArrB2 = com.google.android.libraries.navigation.internal.ol.b.b();
                    for (int i10 = 0; i10 < 5; i10++) {
                        if (iArrB2[i10] == i8) {
                            return 0;
                        }
                    }
                }
            }
        }
        int[] iArrB3 = com.google.android.libraries.navigation.internal.ol.b.b();
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArrB3[i12];
            int i14 = i13 - 1;
            if (i13 == 0) {
                throw null;
            }
            int i15 = 1 << i14;
            if ((iB & i15) != 0) {
                com.google.android.libraries.navigation.internal.ok.b bVar3 = this.f29941a[i14];
                if (bVar3 == null || bVar.d() || bVar3.k(bVar)) {
                    i11 |= i15;
                    if (bVar3 != null) {
                        bVar3.i(bVar, i13);
                        if (bVar3.d() && bVar3 != bVar) {
                            this.f29943c.add(bVar3);
                        }
                    }
                    this.f29941a[i14] = bVar;
                }
            } else if (this.f29941a[i14] == bVar) {
                i11 |= i15;
            }
        }
        Iterator it = this.f29943c.iterator();
        while (it.hasNext()) {
            g((com.google.android.libraries.navigation.internal.ok.b) it.next());
        }
        this.f29943c.clear();
        if (i11 != 0) {
            bVar.l(i11);
        }
        return i11;
    }

    public final synchronized long c() {
        long jMax;
        jMax = -1;
        for (int i7 = 0; i7 < com.google.android.libraries.navigation.internal.ol.d.f30053b; i7++) {
            com.google.android.libraries.navigation.internal.ok.b bVar = this.f29941a[i7];
            if (bVar != null) {
                jMax = Math.max(jMax, bVar.c());
            }
        }
        return jMax;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.a
    public final synchronized boolean d() {
        int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
        for (int i7 = 0; i7 < 5; i7++) {
            int i8 = iArrB[i7];
            int i9 = i8 - 1;
            if (i8 == 0) {
                throw null;
            }
            if (this.f29941a[i9] != null && this.f29942b[i9] != 0) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean e() {
        for (int i7 = 0; i7 < com.google.android.libraries.navigation.internal.ol.d.f30053b; i7++) {
            com.google.android.libraries.navigation.internal.ok.b bVar = this.f29941a[i7];
            if (bVar != null && bVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean f(com.google.android.libraries.navigation.internal.ol.a aVar) {
        boolean z6;
        Object objH;
        try {
            int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
            z6 = false;
            for (int i7 = 0; i7 < 5; i7++) {
                int i8 = iArrB[i7];
                com.google.android.libraries.navigation.internal.ok.b[] bVarArr = this.f29941a;
                int i9 = i8 - 1;
                if (i8 == 0) {
                    throw null;
                }
                com.google.android.libraries.navigation.internal.ok.b bVar = bVarArr[i9];
                if (bVar != null && (objH = bVar.h(i8)) != null) {
                    aVar.c(i8, objH);
                    z6 = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return z6;
    }

    final synchronized void g(com.google.android.libraries.navigation.internal.ok.b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
            for (int i7 = 0; i7 < 5; i7++) {
                int i8 = iArrB[i7];
                int i9 = i8 - 1;
                if (i8 == 0) {
                    throw null;
                }
                com.google.android.libraries.navigation.internal.ok.b bVar2 = this.f29941a[i9];
                if (bVar2 == bVar) {
                    if (bVar2.k(null)) {
                        this.f29941a[i9].i(null, i8);
                        this.f29941a[i9] = null;
                    } else {
                        this.f29941a[i9].j();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
