package com.google.android.libraries.navigation.internal.ea;

import android.content.res.Resources;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ace.cf;
import com.google.android.libraries.navigation.internal.ace.ch;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.ii;
import com.google.android.libraries.navigation.internal.ace.ik;
import com.google.android.libraries.navigation.internal.ace.il;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.afa.bz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nt.l f23606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f23607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bz f23608c = new bz();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f23609d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f23610e = new ArrayList();

    public v(com.google.android.libraries.navigation.internal.nt.l lVar, Resources resources) {
        this.f23606a = lVar;
        this.f23607b = resources;
    }

    final Object a(int i7) {
        Object objP = this.f23608c.p(i7);
        if (objP != null) {
            return objP;
        }
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        ii iiVar = (ii) il.f12319b.q();
        int color = this.f23607b.getColor(i7) & ViewCompat.MEASURED_SIZE_MASK;
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        bi biVar = iiVar.f15117b;
        il ilVar = (il) biVar;
        ilVar.f12321c |= 4;
        ilVar.f12324f = color | (-553648128);
        if (!biVar.G()) {
            iiVar.x();
        }
        bi biVar2 = iiVar.f15117b;
        il ilVar2 = (il) biVar2;
        ilVar2.f12321c |= 64;
        ilVar2.f12329k = 0;
        if (!biVar2.G()) {
            iiVar.x();
        }
        il.d((il) iiVar.f15117b);
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        il.e((il) iiVar.f15117b);
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        il.f((il) iiVar.f15117b);
        int i8 = ik.f12316c;
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        bi biVar3 = iiVar.f15117b;
        il ilVar3 = (il) biVar3;
        if (i8 == 0) {
            throw null;
        }
        ilVar3.f12334p = i8;
        ilVar3.f12321c |= 2048;
        if (!biVar3.G()) {
            iiVar.x();
        }
        bi biVar4 = iiVar.f15117b;
        il ilVar4 = (il) biVar4;
        ilVar4.f12321c |= 8;
        ilVar4.f12325g = 0;
        if (!biVar4.G()) {
            iiVar.x();
        }
        bi biVar5 = iiVar.f15117b;
        il ilVar5 = (il) biVar5;
        ilVar5.f12321c |= 16;
        ilVar5.f12326h = 6;
        if (!biVar5.G()) {
            iiVar.x();
        }
        bi biVar6 = iiVar.f15117b;
        il ilVar6 = (il) biVar6;
        ilVar6.f12321c |= 8192;
        ilVar6.f12338t = 2.0f;
        if (!biVar6.G()) {
            iiVar.x();
        }
        bi biVar7 = iiVar.f15117b;
        il ilVar7 = (il) biVar7;
        ilVar7.f12321c |= 16384;
        ilVar7.f12339u = 3.0f;
        if (!biVar7.G()) {
            iiVar.x();
        }
        il.h((il) iiVar.f15117b);
        iiVar.d(com.google.android.libraries.navigation.internal.ace.b.BOTTOM);
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar = (em) ehVar.f15117b;
        il ilVar8 = (il) iiVar.v();
        ilVar8.getClass();
        emVar.f11913h = ilVar8;
        emVar.f11907b |= 32;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar2 = (em) ehVar.v();
        emVar2.getClass();
        dbVar2.f11769e = emVar2;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        Object objC = this.f23606a.c((fy) fvVar.v());
        this.f23608c.a(i7, objC);
        return objC;
    }

    final Object b(int i7, int i8) {
        b bVar = new b(i7, i8);
        Object obj = this.f23609d.get(bVar);
        if (obj != null) {
            return obj;
        }
        float dimension = this.f23607b.getDimension(i8) / this.f23607b.getDisplayMetrics().density;
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        int color = this.f23607b.getColor(i7);
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar = (em) ehVar.f15117b;
        emVar.f11907b |= 1;
        emVar.f11908c = color;
        cf cfVar = (cf) ch.f11671a.q();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        bi biVar = cfVar.f15117b;
        ch chVar = (ch) biVar;
        chVar.f11673b |= 1;
        chVar.f11674c = (int) dimension;
        if (!biVar.G()) {
            cfVar.x();
        }
        ch chVar2 = (ch) cfVar.f15117b;
        chVar2.f11673b |= 2;
        chVar2.f11675d = 1;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar2 = (em) ehVar.f15117b;
        ch chVar3 = (ch) cfVar.v();
        chVar3.getClass();
        emVar2.f11912g = chVar3;
        emVar2.f11907b |= 16;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar3 = (em) ehVar.v();
        emVar3.getClass();
        dbVar2.f11769e = emVar3;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        Object objC = this.f23606a.c((fy) fvVar.v());
        this.f23609d.put(bVar, objC);
        return objC;
    }
}
