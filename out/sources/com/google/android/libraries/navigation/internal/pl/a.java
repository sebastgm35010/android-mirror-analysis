package com.google.android.libraries.navigation.internal.pl;

import com.google.android.libraries.geo.mapcore.api.model.ai;
import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.navigation.internal.ps.be;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ak f31955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final be[] f31956b;

    public a(ak akVar) {
        this.f31955a = akVar;
        this.f31956b = null;
    }

    public final List a(List list) {
        ArrayList arrayListE = ht.e(list.size());
        Iterator it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            ak akVar = (ak) it.next();
            int iE = akVar.e() + i7;
            be[] beVarArr = this.f31956b;
            arrayListE.add(new a(akVar, beVarArr == null ? null : (be[]) Arrays.copyOfRange(beVarArr, i7, iE)));
            i7 = iE - 2;
        }
        return arrayListE;
    }

    final List b(boolean z6) {
        ak akVarA = this.f31955a;
        int iE = akVarA.e();
        ai aiVar = new ai(iE);
        aiVar.f3629b = akVarA.f3641f;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        boolean z7 = false;
        for (int i7 = 0; i7 < iE; i7++) {
            int i8 = true != z6 ? -1 : 0;
            akVarA.t(i7, zVar);
            if (z6) {
                int i9 = zVar.f3783a;
                if (i9 < i8) {
                    zVar.f3783a = i9 + 1073741824;
                    z7 = true;
                }
            } else {
                int i10 = zVar.f3783a;
                if (i10 > i8) {
                    zVar.f3783a = i10 - 1073741824;
                    z7 = true;
                }
            }
            aiVar.c(zVar);
        }
        if (z7) {
            akVarA = aiVar.a();
        }
        return a(akVarA.q(true != z6 ? -1073741824 : 0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f31955a.equals(aVar.f31955a) && Arrays.equals(this.f31956b, aVar.f31956b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31955a, Integer.valueOf(Arrays.hashCode(this.f31956b))});
    }

    public a(ak akVar, be[] beVarArr) {
        this.f31955a = akVar;
        this.f31956b = beVarArr;
    }

    public a(ak akVar, long[] jArr) {
        this.f31955a = akVar;
        this.f31956b = new be[jArr.length];
        for (int i7 = 0; i7 < jArr.length; i7++) {
            this.f31956b[i7] = new be(jArr[i7]);
        }
    }
}
