package com.google.android.libraries.navigation.internal.bw;

import android.content.Context;
import com.google.android.apps.gmm.personalplaces.resources.R;
import com.google.android.libraries.navigation.internal.acn.ar;
import com.google.android.libraries.navigation.internal.acn.t;
import com.google.android.libraries.navigation.internal.aco.lc;
import com.google.android.libraries.navigation.internal.aco.le;
import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.aco.lq;
import com.google.android.libraries.navigation.internal.aco.lt;
import com.google.android.libraries.navigation.internal.aco.lv;
import com.google.android.libraries.navigation.internal.aco.lx;
import com.google.android.libraries.navigation.internal.aco.ly;
import com.google.android.libraries.navigation.internal.acv.ab;
import com.google.android.libraries.navigation.internal.bs.ac;
import com.google.android.libraries.navigation.internal.bs.cf;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.bs.q;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    /* JADX WARN: Code duplicated, block: B:102:0x010a  */
    /* JADX WARN: Code duplicated, block: B:104:0x010e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0117  */
    /* JADX WARN: Code duplicated, block: B:111:0x0122  */
    /* JADX WARN: Code duplicated, block: B:112:0x0125  */
    /* JADX WARN: Code duplicated, block: B:115:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x012f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0135  */
    /* JADX WARN: Code duplicated, block: B:123:0x0140  */
    /* JADX WARN: Code duplicated, block: B:125:0x0148  */
    /* JADX WARN: Code duplicated, block: B:133:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00df  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x00fe  */
    public static er a(ac acVar, Context context) {
        le leVar;
        le leVar2;
        le leVar3;
        lq lqVar;
        lq lqVar2;
        q qVar;
        le leVar4;
        le leVar5;
        le leVar6;
        le leVar7;
        le leVar8;
        le leVar9;
        le leVar10;
        le leVar11;
        le leVar12;
        le leVar13;
        le leVar14;
        le leVar15;
        le leVar16;
        le leVar17;
        int iA;
        t tVar;
        lx lxVar;
        ab abVar;
        ar arVarB;
        com.google.android.libraries.navigation.internal.aco.b bVar;
        lc lcVar;
        em emVar = new em();
        for (int i7 = 0; i7 < acVar.d(); i7++) {
            String strK = acVar.k();
            ly lyVarH = acVar.h(i7);
            int iA2 = lv.a(lyVarH.f14503d);
            if (iA2 == 0) {
                iA2 = lv.f14489a;
            }
            int i8 = lv.f14489a;
            cg cgVarI = null;
            if (iA2 == i8) {
                leVar = lyVarH.f14502c;
                if (leVar == null) {
                    leVar2 = le.f14419a;
                } else {
                    leVar2 = leVar;
                }
                if ((leVar2.f14421b & 1) == 0) {
                    if (leVar == null) {
                        leVar3 = le.f14419a;
                    } else {
                        leVar3 = leVar;
                    }
                    lqVar = leVar3.f14422c;
                    if (lqVar == null) {
                        lqVar = lq.f14461a;
                    }
                    if (leVar == null) {
                        leVar = le.f14419a;
                    }
                    lqVar2 = leVar.f14422c;
                    if (lqVar2 == null) {
                        lqVar2 = lq.f14461a;
                    }
                    qVar = new q(cg.N(lqVar2, context));
                    if ((lqVar.f14463b & 256) == 0) {
                        b(context, qVar, lyVarH);
                    }
                    leVar4 = lyVarH.f14502c;
                    if (leVar4 == null) {
                        leVar5 = le.f14419a;
                    } else {
                        leVar5 = leVar4;
                    }
                    if ((leVar5.f14421b & 256) != 0) {
                        if (leVar4 == null) {
                            leVar4 = le.f14419a;
                        }
                        lcVar = leVar4.f14424e;
                        if (lcVar == null) {
                            lcVar = lc.f14417a;
                        }
                        qVar.E(lcVar);
                    }
                    leVar6 = lyVarH.f14502c;
                    if (leVar6 == null) {
                        leVar6 = le.f14419a;
                    }
                    qVar.F(leVar6.f14425f);
                    leVar7 = lyVarH.f14502c;
                    if (leVar7 == null) {
                        leVar8 = le.f14419a;
                    } else {
                        leVar8 = leVar7;
                    }
                    if ((leVar8.f14421b & 2) != 0) {
                        if (leVar7 == null) {
                            leVar7 = le.f14419a;
                        }
                        bVar = leVar7.f14423d;
                        if (bVar == null) {
                            bVar = com.google.android.libraries.navigation.internal.aco.b.f13411a;
                        }
                        qVar.J(bVar);
                    }
                    leVar9 = lyVarH.f14502c;
                    if (leVar9 == null) {
                        leVar10 = le.f14419a;
                    } else {
                        leVar10 = leVar9;
                    }
                    if ((leVar10.f14421b & 2048) != 0) {
                        if (leVar9 == null) {
                            leVar9 = le.f14419a;
                        }
                        arVarB = ar.b(leVar9.f14426g);
                        if (arVarB == null) {
                            arVarB = ar.UNKNOWN_PARKING_DIFFICULTY;
                        }
                        qVar.t(arVarB);
                    }
                    leVar11 = lyVarH.f14502c;
                    if (leVar11 == null) {
                        leVar12 = le.f14419a;
                    } else {
                        leVar12 = leVar11;
                    }
                    if ((leVar12.f14421b & 8192) != 0) {
                        if (leVar11 == null) {
                            leVar11 = le.f14419a;
                        }
                        abVar = leVar11.f14427h;
                        if (abVar == null) {
                            abVar = ab.f14743a;
                        }
                        qVar.M(abVar);
                    }
                    if (!aq.c(strK)) {
                        qVar.f21148g = strK;
                    }
                    leVar13 = lyVarH.f14502c;
                    if (leVar13 == null) {
                        leVar14 = le.f14419a;
                    } else {
                        leVar14 = leVar13;
                    }
                    if ((leVar14.f14421b & 32768) != 0) {
                        if (leVar13 == null) {
                            leVar13 = le.f14419a;
                        }
                        qVar.f21149h = leVar13.f14428i;
                    }
                    if ((lyVarH.f14501b & 64) != 0) {
                        lxVar = lyVarH.f14505f;
                        if (lxVar == null) {
                            lxVar = lx.f14495a;
                        }
                        qVar.H(lxVar);
                    }
                    leVar15 = lyVarH.f14502c;
                    if (leVar15 == null) {
                        leVar15 = le.f14419a;
                    }
                    qVar.q(leVar15.f14429j);
                    leVar16 = lyVarH.f14502c;
                    if (leVar16 == null) {
                        leVar17 = le.f14419a;
                    } else {
                        leVar17 = leVar16;
                    }
                    if ((leVar17.f14421b & 131072) != 0) {
                        if (leVar16 == null) {
                            leVar16 = le.f14419a;
                        }
                        tVar = leVar16.f14430k;
                        if (tVar == null) {
                            tVar = t.f13289a;
                        }
                        qVar.K(tVar);
                    }
                    if ((lyVarH.f14501b & 128) != 0) {
                        iA = lt.a(lyVarH.f14506g);
                        if (iA == 0) {
                            iA = lt.f14484a;
                        }
                        qVar.f21100j = iA;
                    }
                    cgVarI = qVar.I();
                }
            } else {
                int iA3 = lv.a(lyVarH.f14503d);
                if (iA3 != 0) {
                    i8 = iA3;
                }
                if (i8 == lv.f14490b) {
                    leVar = lyVarH.f14502c;
                    if (leVar == null) {
                        leVar2 = le.f14419a;
                    } else {
                        leVar2 = leVar;
                    }
                    if ((leVar2.f14421b & 1) == 0) {
                        if (leVar == null) {
                            leVar3 = le.f14419a;
                        } else {
                            leVar3 = leVar;
                        }
                        lqVar = leVar3.f14422c;
                        if (lqVar == null) {
                            lqVar = lq.f14461a;
                        }
                        if (leVar == null) {
                            leVar = le.f14419a;
                        }
                        lqVar2 = leVar.f14422c;
                        if (lqVar2 == null) {
                            lqVar2 = lq.f14461a;
                        }
                        qVar = new q(cg.N(lqVar2, context));
                        if ((lqVar.f14463b & 256) == 0) {
                            b(context, qVar, lyVarH);
                        }
                        leVar4 = lyVarH.f14502c;
                        if (leVar4 == null) {
                            leVar5 = le.f14419a;
                        } else {
                            leVar5 = leVar4;
                        }
                        if ((leVar5.f14421b & 256) != 0) {
                            if (leVar4 == null) {
                                leVar4 = le.f14419a;
                            }
                            lcVar = leVar4.f14424e;
                            if (lcVar == null) {
                                lcVar = lc.f14417a;
                            }
                            qVar.E(lcVar);
                        }
                        leVar6 = lyVarH.f14502c;
                        if (leVar6 == null) {
                            leVar6 = le.f14419a;
                        }
                        qVar.F(leVar6.f14425f);
                        leVar7 = lyVarH.f14502c;
                        if (leVar7 == null) {
                            leVar8 = le.f14419a;
                        } else {
                            leVar8 = leVar7;
                        }
                        if ((leVar8.f14421b & 2) != 0) {
                            if (leVar7 == null) {
                                leVar7 = le.f14419a;
                            }
                            bVar = leVar7.f14423d;
                            if (bVar == null) {
                                bVar = com.google.android.libraries.navigation.internal.aco.b.f13411a;
                            }
                            qVar.J(bVar);
                        }
                        leVar9 = lyVarH.f14502c;
                        if (leVar9 == null) {
                            leVar10 = le.f14419a;
                        } else {
                            leVar10 = leVar9;
                        }
                        if ((leVar10.f14421b & 2048) != 0) {
                            if (leVar9 == null) {
                                leVar9 = le.f14419a;
                            }
                            arVarB = ar.b(leVar9.f14426g);
                            if (arVarB == null) {
                                arVarB = ar.UNKNOWN_PARKING_DIFFICULTY;
                            }
                            qVar.t(arVarB);
                        }
                        leVar11 = lyVarH.f14502c;
                        if (leVar11 == null) {
                            leVar12 = le.f14419a;
                        } else {
                            leVar12 = leVar11;
                        }
                        if ((leVar12.f14421b & 8192) != 0) {
                            if (leVar11 == null) {
                                leVar11 = le.f14419a;
                            }
                            abVar = leVar11.f14427h;
                            if (abVar == null) {
                                abVar = ab.f14743a;
                            }
                            qVar.M(abVar);
                        }
                        if (!aq.c(strK)) {
                            qVar.f21148g = strK;
                        }
                        leVar13 = lyVarH.f14502c;
                        if (leVar13 == null) {
                            leVar14 = le.f14419a;
                        } else {
                            leVar14 = leVar13;
                        }
                        if ((leVar14.f14421b & 32768) != 0) {
                            if (leVar13 == null) {
                                leVar13 = le.f14419a;
                            }
                            qVar.f21149h = leVar13.f14428i;
                        }
                        if ((lyVarH.f14501b & 64) != 0) {
                            lxVar = lyVarH.f14505f;
                            if (lxVar == null) {
                                lxVar = lx.f14495a;
                            }
                            qVar.H(lxVar);
                        }
                        leVar15 = lyVarH.f14502c;
                        if (leVar15 == null) {
                            leVar15 = le.f14419a;
                        }
                        qVar.q(leVar15.f14429j);
                        leVar16 = lyVarH.f14502c;
                        if (leVar16 == null) {
                            leVar17 = le.f14419a;
                        } else {
                            leVar17 = leVar16;
                        }
                        if ((leVar17.f14421b & 131072) != 0) {
                            if (leVar16 == null) {
                                leVar16 = le.f14419a;
                            }
                            tVar = leVar16.f14430k;
                            if (tVar == null) {
                                tVar = t.f13289a;
                            }
                            qVar.K(tVar);
                        }
                        if ((lyVarH.f14501b & 128) != 0) {
                            iA = lt.a(lyVarH.f14506g);
                            if (iA == 0) {
                                iA = lt.f14484a;
                            }
                            qVar.f21100j = iA;
                        }
                        cgVarI = qVar.I();
                    }
                }
            }
            com.google.android.libraries.navigation.internal.ya.ar.q(cgVarI);
            emVar.h(cgVarI);
        }
        return emVar.g();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    static void b(Context context, cf cfVar, ly lyVar) {
        lh lhVarB;
        String string;
        String str;
        com.google.android.libraries.navigation.internal.ya.ar.q(lyVar);
        le leVar = lyVar.f14502c;
        lq lqVar = (leVar == null ? le.f14419a : leVar).f14422c;
        if (lqVar == null) {
            lqVar = lq.f14461a;
        }
        if ((lqVar.f14463b & 512) != 0) {
            if (leVar == null) {
                leVar = le.f14419a;
            }
            lq lqVar2 = leVar.f14422c;
            if (lqVar2 == null) {
                lqVar2 = lq.f14461a;
            }
            lhVarB = lh.b(lqVar2.f14472k);
            if (lhVarB == null) {
                lhVarB = lh.ENTITY_TYPE_DEFAULT;
            }
        } else {
            lhVarB = lh.ENTITY_TYPE_DEFAULT;
        }
        int iOrdinal = lhVarB.ordinal();
        if (iOrdinal == 0) {
            string = context.getString(com.google.android.libraries.navigation.internal.f.h.D);
        } else if (iOrdinal == 1) {
            string = context.getString(R.string.HOME_LOCATION);
        } else if (iOrdinal != 2) {
            le leVar2 = lyVar.f14502c;
            if (leVar2 == null) {
                leVar2 = le.f14419a;
            }
            if ((leVar2.f14421b & 2) != 0) {
                com.google.android.libraries.navigation.internal.aco.b bVar = leVar2.f14423d;
                if (bVar == null) {
                    bVar = com.google.android.libraries.navigation.internal.aco.b.f13411a;
                }
                if ((bVar.f13413b & 1) != 0) {
                    string = bVar.f13415d;
                } else if (bVar.f13414c.size() > 0) {
                    string = (String) bVar.f13414c.get(0);
                } else {
                    string = context.getString(com.google.android.libraries.navigation.internal.f.h.f24301u);
                }
            } else {
                lq lqVar3 = leVar2.f14422c;
                if ((2 & (lqVar3 == null ? lq.f14461a : lqVar3).f14463b) != 0) {
                    if (lqVar3 == null) {
                        lqVar3 = lq.f14461a;
                    }
                    if (!lqVar3.f14465d.isEmpty()) {
                        lq lqVar4 = leVar2.f14422c;
                        if (lqVar4 == null) {
                            lqVar4 = lq.f14461a;
                        }
                        string = lqVar4.f14465d;
                    } else if ((lyVar.f14501b & 8) != 0) {
                        str = lyVar.f14504e;
                        if (str.isEmpty()) {
                            string = context.getString(com.google.android.libraries.navigation.internal.f.h.f24301u);
                        } else {
                            string = str;
                        }
                    } else {
                        string = context.getString(com.google.android.libraries.navigation.internal.f.h.f24301u);
                    }
                } else if ((lyVar.f14501b & 8) != 0) {
                    str = lyVar.f14504e;
                    if (str.isEmpty()) {
                        string = str;
                    } else {
                        string = context.getString(com.google.android.libraries.navigation.internal.f.h.f24301u);
                    }
                } else {
                    string = context.getString(com.google.android.libraries.navigation.internal.f.h.f24301u);
                }
            }
        } else {
            string = context.getString(R.string.WORK_LOCATION);
        }
        if (aq.c(string)) {
            return;
        }
        ((q) cfVar).f21146e = string;
        cfVar.A(true);
    }
}
