package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.aeg.cq;
import com.google.android.libraries.navigation.internal.aeg.cr;
import com.google.android.libraries.navigation.internal.aeg.cu;
import com.google.android.libraries.navigation.internal.aeg.cv;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f32479a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ps.ax");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f32480b = {76, 84, 73, 80, 10};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cv f32481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public cr f32482d;

    public static void b(Collection collection, Collection collection2, int i7, DataOutputStream dataOutputStream) throws IOException {
        cu cuVar = (cu) cv.f17955a.q();
        if (collection != null || collection2 != null) {
            cq cqVar = (cq) cr.f17944a.q();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!cqVar.f15117b.G()) {
                    cqVar.x();
                }
                cr crVar = (cr) cqVar.f15117b;
                str.getClass();
                com.google.android.libraries.navigation.internal.adh.bz bzVar = crVar.f17947c;
                if (!bzVar.c()) {
                    crVar.f17947c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                }
                crVar.f17947c.add(str);
            }
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (!cqVar.f15117b.G()) {
                    cqVar.x();
                }
                cr crVar2 = (cr) cqVar.f15117b;
                str2.getClass();
                com.google.android.libraries.navigation.internal.adh.bz bzVar2 = crVar2.f17948d;
                if (!bzVar2.c()) {
                    crVar2.f17948d = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                }
                crVar2.f17948d.add(str2);
            }
            if (!cqVar.f15117b.G()) {
                cqVar.x();
            }
            cr crVar3 = (cr) cqVar.f15117b;
            crVar3.f17946b |= 1;
            crVar3.f17949e = i7;
            if (!cuVar.f15117b.G()) {
                cuVar.x();
            }
            cv cvVar = (cv) cuVar.f15117b;
            cr crVar4 = (cr) cqVar.v();
            crVar4.getClass();
            cvVar.f17958c = crVar4;
            cvVar.f17957b |= 4;
        }
        dataOutputStream.write(f32480b);
        com.google.android.libraries.navigation.internal.adh.bi biVarV = cuVar.v();
        new DataOutputStream(dataOutputStream).writeInt(biVarV.p());
        biVarV.l(dataOutputStream);
    }

    public final cr a() {
        cv cvVar;
        if (this.f32482d == null && (cvVar = this.f32481c) != null && (cvVar.f17957b & 4) != 0) {
            cr crVar = cvVar.f17958c;
            if (crVar == null) {
                crVar = cr.f17944a;
            }
            this.f32482d = crVar;
        }
        return this.f32482d;
    }
}
