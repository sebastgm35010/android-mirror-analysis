package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.fh;
import com.google.android.libraries.navigation.internal.ace.fi;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.au f21854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f21855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f21856c;

    public o(com.google.android.libraries.navigation.internal.nu.au styles) {
        Intrinsics.j(styles, "styles");
        this.f21854a = styles;
        this.f21855b = LazyKt__LazyJVMKt.b(new k(this));
        this.f21856c = LazyKt__LazyJVMKt.b(new m(this));
        LazyKt__LazyJVMKt.b(new l(this));
        LazyKt__LazyJVMKt.b(new n(this));
    }

    @Override // com.google.android.libraries.navigation.internal.cr.j
    public final com.google.android.libraries.navigation.internal.nu.an a(boolean z6) {
        return z6 ? (com.google.android.libraries.navigation.internal.nu.an) this.f21855b.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String() : (com.google.android.libraries.navigation.internal.nu.an) this.f21856c.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public final com.google.android.libraries.navigation.internal.nu.an b(boolean z6) {
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        fh fhVar = (fh) fi.f12037a.q();
        if (!fhVar.f15117b.G()) {
            fhVar.x();
        }
        int i7 = true != z6 ? 180001 : 180010;
        fi fiVar = (fi) fhVar.f15117b;
        fiVar.f12039b |= 4;
        fiVar.f12044g = i7;
        hz hzVar = hz.f12260a;
        hy hyVar = (hy) hzVar.q();
        if (!hyVar.f15117b.G()) {
            hyVar.x();
        }
        int i8 = true != z6 ? -9796649 : -15784203;
        com.google.android.libraries.navigation.internal.adh.bi biVar = hyVar.f15117b;
        hz hzVar2 = (hz) biVar;
        hzVar2.f12262b |= 1;
        hzVar2.f12263c = i8;
        if (!biVar.G()) {
            hyVar.x();
        }
        hz hzVar3 = (hz) hyVar.f15117b;
        hzVar3.f12262b |= 8;
        hzVar3.f12265e = 72;
        fhVar.c(hyVar);
        hy hyVar2 = (hy) hzVar.q();
        if (!hyVar2.f15117b.G()) {
            hyVar2.x();
        }
        int i9 = true != z6 ? -4403461 : -15772673;
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = hyVar2.f15117b;
        hz hzVar4 = (hz) biVar2;
        hzVar4.f12262b = 1 | hzVar4.f12262b;
        hzVar4.f12263c = i9;
        if (!biVar2.G()) {
            hyVar2.x();
        }
        hz hzVar5 = (hz) hyVar2.f15117b;
        hzVar5.f12262b |= 8;
        hzVar5.f12265e = 48;
        fhVar.c(hyVar2);
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        com.google.android.libraries.navigation.internal.nu.au auVar = this.f21854a;
        db dbVar2 = (db) daVar.f15117b;
        fi fiVar2 = (fi) fhVar.v();
        fiVar2.getClass();
        dbVar2.f11770f = fiVar2;
        dbVar2.f11766b |= 8;
        fvVar.c(daVar);
        com.google.android.libraries.navigation.internal.nu.s sVarA = auVar.a((fy) fvVar.v());
        Intrinsics.i(sVarA, "createMapStyle(...)");
        return sVarA;
    }

    public final com.google.android.libraries.navigation.internal.nu.an c(boolean z6) {
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        fh fhVar = (fh) fi.f12037a.q();
        if (!fhVar.f15117b.G()) {
            fhVar.x();
        }
        int i7 = true != z6 ? 180001 : 180010;
        fi fiVar = (fi) fhVar.f15117b;
        fiVar.f12039b |= 4;
        fiVar.f12044g = i7;
        hy hyVar = (hy) hz.f12260a.q();
        if (!hyVar.f15117b.G()) {
            hyVar.x();
        }
        int i8 = true != z6 ? -6684775 : -16711936;
        com.google.android.libraries.navigation.internal.adh.bi biVar = hyVar.f15117b;
        hz hzVar = (hz) biVar;
        hzVar.f12262b = 1 | hzVar.f12262b;
        hzVar.f12263c = i8;
        if (!biVar.G()) {
            hyVar.x();
        }
        hz hzVar2 = (hz) hyVar.f15117b;
        hzVar2.f12262b |= 8;
        hzVar2.f12265e = 24;
        fhVar.d((hz) hyVar.v());
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        com.google.android.libraries.navigation.internal.nu.au auVar = this.f21854a;
        db dbVar2 = (db) daVar.f15117b;
        fi fiVar2 = (fi) fhVar.v();
        fiVar2.getClass();
        dbVar2.f11770f = fiVar2;
        dbVar2.f11766b |= 8;
        fvVar.c(daVar);
        com.google.android.libraries.navigation.internal.nu.s sVarA = auVar.a((fy) fvVar.v());
        Intrinsics.i(sVarA, "createMapStyle(...)");
        return sVarA;
    }
}
