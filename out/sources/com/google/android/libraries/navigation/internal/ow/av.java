package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class av implements gr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f30345a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f30346b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f30347c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f30348d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ az f30349e;

    protected av(az azVar) {
        this.f30349e = azVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final float a() {
        return this.f30348d;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final com.google.android.libraries.geo.mapcore.api.model.z b() {
        return new com.google.android.libraries.geo.mapcore.api.model.z(this.f30345a, this.f30346b);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final com.google.android.libraries.geo.mapcore.renderer.fb c(List list, boolean z6, float[] fArr, float[] fArr2, float[] fArr3, float f7, GeometryUtil geometryUtil, com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.p pVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar) {
        int i7 = this.f30345a;
        int i8 = this.f30346b;
        az azVar = this.f30349e;
        return com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.u.b(list, i7, i8, azVar.f30376t, azVar.f30369m, z6, fArr, fArr2, fArr3, f7, vVar, geometryUtil, pVar);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final void d(com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s sVar) {
        int[] iArr;
        int i7;
        int iMin;
        int i8;
        int i9;
        int iMin2;
        int iMax;
        Iterator it = sVar.f4187b.iterator();
        while (it.hasNext()) {
            int[] iArr2 = ((com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t) it.next()).f4193b;
            int length = iArr2.length;
            if (length == 0 || (length & 1) != 0) {
                iArr = new int[]{0, 0, 0, 0};
            } else {
                int i10 = iArr2[0];
                int i11 = i10;
                int i12 = 0;
                for (int i13 = 0; i13 < iArr2.length; i13 += 2) {
                    int i14 = iArr2[0];
                    int i15 = iArr2[i13];
                    int iAbs = Math.abs(i14 - i15);
                    if (iAbs > 536870912) {
                        iAbs = 1073741824 - iAbs;
                    }
                    if (iAbs > i12) {
                        i12 = iAbs;
                        i11 = i15;
                    }
                }
                boolean z6 = false;
                for (int i16 = 0; i16 < iArr2.length; i16 += 2) {
                    int i17 = iArr2[i16];
                    int iAbs2 = Math.abs(i17 - i11);
                    if (iAbs2 > 536870912) {
                        iAbs2 = 1073741824 - iAbs2;
                        z6 = true;
                    }
                    if (iAbs2 > i12) {
                        i10 = i17;
                        i12 = iAbs2;
                    }
                }
                if (z6) {
                    iMin2 = Math.max(i11, i10);
                    iMax = Math.min(i11, i10);
                } else {
                    iMin2 = Math.min(i11, i10);
                    iMax = Math.max(i11, i10);
                }
                int i18 = iArr2[1];
                for (int i19 = 1; i19 < iArr2.length; i19 += 2) {
                    int i20 = iArr2[i19];
                    if (i20 < i18) {
                        i18 = i20;
                    }
                }
                iArr = new int[]{iMin2, iMax, i18, i12};
            }
            int iMax2 = this.f30347c;
            if (iMax2 == Integer.MIN_VALUE) {
                this.f30345a = iArr[0];
                this.f30347c = iArr[1];
                this.f30346b = iArr[2];
                this.f30348d = iArr[3];
            } else {
                int iMin3 = this.f30345a;
                if (iMin3 > iMax2 || (i8 = iArr[0]) > (i9 = iArr[1])) {
                    if (iMin3 < 0) {
                        iMin3 = iArr[0];
                    } else {
                        int i21 = iArr[0];
                        if (i21 >= 0) {
                            iMin3 = Math.min(i21, iMin3);
                        }
                        if (iMax2 >= 0) {
                            iMax2 = iArr[1];
                        } else {
                            i7 = iArr[1];
                            if (i7 < 0) {
                                iMax2 = Math.max(i7, iMax2);
                            }
                            iMin = iMin3;
                        }
                        this.f30347c = iMax2;
                        iMin = iMin3;
                    }
                    this.f30345a = iMin3;
                    if (iMax2 >= 0) {
                        iMax2 = iArr[1];
                    } else {
                        i7 = iArr[1];
                        if (i7 < 0) {
                            iMax2 = Math.max(i7, iMax2);
                        }
                        iMin = iMin3;
                    }
                    this.f30347c = iMax2;
                    iMin = iMin3;
                } else {
                    iMin = Math.min(i8, iMin3);
                    this.f30345a = iMin;
                    iMax2 = Math.max(i9, iMax2);
                    this.f30347c = iMax2;
                }
                int iAbs3 = Math.abs(iMin - iMax2);
                this.f30348d = iAbs3;
                if (iAbs3 > 536870912) {
                    this.f30348d = 1073741824 - iAbs3;
                }
                this.f30346b = Math.min(this.f30346b, iArr[2]);
            }
        }
    }
}
