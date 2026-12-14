package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.libraries.navigation.internal.ace.jd;
import com.google.maps.android.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bd f3668b;

    public av(bd bdVar) {
        this.f3668b = bdVar;
    }

    private static void a(com.google.android.libraries.navigation.internal.adh.x xVar, bd bdVar, int[] iArr, int i7, boolean z6) throws IOException {
        int iMax;
        int i8;
        int iB = n.b(xVar, bdVar.f3698d, 2, iArr, i7);
        int iA = bdVar.a();
        int iMax2 = z6 ? Math.max(iA, 0) : bdVar.f3697c + iA;
        if (z6) {
            iMax = Math.max(4 - iA, 4);
            i8 = 256;
        } else {
            iMax = 12 - iA;
            i8 = 1;
        }
        int i9 = i8 << iMax;
        int iMin = Math.min(iB + i7, iArr.length);
        if (!z6) {
            while (i7 < iMin) {
                int i10 = i7 + 1;
                int i11 = i9 - iArr[i10];
                if (iMax2 < 0) {
                    int i12 = -iMax2;
                    iArr[i7] = (iArr[i7] >> i12) + bdVar.f3695a;
                    iArr[i10] = (i11 >> i12) + bdVar.f3696b;
                } else {
                    iArr[i7] = (iArr[i7] << iMax2) + bdVar.f3695a;
                    iArr[i10] = (i11 << iMax2) + bdVar.f3696b;
                }
                i7 += 2;
            }
            return;
        }
        if (iMax2 == 0) {
            while (i7 < iMin) {
                int i13 = i7 + 1;
                iArr[i13] = i9 - iArr[i13];
                i7 += 2;
            }
            return;
        }
        while (i7 < iMin) {
            iArr[i7] = iArr[i7] << iMax2;
            int i14 = i7 + 1;
            iArr[i14] = i9 - (iArr[i14] << iMax2);
            i7 += 2;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final int b(com.google.android.libraries.navigation.internal.adh.x xVar) throws IOException {
        int iA;
        int i7 = this.f3668b.f3698d;
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 1) {
            iA = n.a(xVar);
        } else if (i8 != 2) {
            if (i8 != 3) {
                throw new IOException("Unknown vertex encoding :".concat(String.valueOf(i7 != 0 ? jd.toString$ar$edu$6cec161_0(i7) : BuildConfig.TRAVIS)));
            }
            iA = n.a(xVar);
        } else {
            iA = xVar.d() / 2;
        }
        return iA / 2;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    protected final int c(com.google.android.libraries.navigation.internal.adh.x xVar, int i7) throws IOException {
        return i7 == 0 ? b(xVar) : i7;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final int d() {
        try {
            bd bdVar = this.f3668b;
            return bdVar.f3697c + Math.min(0, bdVar.a());
        } catch (IOException unused) {
            return this.f3668b.f3697c;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final int e() {
        return this.f3668b.f3695a;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final int f() {
        return this.f3668b.f3696b;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void i(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, float[] fArr) {
        throw new UnsupportedOperationException("Tile-based geometry doesn't have float geometry.");
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void j(com.google.android.libraries.navigation.internal.adh.x xVar, z zVar) throws IOException {
        int iL;
        int i7;
        int i8;
        int i9 = this.f3668b.f3698d;
        if (i9 == 0) {
            throw null;
        }
        int i10 = i9 - 1;
        if (i10 == 1) {
            com.google.android.libraries.navigation.internal.adh.ac acVarK = xVar.k();
            int iL2 = acVarK.l();
            iL = acVarK.l();
            i7 = iL2;
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new IOException("Unknown vertex encoding :".concat(String.valueOf(i9 != 0 ? jd.toString$ar$edu$6cec161_0(i9) : BuildConfig.TRAVIS)));
            }
            com.google.android.libraries.navigation.internal.adh.ac acVarK2 = xVar.k();
            int iL3 = acVarK2.l();
            iL = acVarK2.l();
            i7 = iL3;
        } else {
            com.google.android.libraries.navigation.internal.yq.s sVar = new com.google.android.libraries.navigation.internal.yq.s(xVar.l());
            i7 = sVar.readShort();
            iL = sVar.readShort();
        }
        zVar.J(i7, iL);
        int iA = this.f3668b.a();
        bd bdVar = this.f3668b;
        int i11 = bdVar.f3697c + iA;
        int i12 = (1 << (12 - iA)) - zVar.f3784b;
        if (i11 < 0) {
            int i13 = -i11;
            zVar.f3783a = (zVar.f3783a >> i13) + bdVar.f3695a;
            i8 = i12 >> i13;
        } else {
            zVar.f3783a = (zVar.f3783a << i11) + bdVar.f3695a;
            i8 = i12 << i11;
        }
        zVar.f3784b = i8 + bdVar.f3696b;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void k(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int[] iArr) throws IOException {
        a(xVar, this.f3668b, iArr, i7 + i7, false);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void l(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int[] iArr) throws IOException {
        a(xVar, this.f3668b, iArr, i7 + i7, true);
    }
}
