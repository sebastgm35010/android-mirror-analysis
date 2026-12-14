package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.graphics.Bitmap;
import com.google.android.libraries.geo.mapcore.renderer.em;
import com.google.android.libraries.geo.mapcore.renderer.eo;
import com.google.android.libraries.navigation.internal.ps.ba;
import com.google.android.libraries.navigation.internal.ps.bn;
import com.google.android.libraries.navigation.internal.ps.bp;
import com.google.android.libraries.navigation.internal.ps.bx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final bn f4068n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final bn f4069o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pp.c f4070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ah f4072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ah f4073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ah f4074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ah f4075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f4076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f4077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f4078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f4079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f4080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f4081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4082m;

    static {
        com.google.android.libraries.navigation.internal.ps.ai aiVar = com.google.android.libraries.navigation.internal.ps.ai.f32375c;
        com.google.android.libraries.navigation.internal.ps.ah ahVarF = aiVar.f();
        ahVarF.f32347a = false;
        ahVarF.f32353g = 1862270976;
        f4068n = bn.h(new com.google.android.libraries.navigation.internal.ps.ai(ahVarF));
        com.google.android.libraries.navigation.internal.ps.ah ahVarF2 = aiVar.f();
        ahVarF2.f32347a = false;
        ahVarF2.f32353g = -872415232;
        f4069o = bn.h(new com.google.android.libraries.navigation.internal.ps.ai(ahVarF2));
    }

    public ai() {
        this.f4070a = new com.google.android.libraries.navigation.internal.pp.c();
        this.f4072c = new ah(64);
        this.f4073d = new ah(16);
        this.f4074e = new ah(16);
        this.f4075f = new ah(4);
        this.f4076g = new ArrayList();
        this.f4077h = new ArrayList();
        this.f4078i = new ArrayList();
        this.f4079j = new ArrayList();
        this.f4080k = new ArrayList();
        this.f4081l = new HashMap();
        this.f4082m = false;
        this.f4071b = "client injected geometry";
    }

    public static bn b(com.google.android.libraries.navigation.internal.pb.d dVar) {
        int i7 = dVar.f31052c;
        if (i7 > 0) {
            return f4068n;
        }
        return i7 < 0 ? f4069o : bn.f32553a;
    }

    static boolean d(com.google.android.libraries.navigation.internal.pp.d dVar, com.google.android.libraries.navigation.internal.ps.ai aiVar, boolean z6) {
        int iE = 0;
        if (z6) {
            if (!aiVar.f32381i && aiVar.t()) {
                iE = aiVar.e();
            }
            dVar.f32300a = iE;
            dVar.f32301b = null;
            return true;
        }
        boolean z7 = aiVar.f32380h;
        int i7 = true != z7 ? -1 : 0;
        float[] fArr = aiVar.G;
        dVar.f32300a = i7;
        dVar.f32301b = fArr;
        int i8 = aiVar.H;
        if (z7 || i8 == dVar.f32302c) {
            return true;
        }
        dVar.f32302c = i8;
        return false;
    }

    public final byte a(ad adVar) {
        return this.f4072c.a(adVar);
    }

    public final void c(com.google.android.libraries.geo.mapcore.renderer.ax axVar) {
        this.f4082m = true;
        axVar.o();
    }

    public final boolean e(List list, ah ahVar, float f7) {
        com.google.android.libraries.navigation.internal.ps.ai aiVarE;
        for (af afVar : ahVar.b()) {
            byte bA = ahVar.a(afVar);
            ba baVar = afVar.f4064b;
            float f8 = baVar.e() ? f7 : afVar.f4065c;
            com.google.android.libraries.navigation.internal.pp.c cVar = this.f4070a;
            if (baVar.f()) {
                aiVarE = com.google.android.libraries.navigation.internal.ps.ai.f32375c;
            } else if (baVar.e()) {
                bp bpVar = cVar.f32297b;
                if (bpVar == null) {
                    aiVarE = com.google.android.libraries.navigation.internal.ps.ai.f32375c;
                } else {
                    int i7 = baVar.f32496e;
                    if (i7 != 0) {
                        aiVarE = bpVar.b(i7).e(f8);
                    } else {
                        long j7 = baVar.f32494c;
                        if (j7 != -1) {
                            aiVarE = bpVar.c(j7).e(f8);
                        } else {
                            int i8 = baVar.f32495d;
                            aiVarE = i8 != -1 ? bpVar.c(i8).e(f8) : com.google.android.libraries.navigation.internal.ps.ai.f32375c;
                        }
                    }
                }
            } else {
                bn bnVarC = baVar.c(cVar.f32296a);
                com.google.android.libraries.navigation.internal.ps.aq aqVar = cVar.f32299d;
                bn bnVarJ = aqVar != null ? bnVarC.j(aqVar.B) : null;
                aiVarE = bnVarJ != null ? bnVarJ.e(f8) : bnVarC.e(f8);
            }
            if (!((com.google.android.libraries.geo.mapcore.renderer.s) list.get(bA)).f5166b.g()) {
                ((com.google.android.libraries.geo.mapcore.renderer.s) list.get(bA)).a(aiVarE.H);
            }
            com.google.android.libraries.geo.mapcore.renderer.s sVar = (com.google.android.libraries.geo.mapcore.renderer.s) list.get(bA);
            int i9 = aiVarE.f32385m;
            boolean z6 = aiVarE.f32379g || !aiVarE.s();
            int i10 = aiVarE.H;
            if (!z6 && i10 != ((Integer) sVar.f5166b.e(0)).intValue()) {
                sVar.a(i10);
                return false;
            }
            if (true == z6) {
                i9 = 0;
            }
            sVar.f5165a = i9;
            if (aiVarE.m()) {
                aiVarE.d();
            }
            if (aiVarE.k()) {
                aiVarE.b();
            }
            if (aiVarE.l()) {
                aiVarE.c();
            }
            if (aiVarE.j()) {
                aiVarE.a();
            }
        }
        return true;
    }

    public final int f(ad adVar) {
        int iC = this.f4072c.c(adVar);
        if (iC == 1) {
            this.f4076g.add(new com.google.android.libraries.navigation.internal.pp.b());
        } else if (iC == 3) {
            new ag(this, "area", 64);
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1018)).s("Failure adding AreaStyleKey: %s", adVar);
        }
        return iC;
    }

    public final eo g(String str, com.google.android.libraries.navigation.internal.qh.h hVar, final com.google.android.libraries.geo.mapcore.renderer.ax axVar) {
        em emVar = axVar.f4559o;
        int iHashCode = str.hashCode();
        if (emVar != null) {
            eo eoVarG = emVar.g(iHashCode);
            if (eoVarG != null) {
                return eoVarG;
            }
            com.google.android.libraries.navigation.internal.qi.k kVarB = hVar.b(str, "GLVectorTileStyler#getResourceBitmap()", null);
            if (kVarB.o()) {
                Bitmap bitmapC = kVarB.c();
                if (bitmapC != null) {
                    return emVar.f(bitmapC, iHashCode, -1, 0, 0, 1.0f);
                }
            } else {
                kVarB.g(new com.google.android.libraries.navigation.internal.qi.g() { // from class: com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ac
                    @Override // com.google.android.libraries.navigation.internal.qi.g
                    public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
                        this.f4058a.c(axVar);
                    }
                });
                if (kVarB.o()) {
                    c(axVar);
                }
            }
        }
        return null;
    }

    public final void h(int i7, com.google.android.libraries.navigation.internal.qh.h hVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar) {
        eo eoVarG;
        eo eoVarG2;
        for (ad adVar : this.f4072c.b()) {
            byte bA = this.f4072c.a(adVar);
            ba baVar = adVar.f4064b;
            com.google.android.libraries.navigation.internal.ps.ai aiVarA = this.f4070a.a(baVar, baVar.e() ? i7 : adVar.f4065c);
            if (((com.google.android.libraries.navigation.internal.pp.b) this.f4076g.get(bA)).f32295o == null) {
                ((com.google.android.libraries.navigation.internal.pp.b) this.f4076g.get(bA)).f32295o = Integer.valueOf(aiVarA.H);
            }
            com.google.android.libraries.navigation.internal.pp.b bVar = (com.google.android.libraries.navigation.internal.pp.b) this.f4076g.get(bA);
            com.google.android.libraries.navigation.internal.pb.d dVar = adVar.f4060a;
            List list = this.f4077h;
            boolean z6 = !d.e(aiVarA, 2) || d.f(aiVarA, 2);
            if (dVar != null) {
                int i8 = dVar.f31052c;
                bVar.b(i8 > 0 ? 1862270976 : i8 < 0 ? -872415232 : 0, 0);
            } else {
                bVar.b(aiVarA.f32376d ? 0 : aiVarA.f32382j, z6 ? 0 : aiVarA.f32386n[0].f32541b);
            }
            bVar.f32283c = false;
            bVar.f32284d = false;
            bVar.f32285e = 0;
            bVar.f32286f = 0;
            bVar.f32287g = 0;
            bVar.f32288h = 0;
            bVar.f32289i = 0;
            bVar.f32290j = 0;
            bVar.f32291k = 0;
            bVar.f32292l = 0;
            bVar.f32293m = 0;
            bVar.f32294n = 0;
            if (axVar.f4559o != null && aiVarA.h()) {
                if (aiVarA.N != -1 && (eoVarG2 = g(((com.google.android.libraries.geo.mapcore.internal.vector.gl.a) aiVarA.O).f4342a, hVar, axVar)) != null) {
                    int iC = com.google.android.libraries.navigation.internal.pp.b.c(aiVarA.T, aiVarA.U, aiVarA.V);
                    bVar.f32290j = eoVarG2.f4994b;
                    bVar.f32291k = eoVarG2.f4995c;
                    bVar.f32292l = eoVarG2.f4996d;
                    bVar.f32293m = eoVarG2.f4997e;
                    bVar.f32294n = iC;
                    bVar.f32284d = true;
                    list.add(eoVarG2);
                }
                if (aiVarA.P != -1 && (eoVarG = g(((com.google.android.libraries.geo.mapcore.internal.vector.gl.a) aiVarA.Q).f4342a, hVar, axVar)) != null) {
                    int iC2 = com.google.android.libraries.navigation.internal.pp.b.c(aiVarA.W, aiVarA.X, aiVarA.Y);
                    bVar.f32285e = eoVarG.f4994b;
                    bVar.f32286f = eoVarG.f4995c;
                    bVar.f32287g = eoVarG.f4996d;
                    bVar.f32288h = eoVarG.f4997e;
                    bVar.f32289i = iC2;
                    bVar.f32283c = true;
                    list.add(eoVarG);
                }
            }
            int i9 = aiVarA.H;
            if (z6) {
                boolean z7 = aiVarA.f32376d;
            }
        }
        this.f4082m = false;
    }

    public final void i(float f7) {
        e(this.f4078i, this.f4073d, f7);
    }

    public final void j(float f7) {
        e(this.f4079j, this.f4074e, f7);
    }

    public ai(bx bxVar, com.google.android.libraries.navigation.internal.acg.an anVar) {
        this.f4070a = new com.google.android.libraries.navigation.internal.pp.c();
        this.f4072c = new ah(64);
        this.f4073d = new ah(16);
        this.f4074e = new ah(16);
        this.f4075f = new ah(4);
        this.f4076g = new ArrayList();
        this.f4077h = new ArrayList();
        this.f4078i = new ArrayList();
        this.f4079j = new ArrayList();
        this.f4080k = new ArrayList();
        this.f4081l = new HashMap();
        this.f4082m = false;
        this.f4071b = "tile at " + bxVar.toString() + ", tileType " + anVar.name();
    }
}
