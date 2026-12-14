package com.google.android.libraries.navigation.internal.pz;

import android.opengl.GLES20;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.dx;
import com.google.android.libraries.geo.mapcore.renderer.eh;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.navigation.internal.ps.bm;
import com.google.android.libraries.navigation.internal.ps.bn;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends j {
    private final ev[] A;
    private List B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.internal.vector.gl.p f33093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f33094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33095c;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Object f33096y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Set f33097z;

    public d(com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.geo.mapcore.renderer.af afVar) {
        super(agVar, afVar);
        this.f33096y = new Object();
        this.f33097z = new HashSet();
        this.A = new ev[8];
        this.B = new ArrayList();
        this.f33094b = new ArrayList();
    }

    private final void q(ev evVar) {
        if (evVar == null || this.f4528l == null || this.f33097z.contains(evVar)) {
            return;
        }
        evVar.b(this.f4528l);
        this.f33097z.add(evVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am
    public final void A(int i7, ev evVar) {
        if (this.f4535s) {
            dx dxVar = dx.INVALID;
            ev evVar2 = this.A[i7];
            if (evVar2 == evVar) {
                return;
            }
            if (evVar2 != null && this.f33097z.contains(evVar2)) {
                this.f33097z.remove(evVar2);
                evVar2.c(false);
            }
            this.f33097z.add(evVar);
            br brVar = this.f4528l;
            ar.q(brVar);
            evVar.b(brVar);
        }
        this.A[i7] = evVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.j, com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final void F(com.google.android.libraries.geo.mapcore.renderer.ak akVar, com.google.android.libraries.geo.mapcore.renderer.ak akVar2, com.google.android.libraries.geo.mapcore.renderer.w wVar) {
        GLES20.glEnable(2884);
        GLES20.glCullFace(AnalyticsListener.EVENT_AUDIO_CODEC_ERROR);
        synchronized (this.f33096y) {
            try {
                int size = this.f33094b.size();
                this.f33095c = 0;
                while (this.f33095c < size) {
                    super.F(akVar, akVar2, wVar);
                    this.f33095c++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        GLES20.glDisable(2884);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final ev c(int i7) {
        eh ehVarV;
        br brVar;
        eh ehVarH = null;
        if (i7 >= 0 && i7 < 8) {
            ev evVar = this.A[i7];
            if (evVar != null) {
                q(evVar);
                return evVar;
            }
            if (!this.f33094b.isEmpty()) {
                com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = ((c) this.f33094b.get(this.f33095c)).f33089a[i7];
                com.google.android.libraries.geo.mapcore.internal.vector.gl.p pVar = this.f33093a;
                if (pVar == null || nVar == null || nVar.c()) {
                    ehVarV = null;
                } else {
                    ar.q(pVar);
                    ehVarV = pVar.v(nVar);
                }
                if (ehVarV != null || (brVar = this.f4528l) == null) {
                    ehVarH = ehVarV;
                } else if (i7 == 1 || i7 == 2) {
                    ehVarH = brVar.h(com.google.android.libraries.navigation.internal.qa.c.f33193i);
                } else if (i7 == 3) {
                    ehVarH = brVar.h(com.google.android.libraries.navigation.internal.qa.c.L);
                }
                q(ehVarH);
            }
        }
        return ehVarH;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final void d(boolean z6) {
        super.d(z6);
        Iterator it = this.f33097z.iterator();
        while (it.hasNext()) {
            ((ev) it.next()).c(z6);
        }
        this.f33097z.clear();
    }

    public final void e(float f7) {
        int i7;
        Iterator it = this.B.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.ps.ai aiVarF = ((bn) it.next()).f((int) f7);
            iMax = Math.max(iMax, (this.C ? aiVarF.f32386n : aiVarF.f32387o).length);
        }
        ArrayList arrayList = new ArrayList(iMax);
        int size = this.B.size();
        for (int i8 = 0; i8 < iMax && i8 < 4; i8++) {
            c cVar = new c();
            arrayList.add(cVar);
            bm bmVar = null;
            for (int i9 = 0; i9 < size && i9 < 8; i9++) {
                com.google.android.libraries.navigation.internal.ps.ai aiVarF2 = ((bn) this.B.get(i9)).f((int) f7);
                bm[] bmVarArr = this.C ? aiVarF2.f32386n : aiVarF2.f32387o;
                int length = bmVarArr.length;
                if (length > 0 && i8 < length) {
                    bm bmVar2 = bmVarArr[i8];
                    float[] fArr = cVar.f33090b;
                    float f8 = bmVar2.f32543d;
                    fArr[i9] = f8;
                    if (f8 != 0.0f) {
                        bmVar = bmVar2;
                    }
                }
            }
            if (bmVar != null) {
                int i10 = bmVar.f32546g;
                while (true) {
                    i7 = bmVar.f32545f;
                    if (i7 / i10 <= 64) {
                        break;
                    } else {
                        i10 += i10;
                    }
                }
                cVar.f33092d = i10;
                cVar.f33091c = i7 == 0 ? 1.0f : i7;
                com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = bmVar.f32549j;
                com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar2 = bmVar.f32550k;
                com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar3 = bmVar.f32548i;
                com.google.android.libraries.geo.mapcore.internal.vector.gl.n[] nVarArr = cVar.f33089a;
                nVarArr[1] = nVar;
                nVarArr[2] = nVar2;
                nVarArr[3] = nVar3;
            }
        }
        synchronized (this.f33096y) {
            this.f33094b = arrayList;
        }
    }

    public final void f(List list, boolean z6) {
        this.B = list;
        this.C = z6;
        if (list.size() != 1) {
            return;
        }
        bn bnVar = (bn) list.get(0);
        if (bnVar.b() == 1) {
            com.google.android.libraries.navigation.internal.ps.ai aiVarD = bnVar.d();
            for (bm bmVar : this.C ? aiVarD.f32386n : aiVarD.f32387o) {
                if (bmVar.f32543d != 0.0f && (bmVar.c() || bmVar.f32548i != com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b)) {
                    return;
                }
            }
        }
    }
}
