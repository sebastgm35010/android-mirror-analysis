package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.bs.bc;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bp;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yv.fa;
import com.google.android.libraries.navigation.internal.yv.fc;
import com.google.android.libraries.navigation.internal.yv.fd;

/* JADX INFO: loaded from: classes4.dex */
final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fd f35706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aa f35707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f35708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ac f35709d;

    public ab(aa aaVar, e eVar, ac acVar) {
        this.f35707b = aaVar;
        this.f35708c = eVar;
        this.f35709d = acVar;
    }

    private static int b(bc bcVar) {
        int iOrdinal = bcVar.ordinal();
        if (iOrdinal == 0) {
            return fc.f41854b;
        }
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? fc.f41853a : fc.f41856d;
        }
        return fc.f41855c;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x0261  */
    /* JADX WARN: Code duplicated, block: B:85:0x026d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0277  */
    /* JADX WARN: Code duplicated, block: B:91:0x0282  */
    final fd a(bd bdVar, bn bnVar) {
        int iA;
        fd fdVar;
        int i7;
        if (!this.f35708c.c()) {
            return null;
        }
        fd fdVar2 = fd.f41858a;
        fa faVar = (fa) fdVar2.q();
        int i8 = this.f35709d.f35710a;
        if (!faVar.f15117b.G()) {
            faVar.x();
        }
        bi biVar = faVar.f15117b;
        fd fdVar3 = (fd) biVar;
        fdVar3.f41860b |= 2;
        fdVar3.f41862d = i8;
        int i9 = this.f35709d.f35711b;
        if (!biVar.G()) {
            faVar.x();
        }
        fd fdVar4 = (fd) faVar.f15117b;
        fdVar4.f41860b |= 4;
        fdVar4.f41863e = i9;
        if (bdVar == null) {
            e eVar = this.f35708c;
            ar.k(eVar.c());
            bc bcVar = eVar.f35734g;
            ar.q(bcVar);
            int iB = b(bcVar);
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar5 = (fd) faVar.f15117b;
            int i10 = iB - 1;
            if (iB == 0) {
                throw null;
            }
            fdVar5.f41861c = i10;
            fdVar5.f41860b |= 1;
            int iA2 = this.f35708c.a();
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar6 = (fd) faVar.f15117b;
            fdVar6.f41860b |= 16;
            fdVar6.f41865g = iA2;
            e eVar2 = this.f35708c;
            ar.k(eVar2.c());
            String str = eVar2.f35730c;
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar7 = (fd) faVar.f15117b;
            str.getClass();
            fdVar7.f41860b |= 256;
            fdVar7.f41869k = str;
            e eVar3 = this.f35708c;
            ar.k(eVar3.c());
            int i11 = eVar3.f35729b;
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar8 = (fd) faVar.f15117b;
            fdVar8.f41860b |= 8;
            fdVar8.f41864f = i11;
        } else {
            int iB2 = b(bdVar.O);
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            bi biVar2 = faVar.f15117b;
            fd fdVar9 = (fd) biVar2;
            int i12 = iB2 - 1;
            if (iB2 == 0) {
                throw null;
            }
            fdVar9.f41861c = i12;
            fdVar9.f41860b |= 1;
            int i13 = bdVar.f20997y;
            if (!biVar2.G()) {
                faVar.x();
            }
            bi biVar3 = faVar.f15117b;
            fd fdVar10 = (fd) biVar3;
            fdVar10.f41860b |= 16;
            fdVar10.f41865g = i13;
            String str2 = bdVar.f20998z;
            if (!biVar3.G()) {
                faVar.x();
            }
            fd fdVar11 = (fd) faVar.f15117b;
            str2.getClass();
            fdVar11.f41860b |= 256;
            fdVar11.f41869k = str2;
            int iA3 = com.google.android.libraries.navigation.internal.ut.a.a(this.f35707b.f35691c, bdVar.f20996x);
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar12 = (fd) faVar.f15117b;
            fdVar12.f41860b |= 8;
            fdVar12.f41864f = iA3;
        }
        if (bnVar == null) {
            e eVar4 = this.f35708c;
            ar.k(eVar4.c());
            int i14 = eVar4.f35731d;
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar13 = (fd) faVar.f15117b;
            fdVar13.f41860b |= 32;
            fdVar13.f41866h = i14;
            e eVar5 = this.f35708c;
            ar.k(eVar5.c());
            int i15 = eVar5.f35732e;
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar14 = (fd) faVar.f15117b;
            fdVar14.f41860b |= 64;
            fdVar14.f41867i = i15;
            e eVar6 = this.f35708c;
            ar.k(eVar6.c());
            int i16 = eVar6.f35733f;
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            fd fdVar15 = (fd) faVar.f15117b;
            fdVar15.f41860b |= 128;
            fdVar15.f41868j = i16;
        } else {
            int iC = com.google.android.libraries.navigation.internal.ut.a.c(this.f35707b.f35691c, bnVar.L);
            if (!faVar.f15117b.G()) {
                faVar.x();
            }
            bi biVar4 = faVar.f15117b;
            fd fdVar16 = (fd) biVar4;
            fdVar16.f41860b |= 32;
            fdVar16.f41866h = iC;
            bp bpVar = bnVar.f21034b;
            if (bpVar != null) {
                if (!biVar4.G()) {
                    faVar.x();
                }
                bi biVar5 = faVar.f15117b;
                fd fdVar17 = (fd) biVar5;
                fdVar17.f41860b |= 64;
                fdVar17.f41867i = bpVar.f21062b;
                int i17 = bnVar.f21041i;
                if (!biVar5.G()) {
                    faVar.x();
                }
                fd fdVar18 = (fd) faVar.f15117b;
                fdVar18.f41860b |= 128;
                fdVar18.f41868j = i17;
            } else {
                if (!biVar4.G()) {
                    faVar.x();
                }
                bi biVar6 = faVar.f15117b;
                fd fdVar19 = (fd) biVar6;
                fdVar19.f41860b |= 64;
                fdVar19.f41867i = -1;
                if (!biVar6.G()) {
                    faVar.x();
                }
                fd fdVar20 = (fd) faVar.f15117b;
                fdVar20.f41860b |= 128;
                fdVar20.f41868j = -1;
            }
        }
        fa faVar2 = (fa) fdVar2.q();
        fd fdVar21 = this.f35706a;
        if (fdVar21 == null) {
            iA = fc.a(((fd) faVar.f15117b).f41861c);
            if (iA == 0) {
                iA = fc.f41853a;
            }
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fdVar = (fd) faVar2.f15117b;
            i7 = iA - 1;
            if (iA != 0) {
                throw null;
            }
            fdVar.f41861c = i7;
            fdVar.f41860b |= 1;
        } else {
            int iA4 = fc.a(((fd) faVar.f15117b).f41861c);
            if (iA4 == 0) {
                iA4 = fc.f41853a;
            }
            int iA5 = fc.a(fdVar21.f41861c);
            if (iA5 == 0) {
                iA5 = fc.f41853a;
            }
            if (iA4 != iA5) {
                iA = fc.a(((fd) faVar.f15117b).f41861c);
                if (iA == 0) {
                    iA = fc.f41853a;
                }
                if (!faVar2.f15117b.G()) {
                    faVar2.x();
                }
                fdVar = (fd) faVar2.f15117b;
                i7 = iA - 1;
                if (iA != 0) {
                    throw null;
                }
                fdVar.f41861c = i7;
                fdVar.f41860b |= 1;
            }
        }
        if (fdVar21 == null || ((fd) faVar.f15117b).f41862d != fdVar21.f41862d) {
            int i18 = ((fd) faVar.f15117b).f41862d;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar22 = (fd) faVar2.f15117b;
            fdVar22.f41860b |= 2;
            fdVar22.f41862d = i18;
        }
        if (fdVar21 == null || ((fd) faVar.f15117b).f41863e != fdVar21.f41863e) {
            int i19 = ((fd) faVar.f15117b).f41863e;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar23 = (fd) faVar2.f15117b;
            fdVar23.f41860b |= 4;
            fdVar23.f41863e = i19;
        }
        if (fdVar21 == null || ((fd) faVar.f15117b).f41864f != fdVar21.f41864f) {
            int i20 = ((fd) faVar.f15117b).f41864f;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar24 = (fd) faVar2.f15117b;
            fdVar24.f41860b |= 8;
            fdVar24.f41864f = i20;
        }
        if (fdVar21 == null || ((fd) faVar.f15117b).f41865g != fdVar21.f41865g) {
            int i21 = ((fd) faVar.f15117b).f41865g;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar25 = (fd) faVar2.f15117b;
            fdVar25.f41860b |= 16;
            fdVar25.f41865g = i21;
        }
        if (fdVar21 == null || !((fd) faVar.f15117b).f41869k.equals(fdVar21.f41869k)) {
            String str3 = ((fd) faVar.f15117b).f41869k;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar26 = (fd) faVar2.f15117b;
            str3.getClass();
            fdVar26.f41860b |= 256;
            fdVar26.f41869k = str3;
        }
        if (fdVar21 == null || ((fd) faVar.f15117b).f41866h != fdVar21.f41866h) {
            int i22 = ((fd) faVar.f15117b).f41866h;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar27 = (fd) faVar2.f15117b;
            fdVar27.f41860b |= 32;
            fdVar27.f41866h = i22;
        }
        if (fdVar21 == null || ((fd) faVar.f15117b).f41867i != fdVar21.f41867i) {
            int i23 = ((fd) faVar.f15117b).f41867i;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar28 = (fd) faVar2.f15117b;
            fdVar28.f41860b |= 64;
            fdVar28.f41867i = i23;
        }
        if (fdVar21 == null || ((fd) faVar.f15117b).f41868j != fdVar21.f41868j) {
            int i24 = ((fd) faVar.f15117b).f41868j;
            if (!faVar2.f15117b.G()) {
                faVar2.x();
            }
            fd fdVar29 = (fd) faVar2.f15117b;
            fdVar29.f41860b |= 128;
            fdVar29.f41868j = i24;
        }
        this.f35706a = (fd) faVar.v();
        fd fdVar30 = (fd) faVar2.v();
        if (fdVar30.equals(fdVar2)) {
            return null;
        }
        return fdVar30;
    }
}
