package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.cm;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21102a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bs.e");

    /* JADX WARN: Multi-variable type inference failed */
    static a a(as[] asVarArr) {
        er erVarG;
        int i7;
        if (go.g(da.c(Arrays.asList(asVarArr)).g(), new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.bs.d
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                return ((as) obj).f20929b == null;
            }
        })) {
            return null;
        }
        em emVar = new em();
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < asVarArr.length; i10++) {
            if (i10 > 0) {
                as asVar = asVarArr[i10 - 1];
                if ((asVar.d().f14137b & 4) != 0) {
                    com.google.android.libraries.navigation.internal.aco.bm bmVar = asVar.d().f14140e;
                    if (bmVar == null) {
                        bmVar = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
                    }
                    i8 += bmVar.f13468c;
                    cm cmVar = asVar.d().f14144i;
                    if (cmVar == null) {
                        cmVar = cm.f13573a;
                    }
                    if ((cmVar.f13575b & 1) != 0) {
                        cm cmVar2 = asVar.d().f14144i;
                        if (cmVar2 == null) {
                            cmVar2 = cm.f13573a;
                        }
                        com.google.android.libraries.navigation.internal.zp.d dVar = cmVar2.f13576c;
                        if (dVar == null) {
                            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                        }
                        i7 = dVar.f42553c;
                    } else if ((asVar.d().f14137b & 8) != 0) {
                        com.google.android.libraries.navigation.internal.zp.d dVar2 = asVar.d().f14141f;
                        if (dVar2 == null) {
                            dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                        }
                        i7 = dVar2.f42553c;
                    } else {
                        ((com.google.android.libraries.navigation.internal.ye.h) f21102a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('9')).p("Missing Path information for AD polylines");
                        erVarG = lr.f40142a;
                    }
                    i9 += i7;
                } else {
                    ((com.google.android.libraries.navigation.internal.ye.h) f21102a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(':')).p("Missing Path information for AD polylines");
                    erVarG = lr.f40142a;
                }
                return new f(erVarG);
            }
            a aVar = asVarArr[i10].f20929b;
            if (aVar != null) {
                int i11 = 0;
                while (true) {
                    er erVar = ((f) aVar).f21103b;
                    if (i11 < ((lr) erVar).f40144c) {
                        c cVar = (c) erVar.get(i11);
                        g gVar = new g();
                        gVar.d(cVar.c() + i8);
                        gVar.b(cVar.a());
                        gVar.e(cVar.d() + i9);
                        gVar.c(cVar.b());
                        emVar.h(gVar.a());
                        i11++;
                    }
                }
            }
        }
        erVarG = emVar.g();
        return new f(erVarG);
    }
}
