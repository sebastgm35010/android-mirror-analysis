package com.google.android.libraries.navigation.internal.ea;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import androidx.tracing.Trace;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.geo.mapcore.renderer.ag;
import com.google.android.libraries.navigation.internal.abd.bj;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.ar;
import com.google.android.libraries.navigation.internal.ace.ay;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.afa.bz;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.nu.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nw.h f23613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final v f23614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Resources f23615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f23616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f23617e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bz f23618f = new bz();

    public z(Resources resources, com.google.android.libraries.navigation.internal.nw.h hVar, com.google.android.libraries.navigation.internal.p003if.h hVar2) {
        this.f23615c = resources;
        this.f23613a = hVar;
        this.f23614b = new v(new com.google.android.libraries.navigation.internal.nt.j(hVar.f29671d), resources);
        new v(com.google.android.libraries.navigation.internal.nt.l.f29464a, resources);
        this.f23616d = hVar2;
    }

    public final synchronized x a(int i7) {
        x xVar = (x) this.f23618f.p(i7);
        if (xVar != null) {
            return xVar;
        }
        final com.google.android.libraries.geo.mapcore.renderer.k kVar = new com.google.android.libraries.geo.mapcore.renderer.k(this.f23615c, i7);
        x xVar2 = new x(((com.google.android.libraries.geo.mapcore.renderer.g) kVar.b()).f5082a, bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.ea.t
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f23601a.f23613a.f29671d.o(kVar, k.f23554a);
            }
        }));
        this.f23618f.a(i7, xVar2);
        return xVar2;
    }

    public final Object b(com.google.android.libraries.navigation.internal.nt.c cVar, v vVar, int i7, int i8, int i9, int i10, int i11, int i12) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) vVar.f23607b.getDrawable(i11);
        BitmapDrawable bitmapDrawable2 = (BitmapDrawable) vVar.f23607b.getDrawable(i12);
        Bitmap bitmap = bitmapDrawable.getBitmap();
        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        double height2 = bitmap2.getHeight();
        Bitmap bitmapCopy = bitmap2.copy(Bitmap.Config.ARGB_8888, true);
        new Canvas(bitmapCopy).drawBitmap(bitmap, (float) ((((double) bitmap2.getWidth()) * 0.5d) - (((double) width) * 0.5d)), (float) ((height2 * 0.5d) - (((double) height) * 0.5d)), (Paint) null);
        Object objF = vVar.f23606a.f(bitmapCopy);
        vVar.f23610e.add(objF);
        Object objB = vVar.b(i8, i9);
        Object objA = vVar.a(i10);
        dw dwVarC = cVar.c();
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar = (ed) dwVarC.f15117b;
        ed edVar2 = ed.f11866a;
        edVar.f11868b |= 32768;
        edVar.f11880n = c.a(5);
        dq dqVarB = cVar.b(objA);
        dqVarB.d(cVar.a(objF));
        Cdo cdoA = cVar.a(objB);
        String strValueOf = String.valueOf(this.f23615c.getString(i7));
        if (!cdoA.f15117b.G()) {
            cdoA.x();
        }
        String strConcat = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR.concat(strValueOf);
        dp dpVar = (dp) cdoA.f15117b;
        dp dpVar2 = dp.f11800a;
        dpVar.f11802b |= 1;
        dpVar.f11803c = strConcat;
        dqVarB.d(cdoA);
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar3 = (ed) dwVarC.f15117b;
        dt dtVar = (dt) dqVarB.v();
        dtVar.getClass();
        edVar3.f11869c = dtVar;
        edVar3.f11868b |= 1;
        com.google.android.libraries.navigation.internal.ace.c cVar2 = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.b bVar = com.google.android.libraries.navigation.internal.ace.b.BOTTOM;
        if (!cVar2.f15117b.G()) {
            cVar2.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar2.f15117b;
        dVar.f11760d = bVar.f11546j;
        dVar.f11758b |= 2;
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar4 = (ed) dwVarC.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar2.v();
        dVar2.getClass();
        edVar4.f11871e = dVar2;
        edVar4.f11868b |= 8;
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar5 = (ed) dwVarC.f15117b;
        edVar5.f11868b |= 128;
        edVar5.f11874h = 3;
        bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
        com.google.android.libraries.navigation.internal.acj.v vVar2 = (com.google.android.libraries.navigation.internal.acj.v) com.google.android.libraries.navigation.internal.acj.x.f13031a.q();
        if (!vVar2.f15117b.G()) {
            vVar2.x();
        }
        com.google.android.libraries.navigation.internal.acj.x.c((com.google.android.libraries.navigation.internal.acj.x) vVar2.f15117b);
        dwVarC.E(bhVar, (com.google.android.libraries.navigation.internal.acj.x) vVar2.v());
        return cVar.e();
    }

    public final synchronized void c() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("destroyAllStyles");
        try {
            gi giVarListIterator = this.f23618f.values().listIterator();
            while (giVarListIterator.hasNext()) {
                this.f23613a.f29671d.k((an) ((x) giVarListIterator.next()).f23612b.a());
            }
            this.f23618f.clear();
            Iterator it = this.f23617e.values().iterator();
            while (it.hasNext()) {
                this.f23613a.f29671d.k((an) ((br) it.next()).a());
            }
            this.f23617e.clear();
            v vVar = this.f23614b;
            em emVar = new em();
            emVar.j(vVar.f23608c.values());
            emVar.j(vVar.f23609d.values());
            emVar.j(vVar.f23610e);
            vVar.f23608c.clear();
            vVar.f23609d.clear();
            vVar.f23610e.clear();
            nk it2 = emVar.g().iterator();
            while (it2.hasNext()) {
                this.f23613a.f29671d.k((an) it2.next());
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void d(k kVar, int i7) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("updateImageEntity");
        try {
            x xVarA = a(i7);
            int i8 = xVarA.f23611a;
            an anVar = (an) xVarA.f23612b.a();
            kVar.f23557d = i8;
            kVar.f23556c = true;
            ((com.google.android.libraries.navigation.internal.nu.j) kVar.f23555b.a()).b(anVar);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final boolean e() {
        boolean z6 = ((bj) this.f23616d.b()).f10015c;
        return false;
    }

    public final k f(int i7, String str, int i8) {
        x xVarA = a(i7);
        return new k(this.f23613a.f29668a, str, xVarA.f23611a, i(xVarA, i8));
    }

    public final k g(String str, final int i7) {
        return new k(this.f23613a.f29668a, str, 1, bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.ea.s
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                int i8 = k.f23554a;
                fv fvVar = (fv) fy.f12099a.q();
                da daVar = (da) db.f11764a.q();
                if (!daVar.f15117b.G()) {
                    daVar.x();
                }
                db dbVar = (db) daVar.f15117b;
                dbVar.f11766b |= 1;
                dbVar.f11767c = 0;
                ar arVar = (ar) ay.f11519a.q();
                if (!arVar.f15117b.G()) {
                    arVar.x();
                }
                bi biVar = arVar.f15117b;
                ay ayVar = (ay) biVar;
                ayVar.f11521b |= 2;
                ayVar.f11525f = -1;
                if (!biVar.G()) {
                    arVar.x();
                }
                bi biVar2 = arVar.f15117b;
                ay ayVar2 = (ay) biVar2;
                ayVar2.f11521b |= 8;
                ayVar2.f11527h = true;
                if (!biVar2.G()) {
                    arVar.x();
                }
                bi biVar3 = arVar.f15117b;
                ay ayVar3 = (ay) biVar3;
                ayVar3.f11521b |= 16;
                ayVar3.f11528i = false;
                if (!biVar3.G()) {
                    arVar.x();
                }
                bi biVar4 = arVar.f15117b;
                ay ayVar4 = (ay) biVar4;
                ayVar4.f11521b |= 4;
                ayVar4.f11526g = i8;
                if (!biVar4.G()) {
                    arVar.x();
                }
                ay ayVar5 = (ay) arVar.f15117b;
                ayVar5.f11521b |= 32;
                ayVar5.f11529j = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAABHNCSVQICAgIfAhkiAAAAAlwSFlzAAAOxAAADsQBlSsOGwAAAA1JREFUCJljYGBgYAAAAAUAAYehTtQAAAAASUVORK5CYII=";
                if (!daVar.f15117b.G()) {
                    daVar.x();
                }
                z zVar = this.f23599a;
                int i9 = i7;
                db dbVar2 = (db) daVar.f15117b;
                ay ayVar6 = (ay) arVar.v();
                ayVar6.getClass();
                dbVar2.f11768d = ayVar6;
                dbVar2.f11766b |= 2;
                fvVar.c(daVar);
                fy fyVar = (fy) fvVar.v();
                com.google.android.libraries.navigation.internal.nw.h hVar = zVar.f23613a;
                com.google.android.libraries.navigation.internal.nu.j jVarD = hVar.d(0.0d, 0.0d, 8, 2.0f, true, hVar.f29671d.a(fyVar), false, false, 3, c.a(i9), 0);
                com.google.android.libraries.navigation.internal.nu.i iVarC = jVarD.c();
                iVarC.d(1.0f, com.google.android.libraries.navigation.internal.nu.h.PIXEL);
                jVarD.d(iVarC);
                return jVarD;
            }
        }));
    }

    public final aa h(int i7, final boolean z6, final ag agVar, final int i8) {
        final br brVarA;
        final int color = this.f23615c.getColor(i7);
        a aVar = new a(color, z6);
        synchronized (this) {
            try {
                if (this.f23617e.containsKey(aVar)) {
                    brVarA = (br) this.f23617e.get(aVar);
                } else {
                    brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.ea.q
                        @Override // com.google.android.libraries.navigation.internal.ya.br
                        public final Object a() {
                            int i9 = color;
                            int iArgb = Color.argb(255, Color.red(i9), Color.green(i9), Color.blue(i9));
                            fv fvVar = (fv) fy.f12099a.q();
                            da daVar = (da) db.f11764a.q();
                            if (!daVar.f15117b.G()) {
                                daVar.x();
                            }
                            ag agVar2 = agVar;
                            db dbVar = (db) daVar.f15117b;
                            dbVar.f11766b |= 1;
                            dbVar.f11767c = 0;
                            ar arVar = (ar) ay.f11519a.q();
                            int iA = agVar2.a();
                            if (!arVar.f15117b.G()) {
                                arVar.x();
                            }
                            bi biVar = arVar.f15117b;
                            ay ayVar = (ay) biVar;
                            ayVar.f11521b |= 4;
                            ayVar.f11526g = iA;
                            if (!biVar.G()) {
                                arVar.x();
                            }
                            bi biVar2 = arVar.f15117b;
                            ay ayVar2 = (ay) biVar2;
                            ayVar2.f11521b |= 2;
                            ayVar2.f11525f = i9;
                            if (!biVar2.G()) {
                                arVar.x();
                            }
                            boolean z7 = z6;
                            bi biVar3 = arVar.f15117b;
                            ay ayVar3 = (ay) biVar3;
                            ayVar3.f11521b |= 16;
                            ayVar3.f11528i = z7;
                            boolean z8 = !z7;
                            if (!biVar3.G()) {
                                arVar.x();
                            }
                            ay ayVar4 = (ay) arVar.f15117b;
                            ayVar4.f11521b |= 8;
                            ayVar4.f11527h = z8;
                            hy hyVar = (hy) hz.f12260a.q();
                            if (!hyVar.f15117b.G()) {
                                hyVar.x();
                            }
                            bi biVar4 = hyVar.f15117b;
                            hz hzVar = (hz) biVar4;
                            hzVar.f12262b |= 1;
                            hzVar.f12263c = iArgb;
                            if (!biVar4.G()) {
                                hyVar.x();
                            }
                            hz hzVar2 = (hz) hyVar.f15117b;
                            hzVar2.f12262b |= 8;
                            hzVar2.f12265e = 1;
                            arVar.c(hyVar);
                            if (!daVar.f15117b.G()) {
                                daVar.x();
                            }
                            z zVar = this.f23591a;
                            db dbVar2 = (db) daVar.f15117b;
                            ay ayVar5 = (ay) arVar.v();
                            ayVar5.getClass();
                            dbVar2.f11768d = ayVar5;
                            dbVar2.f11766b |= 2;
                            fvVar.c(daVar);
                            return zVar.f23613a.f29671d.a((fy) fvVar.v());
                        }
                    });
                    this.f23617e.put(aVar, brVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.libraries.navigation.internal.nw.h hVar = this.f23613a;
        return new aa(hVar.f29668a, bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.ea.r
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.nu.j jVarD = this.f23595a.f23613a.d(0.0d, 0.0d, 100, 2.0f, false, (an) brVarA.a(), false, z6, 3, c.a(i8), 0);
                com.google.android.libraries.navigation.internal.nu.i iVarC = jVarD.c();
                iVarC.d(100.0f, com.google.android.libraries.navigation.internal.nu.h.PIXEL);
                jVarD.d(iVarC);
                return jVarD;
            }
        }));
    }

    public final br i(final x xVar, final int i7) {
        return bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.ea.u
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f23603a.f23613a.d(0.0d, 0.0d, 4, 2.0f, true, (an) xVar.f23612b.a(), false, false, 3, c.a(i7), 0);
            }
        });
    }
}
