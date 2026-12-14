package com.google.android.libraries.navigation.internal.bu;

import com.google.android.libraries.geo.mapcore.renderer.cj;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.fh;
import com.google.android.libraries.navigation.internal.ace.fi;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f21244a = {0, 4, 8, 16};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f21245b = {12, 14, 17, 19};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f21246c = {2, 3, 5, 8};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f21247d = {3, 5, 7, 10};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f21248e = {0, 0, 0, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final er f21249f;

    static {
        int i7 = er.f39868d;
        f21249f = lr.f40142a;
    }

    public static fy a(int i7, int i8, cj cjVar) {
        return c(0, i7, i8, f21249f, cjVar, null, f21246c, f21247d, f21248e, f21244a);
    }

    public static List b(int[] iArr, float f7, int[] iArr2) {
        ar.k(iArr.length == iArr2.length);
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < iArr.length; i7++) {
            arrayList.add(new b(Math.round(iArr[i7] * f7), iArr2[i7]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fy c(int i7, int i8, int i9, List list, cj cjVar, String str, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        int length2 = iArr4.length;
        int i10 = 1;
        ar.a(length == length2);
        ar.a(iArr2.length == length2);
        ar.a(iArr3.length == length2);
        List listB = b(iArr, 1.0f, iArr4);
        List listB2 = b(iArr2, 1.0f, iArr4);
        List listB3 = b(iArr3, 1.0f, iArr4);
        ar.k(listB.size() == listB2.size());
        ar.k(listB.size() == listB3.size());
        fv fvVar = (fv) fy.f12099a.q();
        int i11 = 0;
        while (i11 < listB.size()) {
            e eVar = (e) listB.get(i11);
            e eVar2 = (e) listB2.get(i11);
            e eVar3 = (e) listB3.get(i11);
            ar.k(eVar.b() == eVar2.b() ? i10 : 0);
            ar.k(eVar.b() == eVar3.b() ? i10 : 0);
            fh fhVar = (fh) fi.f12037a.q();
            hz hzVar = hz.f12260a;
            hy hyVar = (hy) hzVar.q();
            int iA = eVar3.a() * 8;
            if (!hyVar.f15117b.G()) {
                hyVar.x();
            }
            bi biVar = hyVar.f15117b;
            hz hzVar2 = (hz) biVar;
            hzVar2.f12262b |= 8;
            hzVar2.f12265e = iA;
            if (!biVar.G()) {
                hyVar.x();
            }
            hz hzVar3 = (hz) hyVar.f15117b;
            hzVar3.f12262b |= i10;
            hzVar3.f12263c = i7;
            fhVar.c(hyVar);
            hy hyVar2 = (hy) hzVar.q();
            int iA2 = eVar2.a() * 8;
            if (!hyVar2.f15117b.G()) {
                hyVar2.x();
            }
            bi biVar2 = hyVar2.f15117b;
            hz hzVar4 = (hz) biVar2;
            hzVar4.f12262b |= 8;
            hzVar4.f12265e = iA2;
            if (!biVar2.G()) {
                hyVar2.x();
            }
            hz hzVar5 = (hz) hyVar2.f15117b;
            hzVar5.f12262b |= i10;
            hzVar5.f12263c = i8;
            fhVar.c(hyVar2);
            hy hyVar3 = (hy) hzVar.q();
            int iA3 = eVar.a() * 8;
            if (!hyVar3.f15117b.G()) {
                hyVar3.x();
            }
            bi biVar3 = hyVar3.f15117b;
            hz hzVar6 = (hz) biVar3;
            hzVar6.f12262b |= 8;
            hzVar6.f12265e = iA3;
            if (!biVar3.G()) {
                hyVar3.x();
            }
            bi biVar4 = hyVar3.f15117b;
            hz hzVar7 = (hz) biVar4;
            hzVar7.f12262b |= 1;
            hzVar7.f12263c = i9;
            if (!biVar4.G()) {
                hyVar3.x();
            }
            hz hzVar8 = (hz) hyVar3.f15117b;
            bq bqVar = hzVar8.f12266f;
            if (!bqVar.c()) {
                hzVar8.f12266f = bi.w(bqVar);
            }
            com.google.android.libraries.navigation.internal.adh.b.n(list, hzVar8.f12266f);
            fhVar.c(hyVar3);
            int i12 = cjVar.f4784k;
            if (!fhVar.f15117b.G()) {
                fhVar.x();
            }
            fi fiVar = (fi) fhVar.f15117b;
            List list2 = listB;
            fiVar.f12039b |= 4;
            fiVar.f12044g = i12;
            if (str != null) {
                hy hyVar4 = (hy) hzVar.q();
                int iA4 = eVar.a() * 8;
                if (!hyVar4.f15117b.G()) {
                    hyVar4.x();
                }
                bi biVar5 = hyVar4.f15117b;
                hz hzVar9 = (hz) biVar5;
                hzVar9.f12262b |= 8;
                hzVar9.f12265e = iA4;
                if (!biVar5.G()) {
                    hyVar4.x();
                }
                hz hzVar10 = (hz) hyVar4.f15117b;
                hzVar10.f12262b |= 64;
                hzVar10.f12268h = str;
                fhVar.c(hyVar4);
            } else {
                hy hyVar5 = (hy) hzVar.q();
                if (!hyVar5.f15117b.G()) {
                    hyVar5.x();
                }
                bi biVar6 = hyVar5.f15117b;
                hz hzVar11 = (hz) biVar6;
                hzVar11.f12262b |= 8;
                hzVar11.f12265e = 0;
                if (!biVar6.G()) {
                    hyVar5.x();
                }
                hz hzVar12 = (hz) hyVar5.f15117b;
                hzVar12.f12262b |= 1;
                hzVar12.f12263c = 0;
                fhVar.c(hyVar5);
            }
            da daVar = (da) db.f11764a.q();
            int iB = eVar.b();
            if (!daVar.f15117b.G()) {
                daVar.x();
            }
            bi biVar7 = daVar.f15117b;
            db dbVar = (db) biVar7;
            dbVar.f11766b |= 1;
            dbVar.f11767c = iB;
            if (!biVar7.G()) {
                daVar.x();
            }
            db dbVar2 = (db) daVar.f15117b;
            fi fiVar2 = (fi) fhVar.v();
            fiVar2.getClass();
            dbVar2.f11770f = fiVar2;
            dbVar2.f11766b |= 8;
            fvVar.c(daVar);
            i11++;
            listB = list2;
            listB2 = listB2;
            i10 = 1;
        }
        return (fy) fvVar.v();
    }
}
