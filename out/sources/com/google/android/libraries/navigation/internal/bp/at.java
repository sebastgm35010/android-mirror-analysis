package com.google.android.libraries.navigation.internal.bp;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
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
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
final class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final er f20643a = er.t(com.google.android.libraries.navigation.internal.ace.b.BOTTOM_RIGHT, com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT, com.google.android.libraries.navigation.internal.ace.b.TOP_RIGHT, com.google.android.libraries.navigation.internal.ace.b.TOP_LEFT);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.au f20644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f20645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f20646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f20647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f20648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f20649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f20650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f20651i;

    public at(Resources resources, com.google.android.libraries.navigation.internal.nu.au auVar) {
        this.f20644b = auVar;
        this.f20647e = auVar.c(((BitmapDrawable) resources.getDrawable(com.google.android.libraries.navigation.internal.f.d.f24252v)).getBitmap());
        this.f20648f = b(resources, auVar, false);
        this.f20649g = b(resources, auVar, true);
        fy fyVar = fy.f12099a;
        fv fvVar = (fv) fyVar.q();
        db dbVar = db.f11764a;
        da daVar = (da) dbVar.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        dbVar2.f11766b |= 1;
        dbVar2.f11767c = 0;
        em emVar = em.f11905a;
        eh ehVar = (eh) emVar.q();
        int color = resources.getColor(com.google.android.libraries.navigation.internal.f.b.f24222x);
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        bi biVar = ehVar.f15117b;
        em emVar2 = (em) biVar;
        emVar2.f11907b |= 1;
        emVar2.f11908c = color;
        if (!biVar.G()) {
            ehVar.x();
        }
        em emVar3 = (em) ehVar.f15117b;
        emVar3.f11907b |= 2;
        emVar3.f11909d = 0;
        ch chVar = ch.f11671a;
        cf cfVar = (cf) chVar.q();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        bi biVar2 = cfVar.f15117b;
        ch chVar2 = (ch) biVar2;
        chVar2.f11673b |= 4;
        chVar2.f11676e = 100;
        if (!biVar2.G()) {
            cfVar.x();
        }
        bi biVar3 = cfVar.f15117b;
        ch chVar3 = (ch) biVar3;
        chVar3.f11673b |= 1;
        chVar3.f11674c = 14;
        if (!biVar3.G()) {
            cfVar.x();
        }
        bi biVar4 = cfVar.f15117b;
        ch chVar4 = (ch) biVar4;
        chVar4.f11673b |= 2;
        chVar4.f11675d = 8;
        if (!biVar4.G()) {
            cfVar.x();
        }
        ch chVar5 = (ch) cfVar.f15117b;
        chVar5.f11673b |= 32;
        chVar5.f11678g = 5;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar4 = (em) ehVar.f15117b;
        ch chVar6 = (ch) cfVar.v();
        chVar6.getClass();
        emVar4.f11912g = chVar6;
        emVar4.f11907b |= 16;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar3 = (db) daVar.f15117b;
        em emVar5 = (em) ehVar.v();
        emVar5.getClass();
        dbVar3.f11769e = emVar5;
        dbVar3.f11766b |= 4;
        fvVar.c(daVar);
        this.f20650h = auVar.a((fy) fvVar.v());
        this.f20645c = a(resources, auVar, false);
        this.f20646d = a(resources, auVar, true);
        fv fvVar2 = (fv) fyVar.q();
        da daVar2 = (da) dbVar.q();
        if (!daVar2.f15117b.G()) {
            daVar2.x();
        }
        db dbVar4 = (db) daVar2.f15117b;
        dbVar4.f11766b |= 1;
        dbVar4.f11767c = 0;
        eh ehVar2 = (eh) emVar.q();
        if (!ehVar2.f15117b.G()) {
            ehVar2.x();
        }
        em emVar6 = (em) ehVar2.f15117b;
        emVar6.f11907b |= 1;
        emVar6.f11908c = ViewCompat.MEASURED_STATE_MASK;
        cf cfVar2 = (cf) chVar.q();
        if (!cfVar2.f15117b.G()) {
            cfVar2.x();
        }
        bi biVar5 = cfVar2.f15117b;
        ch chVar7 = (ch) biVar5;
        chVar7.f11673b |= 4;
        chVar7.f11676e = 100;
        if (!biVar5.G()) {
            cfVar2.x();
        }
        ch chVar8 = (ch) cfVar2.f15117b;
        chVar8.f11673b = 1 | chVar8.f11673b;
        chVar8.f11674c = 11;
        if (!ehVar2.f15117b.G()) {
            ehVar2.x();
        }
        em emVar7 = (em) ehVar2.f15117b;
        ch chVar9 = (ch) cfVar2.v();
        chVar9.getClass();
        emVar7.f11912g = chVar9;
        emVar7.f11907b |= 16;
        if (!daVar2.f15117b.G()) {
            daVar2.x();
        }
        db dbVar5 = (db) daVar2.f15117b;
        em emVar8 = (em) ehVar2.v();
        emVar8.getClass();
        dbVar5.f11769e = emVar8;
        dbVar5.f11766b |= 4;
        fvVar2.c(daVar2);
        this.f20651i = auVar.a((fy) fvVar2.v());
    }

    private static com.google.android.libraries.navigation.internal.nu.an a(Resources resources, com.google.android.libraries.navigation.internal.nu.au auVar, boolean z6) {
        int color = z6 ? resources.getColor(com.google.android.libraries.navigation.internal.qa.b.f33184a) : -1;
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
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        bi biVar = iiVar.f15117b;
        il ilVar = (il) biVar;
        ilVar.f12321c |= 4;
        ilVar.f12324f = color;
        int i7 = ik.f12315b;
        if (!biVar.G()) {
            iiVar.x();
        }
        bi biVar2 = iiVar.f15117b;
        il ilVar2 = (il) biVar2;
        if (i7 == 0) {
            throw null;
        }
        ilVar2.f12334p = i7;
        ilVar2.f12321c |= 2048;
        if (!biVar2.G()) {
            iiVar.x();
        }
        bi biVar3 = iiVar.f15117b;
        il ilVar3 = (il) biVar3;
        ilVar3.f12321c |= 64;
        ilVar3.f12329k = 0;
        if (!biVar3.G()) {
            iiVar.x();
        }
        il.d((il) iiVar.f15117b);
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        il.f((il) iiVar.f15117b);
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        il.e((il) iiVar.f15117b);
        if (!iiVar.f15117b.G()) {
            iiVar.x();
        }
        bi biVar4 = iiVar.f15117b;
        il ilVar4 = (il) biVar4;
        ilVar4.f12321c |= 8192;
        ilVar4.f12338t = 8.0f;
        if (!biVar4.G()) {
            iiVar.x();
        }
        bi biVar5 = iiVar.f15117b;
        il ilVar5 = (il) biVar5;
        ilVar5.f12321c |= 16384;
        ilVar5.f12339u = 4.0f;
        if (!biVar5.G()) {
            iiVar.x();
        }
        bi biVar6 = iiVar.f15117b;
        il ilVar6 = (il) biVar6;
        ilVar6.f12321c |= 32;
        ilVar6.f12327i = 14;
        if (!biVar6.G()) {
            iiVar.x();
        }
        bi biVar7 = iiVar.f15117b;
        il ilVar7 = (il) biVar7;
        ilVar7.f12321c |= 16;
        ilVar7.f12326h = 6;
        if (!biVar7.G()) {
            iiVar.x();
        }
        il.g((il) iiVar.f15117b);
        iiVar.c(f20643a);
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
        return auVar.a((fy) fvVar.v());
    }

    private static com.google.android.libraries.navigation.internal.nu.an b(Resources resources, com.google.android.libraries.navigation.internal.nu.au auVar, boolean z6) {
        int i7 = z6 ? com.google.android.libraries.navigation.internal.f.b.H : com.google.android.libraries.navigation.internal.f.b.f24210l;
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        int color = resources.getColor(i7);
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        bi biVar = ehVar.f15117b;
        em emVar = (em) biVar;
        emVar.f11907b |= 1;
        emVar.f11908c = color;
        if (!biVar.G()) {
            ehVar.x();
        }
        em emVar2 = (em) ehVar.f15117b;
        emVar2.f11907b |= 2;
        emVar2.f11909d = 0;
        cf cfVar = (cf) ch.f11671a.q();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        bi biVar2 = cfVar.f15117b;
        ch chVar = (ch) biVar2;
        chVar.f11673b |= 4;
        chVar.f11676e = 100;
        if (!biVar2.G()) {
            cfVar.x();
        }
        bi biVar3 = cfVar.f15117b;
        ch chVar2 = (ch) biVar3;
        chVar2.f11673b |= 1;
        chVar2.f11674c = 16;
        if (!biVar3.G()) {
            cfVar.x();
        }
        bi biVar4 = cfVar.f15117b;
        ch chVar3 = (ch) biVar4;
        chVar3.f11673b |= 2;
        chVar3.f11675d = 1;
        if (!biVar4.G()) {
            cfVar.x();
        }
        ch chVar4 = (ch) cfVar.f15117b;
        chVar4.f11673b |= 32;
        chVar4.f11678g = 5;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar3 = (em) ehVar.f15117b;
        ch chVar5 = (ch) cfVar.v();
        chVar5.getClass();
        emVar3.f11912g = chVar5;
        emVar3.f11907b |= 16;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar4 = (em) ehVar.v();
        emVar4.getClass();
        dbVar2.f11769e = emVar4;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        return auVar.a((fy) fvVar.v());
    }
}
