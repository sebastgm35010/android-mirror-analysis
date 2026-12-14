package com.google.android.libraries.navigation.internal.cs;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.kb;
import com.google.android.libraries.navigation.internal.bs.cb;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ba extends au {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bs.bd f21973d;

    public ba(com.google.android.libraries.navigation.internal.bs.bd bdVar, com.google.android.libraries.geo.mapcore.api.model.ak akVar) {
        super(akVar);
        this.f21973d = bdVar;
    }

    public static String f(Resources resources, int i7) {
        String[] stringArray = resources.getStringArray(com.google.android.libraries.navigation.internal.qa.a.f33183a);
        return stringArray[i7 % stringArray.length];
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    static er g(int i7, boolean z6, List list) {
        String str;
        em emVar = new em();
        for (int i8 = 0; i8 < list.size(); i8++) {
            com.google.android.libraries.navigation.internal.aco.az azVar = (com.google.android.libraries.navigation.internal.aco.az) list.get(i8);
            int iA = com.google.android.libraries.navigation.internal.aco.ay.a(azVar.f13409e);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.aco.ay.f13400a;
            }
            if (iA == i7) {
                if ((azVar.f13406b & 1) == 0) {
                    str = azVar.f13408d;
                } else {
                    com.google.android.libraries.navigation.internal.aco.ah ahVar = azVar.f13407c;
                    if (ahVar == null) {
                        ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                    }
                    com.google.android.libraries.navigation.internal.bu.d dVar = (com.google.android.libraries.navigation.internal.bu.d) com.google.android.libraries.navigation.internal.bu.l.b(ahVar);
                    str = dVar.f21243b;
                    String str2 = dVar.f21242a;
                    if (!z6 || str == null) {
                        if (str2 != null) {
                            str = str2;
                        } else {
                            str = azVar.f13408d;
                        }
                    }
                }
                emVar.h(str);
            }
        }
        return emVar.g();
    }

    public final com.google.android.libraries.navigation.internal.ya.an a() {
        return this.f21973d.f20980h.equals(com.google.android.libraries.navigation.internal.acv.al.BICYCLE) ? com.google.android.libraries.navigation.internal.ya.an.i(this.f21973d.f20977e) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    final com.google.android.libraries.navigation.internal.ya.an b(Context context) {
        com.google.android.libraries.navigation.internal.ya.an anVarA = a();
        if (!anVarA.g()) {
            return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
        id idVarF = ((cb) anVarA.c()).f();
        String string = null;
        if ((idVarF.f14137b & 1024) != 0) {
            com.google.android.libraries.navigation.internal.aco.ap apVar = idVarF.f14145j;
            if (apVar == null) {
                apVar = com.google.android.libraries.navigation.internal.aco.ap.f13377a;
            }
            for (com.google.android.libraries.navigation.internal.aco.ao aoVar : apVar.f13379b) {
                int iA = com.google.android.libraries.navigation.internal.aco.an.a(aoVar.f13375b);
                if (iA == 0) {
                    iA = com.google.android.libraries.navigation.internal.aco.an.f13364a;
                }
                int i7 = com.google.android.libraries.navigation.internal.aco.an.f13364a;
                if (iA != i7) {
                    ig.a aVar = ig.a.DELAY_NODATA;
                    int iA2 = com.google.android.libraries.navigation.internal.aco.an.a(aoVar.f13375b);
                    if (iA2 != 0) {
                        i7 = iA2;
                    }
                    if (i7 == 0) {
                        throw null;
                    }
                    switch (i7 - 1) {
                        case 1:
                            string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21524m);
                            break;
                        case 2:
                            string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21525n);
                            break;
                        case 3:
                            string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21528q);
                            break;
                        case 4:
                            string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21530s);
                            break;
                        case 5:
                            string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21526o);
                            break;
                        case 6:
                            string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21527p);
                            break;
                        case 7:
                            string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21529r);
                            break;
                    }
                }
            }
        }
        return com.google.android.libraries.navigation.internal.ya.an.h(string);
    }

    final com.google.android.libraries.navigation.internal.ya.an c(Resources resources, com.google.android.libraries.navigation.internal.bm.b bVar) {
        kb kbVarB = kb.b(this.f21973d.f20977e.f21096a.f14363x);
        if (kbVarB == null) {
            kbVarB = kb.UNKNOWN_LICENSE_PLATE_RESTRICTION;
        }
        int i7 = com.google.android.libraries.navigation.internal.qa.e.f33226n;
        int i8 = com.google.android.libraries.navigation.internal.qa.e.f33215c;
        int i9 = com.google.android.libraries.navigation.internal.qa.e.f33229q;
        com.google.android.libraries.navigation.internal.ya.an anVarI = bVar.b(3) ? com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(com.google.android.libraries.navigation.internal.qa.e.f33221i)) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
        String string = null;
        switch (kbVarB) {
            case EVEN_ONLY:
                string = resources.getString(i8);
                break;
            case ODD_ONLY:
                string = resources.getString(i7);
                break;
            case RODIZIO_1_2:
            case RODIZIO_3_4:
            case RODIZIO_5_6:
            case RODIZIO_7_8:
            case RODIZIO_9_0:
                string = resources.getString(i9, com.google.android.libraries.navigation.internal.bm.c.a(kbVarB).c(), com.google.android.libraries.navigation.internal.bm.c.b(kbVarB).c());
                break;
            case MANILA_1_2:
            case MANILA_3_4:
            case MANILA_5_6:
            case MANILA_7_8:
            case MANILA_9_0:
                if (anVarI.g()) {
                    string = resources.getString(((Integer) anVarI.c()).intValue(), com.google.android.libraries.navigation.internal.bm.c.a(kbVarB).c(), com.google.android.libraries.navigation.internal.bm.c.b(kbVarB).c());
                }
                break;
        }
        return string == null ? com.google.android.libraries.navigation.internal.ya.a.f39427a : com.google.android.libraries.navigation.internal.ya.an.i(string.toString());
    }

    public final er d(boolean z6) {
        return g(com.google.android.libraries.navigation.internal.aco.ay.f13402c, z6, this.f21973d.f20978f);
    }

    public final er e(boolean z6) {
        return g(com.google.android.libraries.navigation.internal.aco.ay.f13401b, z6, this.f21973d.f20978f);
    }
}
