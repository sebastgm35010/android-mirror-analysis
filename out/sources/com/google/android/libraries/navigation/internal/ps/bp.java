package com.google.android.libraries.navigation.internal.ps;

import android.util.SparseIntArray;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.ej;
import com.google.android.libraries.navigation.internal.ace.el;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.fi;
import com.google.android.libraries.navigation.internal.ace.fx;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.gg;
import com.google.android.libraries.navigation.internal.ace.ha;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.ace.ie;
import com.google.android.libraries.navigation.internal.ace.il;
import com.google.android.libraries.navigation.internal.ace.jl;
import com.google.android.libraries.navigation.internal.aef.ls;
import com.google.android.libraries.navigation.internal.afa.ey;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bp {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bn f32571c = new bn(0, new ai[]{ai.f32375c}, new byte[]{0}, null, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f32572d = new byte[0];

    /* JADX WARN: Code duplicated, block: B:101:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d3  */
    private static void f(db dbVar, bo boVar) {
        ab abVarA;
        com.google.android.libraries.navigation.internal.ace.n nVar;
        ah ahVar = boVar.f32566a;
        if ((dbVar.f11766b & 2) != 0) {
            com.google.android.libraries.navigation.internal.ace.ay ayVar = dbVar.f11768d;
            if (ayVar == null) {
                ayVar = com.google.android.libraries.navigation.internal.ace.ay.f11519a;
            }
            ahVar.f32372z = ayVar.f11524e;
            boVar.f32567b = ayVar.f11526g;
            int size = ayVar.f11522c.size();
            ahVar.f32348b = ayVar.f11527h;
            if (size > 0) {
                bm[] bmVarArr = new bm[size];
                for (int i7 = 0; i7 < size; i7++) {
                    bmVarArr[i7] = bm.a((hz) ayVar.f11522c.get(i7), null);
                }
                ahVar.f32356j = bmVarArr;
            } else {
                ahVar.f32356j = ai.f32374b;
            }
            ahVar.f32347a = ayVar.f11528i;
            if ((ayVar.f11521b & 2) != 0) {
                ahVar.f32353g = ayVar.f11525f;
            } else {
                ahVar.f32353g = 0;
            }
            ahVar.A = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(ayVar.f11529j, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP);
            ahVar.B = dbVar.f11767c;
            ahVar.C = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(ayVar.f11531l, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.WRAP_T);
            int iA = com.google.android.libraries.navigation.internal.ace.ax.a(ayVar.f11533n);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.ace.ax.f11514a;
            }
            ahVar.T = iA;
            int iA2 = com.google.android.libraries.navigation.internal.ace.at.a(ayVar.f11534o);
            if (iA2 == 0) {
                iA2 = com.google.android.libraries.navigation.internal.ace.at.f11504a;
            }
            ahVar.U = iA2;
            int iA3 = com.google.android.libraries.navigation.internal.ace.av.a(ayVar.f11535p);
            if (iA3 == 0) {
                iA3 = com.google.android.libraries.navigation.internal.ace.av.f11509a;
            }
            ahVar.V = iA3;
        }
        if ((dbVar.f11766b & 32) != 0) {
            jl jlVar = dbVar.f11771g;
            if (jlVar == null) {
                jlVar = jl.f12422a;
            }
            boVar.f32567b = jlVar.f12429g;
            ahVar.f32350d = jlVar.f12430h;
            int i8 = jlVar.f12424b;
            if ((i8 & 4) != 0) {
                ahVar.f32354h = jlVar.f12427e;
            } else {
                ahVar.f32354h = 0;
            }
            if ((i8 & 1) != 0) {
                ahVar.f32358l = new bm[]{new bm(jlVar.f12425c, ay.a(jlVar.f12426d), new int[0], 0.0f)};
            }
            int i9 = jlVar.f12424b;
            if ((i9 & 8) != 0) {
                ahVar.N = jlVar.f12428f;
            }
            if ((i9 & 128) != 0) {
                ahVar.O = Float.valueOf(jlVar.f12431i);
            }
            if ((i9 & 256) != 0) {
                ahVar.P = Float.valueOf(jlVar.f12432j);
            }
            if ((i9 & 1024) != 0) {
                ahVar.Q = Float.valueOf(jlVar.f12433k);
            }
            if ((i9 & 2048) != 0) {
                ahVar.R = Float.valueOf(jlVar.f12434l);
            }
        }
        if ((dbVar.f11766b & 8) != 0) {
            fi fiVar = dbVar.f11770f;
            if (fiVar == null) {
                fiVar = fi.f12037a;
            }
            boVar.f32567b = fiVar.f12044g;
            int i10 = fiVar.f12039b;
            if ((i10 & 256) != 0) {
                ahVar.f32369w = fiVar.f12048k;
            } else {
                ahVar.f32369w = 0.375f;
            }
            if ((i10 & 512) != 0) {
                ahVar.f32370x = fiVar.f12049l;
            } else {
                ahVar.f32370x = 0.375f;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.addAll(fiVar.f12040c);
            arrayList.addAll(fiVar.f12042e);
            int size2 = arrayList.size();
            if (fiVar.f12045h || size2 <= 0) {
                ahVar.f32357k = ai.f32374b;
            } else {
                ahVar.f32371y = fiVar.f12050m;
                bm[] bmVarArr2 = new bm[size2];
                for (int i11 = 0; i11 < size2; i11++) {
                    bmVarArr2[i11] = bm.a((hz) arrayList.get(i11), null);
                }
                k(fiVar, bmVarArr2);
                ahVar.f32357k = bmVarArr2;
            }
        }
        if ((dbVar.f11766b & 4) != 0) {
            em emVar = dbVar.f11769e;
            if (emVar == null) {
                emVar = em.f11905a;
            }
            boolean z6 = emVar.f11917l;
            ahVar.f32349c = z6;
            if (z6) {
                boVar.f32567b = 0;
                ahVar.f32360n = null;
                ahVar.f32361o = null;
                ahVar.f32362p = null;
            } else {
                boVar.f32567b = emVar.f11914i;
                ahVar.f32360n = bv.j(emVar);
                if ((emVar.f11907b & 32) != 0) {
                    il ilVar = emVar.f11913h;
                    if (ilVar == null) {
                        ilVar = il.f12319b;
                    }
                    ahVar.f32361o = bt.v(ilVar);
                    il ilVar2 = emVar.f11913h;
                    if (ilVar2 == null) {
                        ilVar2 = il.f12319b;
                    }
                    if (ilVar2.f12336r.size() > 0) {
                        il ilVar3 = emVar.f11913h;
                        if (ilVar3 == null) {
                            ilVar3 = il.f12319b;
                        }
                        abVarA = ab.a(ilVar3.f12336r);
                    }
                    if (emVar.f11910e.size() > 0) {
                        abVarA = ab.a(emVar.f11910e);
                    }
                    ahVar.f32362p = abVarA;
                    if ((emVar.f11907b & 131072) != 0) {
                        nVar = emVar.f11925t;
                        if (nVar == null) {
                            nVar = com.google.android.libraries.navigation.internal.ace.n.f12445a;
                        }
                        ahVar.a(nVar);
                    }
                    ahVar.M = emVar.f11927v;
                } else {
                    ahVar.f32361o = null;
                }
                abVarA = null;
                if (emVar.f11910e.size() > 0) {
                    abVarA = ab.a(emVar.f11910e);
                }
                ahVar.f32362p = abVarA;
                if ((emVar.f11907b & 131072) != 0) {
                    nVar = emVar.f11925t;
                    if (nVar == null) {
                        nVar = com.google.android.libraries.navigation.internal.ace.n.f12445a;
                    }
                    ahVar.a(nVar);
                }
                ahVar.M = emVar.f11927v;
            }
            int i12 = emVar.f11907b;
            if ((i12 & 1024) != 0) {
                ahVar.f32363q = ay.a(emVar.f11918m);
            }
            if ((i12 & 2048) != 0) {
                ahVar.f32364r = ay.a(emVar.f11919n);
            }
            if ((i12 & 4096) != 0) {
                ahVar.f32365s = ay.a(emVar.f11920o);
            }
            if ((i12 & 8192) != 0) {
                el elVarB = el.b(emVar.f11921p);
                if (elVarB == null) {
                    elVarB = el.SUBTITLE_ANNOTATE_UNKNOWN;
                }
                ahVar.F = elVarB;
            }
            if ((emVar.f11907b & 16384) != 0) {
                com.google.android.libraries.navigation.internal.ace.ah ahVar2 = (com.google.android.libraries.navigation.internal.ace.ah) com.google.android.libraries.navigation.internal.ace.ai.f11474a.q();
                int i13 = 0;
                while (true) {
                    com.google.android.libraries.navigation.internal.ace.ai aiVar = emVar.f11922q;
                    if (aiVar == null) {
                        aiVar = com.google.android.libraries.navigation.internal.ace.ai.f11474a;
                    }
                    if (i13 >= aiVar.f11476b.size()) {
                        break;
                    }
                    com.google.android.libraries.navigation.internal.ace.ai aiVar2 = emVar.f11922q;
                    if (aiVar2 == null) {
                        aiVar2 = com.google.android.libraries.navigation.internal.ace.ai.f11474a;
                    }
                    ahVar2.c(aiVar2.f11476b.d(i13));
                    i13++;
                }
                ahVar.G = (com.google.android.libraries.navigation.internal.ace.ai) ahVar2.v();
            }
            ahVar.H = emVar.f11923r;
            if ((emVar.f11907b & 128) != 0) {
                com.google.android.libraries.navigation.internal.ace.b bVarB = com.google.android.libraries.navigation.internal.ace.b.b(emVar.f11915j);
                if (bVarB == null) {
                    bVarB = com.google.android.libraries.navigation.internal.ace.b.CENTER;
                }
                ahVar.I = bVarB;
            }
            if (emVar.f11928w.size() > 0) {
                ahVar.J = ak.a(emVar);
            }
            if ((emVar.f11907b & 256) != 0) {
                ej ejVarB = ej.b(emVar.f11916k);
                if (ejVarB == null) {
                    ejVarB = ej.PROJECTION_SCREEN_ALIGNED;
                }
                if (ejVarB != ej.UNKNOWN_PROJECTION_BEHAVIOR) {
                    ej ejVarB2 = ej.b(emVar.f11916k);
                    if (ejVarB2 == null) {
                        ejVarB2 = ej.PROJECTION_SCREEN_ALIGNED;
                    }
                    ahVar.K = ejVarB2;
                }
            }
        }
        if ((dbVar.f11766b & 64) != 0) {
            ha haVar = dbVar.f11772h;
            if (haVar == null) {
                haVar = ha.f12196a;
            }
            ahVar.f32351e = haVar.f12200d;
            boVar.f32567b = haVar.f12199c;
            if (haVar.f12198b.size() == 20) {
                float[] fArr = new float[20];
                for (int i14 = 0; i14 < 20; i14++) {
                    float fD = haVar.f12198b.d(i14);
                    fArr[i14] = fD;
                    if (i14 % 5 == 4) {
                        fArr[i14] = fD * 255.0f;
                    }
                }
                ahVar.f32367u = fArr;
                if (haVar.f12200d) {
                    Arrays.toString(fArr);
                }
            } else {
                ahVar.f32367u = null;
            }
        }
        if ((dbVar.f11766b & 128) != 0) {
            gg ggVar = dbVar.f11773i;
            if (ggVar == null) {
                ggVar = gg.f12127a;
            }
            boVar.f32567b = ggVar.f12134g;
            int i15 = ggVar.f12129b;
            if ((i15 & 1) != 0) {
                ahVar.f32355i = ggVar.f12130c;
            } else {
                ahVar.f32355i = 0;
            }
            if ((i15 & 2) != 0) {
                ahVar.S = ay.a(ggVar.f12131d);
            }
            if ((i15 & 4) == 0 || (i15 & 8) == 0) {
                return;
            }
            ahVar.f32359m = new bm(ggVar.f12132e, ay.a(ggVar.f12133f), new int[0], 0.0f);
        }
    }

    public static SparseIntArray g(ie ieVar) {
        if (ieVar.f12305b.size() <= 0 || ieVar.f12306c.size() <= 0) {
            return null;
        }
        int iMin = Math.min(ieVar.f12305b.size(), ieVar.f12306c.size());
        SparseIntArray sparseIntArray = new SparseIntArray(iMin);
        while (true) {
            iMin--;
            if (iMin < 0) {
                return sparseIntArray;
            }
            sparseIntArray.put(ieVar.f12305b.d(iMin), ieVar.f12306c.d(iMin));
        }
    }

    public static s h(List list) throws IOException {
        s sVar = new s(list);
        bo boVar = new bo(false);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                bn bnVarJ = j((fy) it.next(), boVar);
                synchronized (sVar.f32770a) {
                    sVar.f32770a.size();
                    sVar.f32770a.add(bnVarJ);
                }
            } catch (IndexOutOfBoundsException e7) {
                throw new IOException("unpackProtoInTile: Error in parsing multiZoomStyle", e7);
            }
        }
        return sVar;
    }

    public static an i(byte[] bArr, com.google.android.libraries.navigation.internal.acg.c cVar, ls lsVar) throws IOException {
        try {
            float f7 = lsVar.f17549e;
            return new an(new an.a(bArr, cVar), lsVar.f17547c);
        } catch (IndexOutOfBoundsException e7) {
            throw new IOException("unpackProtoLazily: Error in parsing multiZoomStyleTable", e7);
        }
    }

    public static bn j(fy fyVar, bo boVar) {
        ie ieVar = fyVar.f12104e;
        if (ieVar == null) {
            ieVar = ie.f12303a;
        }
        SparseIntArray sparseIntArrayG = g(ieVar);
        int size = fyVar.f12102c.size();
        if (size <= 0) {
            return new bn(fyVar.f12101b, null, null, sparseIntArrayG, boVar.f32568c);
        }
        boVar.c(size);
        for (int i7 = 0; i7 < size; i7++) {
            db dbVar = (db) fyVar.f12102c.get(i7);
            f(dbVar, boVar);
            boVar.b(dbVar.f11767c);
        }
        bn bnVarA = boVar.a(fyVar.f12101b, sparseIntArrayG);
        if (fyVar.f12103d.size() != 0) {
            HashMap map = new HashMap();
            for (int i8 = 0; i8 < fyVar.f12103d.size(); i8++) {
                fx fxVar = (fx) fyVar.f12103d.get(i8);
                if (fxVar.f12097c.size() != 0) {
                    boVar.c(fxVar.f12097c.size());
                    for (int i9 = 0; i9 < fxVar.f12097c.size(); i9++) {
                        db dbVar2 = (db) fxVar.f12097c.get(i9);
                        f(dbVar2, boVar);
                        boVar.b(dbVar2.f11767c);
                    }
                    bn bnVarA2 = boVar.a(fyVar.f12101b, sparseIntArrayG);
                    for (int i10 = 0; i10 < fxVar.f12096b.size(); i10++) {
                        com.google.android.libraries.navigation.internal.acg.bo boVarB = com.google.android.libraries.navigation.internal.acg.bo.b(fxVar.f12096b.d(i10));
                        if (boVarB == null) {
                            boVarB = com.google.android.libraries.navigation.internal.acg.bo.UNKNOWN;
                        }
                        map.put(boVarB, bnVarA2);
                    }
                }
            }
            bnVarA.f32561e = map;
        }
        return bnVarA;
    }

    public static void k(fi fiVar, bm[] bmVarArr) {
        int i7 = fiVar.f12039b;
        if ((i7 & 16) == 0 && (i7 & 64) == 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            if (i8 >= bmVarArr.length) {
                for (bm bmVar : bmVarArr) {
                    if ((fiVar.f12039b & 16) != 0) {
                        bmVar.f32549j = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(fiVar.f12046i, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP);
                    }
                    if ((fiVar.f12039b & 64) != 0) {
                        bmVar.f32550k = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(fiVar.f12047j, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP);
                    }
                }
                return;
            }
            if (!bmVarArr[i8].f32549j.c() || !bmVarArr[i8].f32550k.c()) {
                return;
            } else {
                i8++;
            }
        }
    }

    public abstract int a();

    public abstract bn b(int i7);

    public abstract bn c(long j7);

    public abstract bn d(int i7, ey eyVar, br brVar);

    public abstract byte[] e();
}
