package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ax implements com.google.android.libraries.navigation.internal.pt.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f21966a = new float[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pt.o f21968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final au f21969d;

    public ax(boolean z6, au auVar, List list, ao aoVar, p pVar) {
        this.f21967b = z6;
        this.f21969d = auVar;
        com.google.android.libraries.navigation.internal.pt.x xVar = new com.google.android.libraries.navigation.internal.pt.x(auVar.f21955a, list, 10.0f, 0.3f);
        com.google.android.libraries.navigation.internal.pt.ah.a aVar = new com.google.android.libraries.navigation.internal.pt.ah.a();
        aVar.c(new com.google.android.libraries.navigation.internal.pt.ac());
        aVar.c(new com.google.android.libraries.navigation.internal.pt.ab());
        aVar.c(new com.google.android.libraries.navigation.internal.pt.w());
        aVar.c(aoVar);
        aVar.b(0, new com.google.android.libraries.navigation.internal.pt.aa(), 0.5f);
        aVar.b(85, xVar, 0.99f);
        aVar.c(pVar);
        aVar.e(10, new com.google.android.libraries.navigation.internal.pt.v());
        aVar.e(5, new com.google.android.libraries.navigation.internal.pt.u());
        if (auVar.f21956b) {
            aVar.b(10, new com.google.android.libraries.navigation.internal.pt.s(), 0.5f);
        } else {
            aVar.c(new com.google.android.libraries.navigation.internal.pt.s());
        }
        this.f21968c = aVar.a();
    }

    public static ax b(au auVar, ao aoVar) {
        int i7 = er.f39868d;
        return new ax(true, auVar, lr.f40142a, aoVar, p.f22091a);
    }

    private final boolean c(com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar, com.google.android.libraries.navigation.internal.pt.p pVar) {
        com.google.android.libraries.navigation.internal.ny.j jVarA;
        if (!com.google.android.libraries.navigation.internal.oj.j.m(qVar.f32910e, zVar, this.f21966a) || (jVarA = qVar.f32914i.a(qVar.f32913h, fVar, zVar, bVar)) == null) {
            return false;
        }
        com.google.android.libraries.navigation.internal.ny.d dVar = (com.google.android.libraries.navigation.internal.ny.d) jVarA;
        qVar.f32911f.b(qVar.f32906a, new com.google.android.libraries.navigation.internal.pi.a(dVar.f29691a, dVar.f29692b, dVar.f29693c, dVar.f29694d));
        if (this.f21967b) {
            qVar.f32911f.f32899b.add(this.f21969d.f21955a);
        }
        pVar.a(zVar);
        pVar.f32905b = bVar;
        this.f21969d.f21957c = Float.valueOf(((com.google.android.libraries.navigation.internal.nz.b) qVar.f32913h.g()).f29705e);
        return true;
    }

    private final boolean d(com.google.android.libraries.navigation.internal.qo.c cVar) {
        Float f7 = this.f21969d.f21957c;
        return f7 != null && f7.floatValue() - ((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29705e >= 2.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.pt.r
    public final boolean a(com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.navigation.internal.pt.p pVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarA;
        if (!d(qVar.f32913h)) {
            com.google.android.libraries.geo.mapcore.api.model.z zVarA2 = qVar.a();
            com.google.android.libraries.navigation.internal.ace.b bVar = qVar.f32909d;
            if (zVarA2 != null && this.f21968c.a(fVar, qVar, zVarA2, bVar) > 0.8f && c(qVar, fVar, zVarA2, bVar, pVar)) {
                return true;
            }
        }
        if (!d(qVar.f32913h) && (zVarA = qVar.a()) != null) {
            com.google.android.libraries.navigation.internal.ace.b bVar2 = qVar.f32909d;
            er erVar = qVar.f32912g;
            int size = erVar.size();
            com.google.android.libraries.navigation.internal.ace.b bVar3 = bVar2;
            float f7 = 0.0f;
            for (int i7 = 0; i7 < size; i7++) {
                com.google.android.libraries.navigation.internal.ace.b bVar4 = (com.google.android.libraries.navigation.internal.ace.b) erVar.get(i7);
                if (bVar4 != qVar.f32909d) {
                    float fA = this.f21968c.a(fVar, qVar, zVarA, bVar4);
                    if (fA > f7) {
                        bVar3 = bVar4;
                    }
                    if (fA > f7) {
                        f7 = fA;
                    }
                }
            }
            if (f7 > 0.8f && c(qVar, fVar, zVarA, bVar3, pVar)) {
                return true;
            }
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVarA3 = qVar.a();
        com.google.android.libraries.navigation.internal.ace.b bVar5 = qVar.f32909d;
        aw awVar = new aw(qVar.f32910e, this.f21969d.f21955a, bVar5, qVar.f32912g);
        com.google.android.libraries.geo.mapcore.api.model.z zVar = zVarA3;
        com.google.android.libraries.navigation.internal.ace.b bVar6 = bVar5;
        float f8 = 0.0f;
        while (awVar.hasNext()) {
            av next = awVar.next();
            float fA2 = this.f21968c.a(fVar, qVar, next.f21958a, next.f21959b);
            if (fA2 > f8) {
                zVar = next.f21958a;
                bVar6 = next.f21959b;
                if (fA2 > 0.8f) {
                    return c(qVar, fVar, zVar, bVar6, pVar);
                }
                f8 = fA2;
            }
        }
        if (f8 > 0.0f) {
            com.google.android.libraries.navigation.internal.ya.ar.q(zVar);
            if (c(qVar, fVar, zVar, bVar6, pVar)) {
                return true;
            }
        }
    }
}
