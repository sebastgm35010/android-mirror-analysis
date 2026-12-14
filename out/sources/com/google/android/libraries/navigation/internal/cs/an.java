package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class an implements com.google.android.libraries.navigation.internal.pt.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f21928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bs.bn f21929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f21930c = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.bg f21931d = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f21932e = new float[8];

    public an(er erVar, com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        this.f21928a = erVar;
        this.f21929b = bnVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.navigation.internal.ny.j jVarA = qVar.f32914i.a(qVar.f32913h, fVar, zVar, bVar);
        if (jVarA == null) {
            return 0.5f;
        }
        com.google.android.libraries.navigation.internal.ny.d dVar = (com.google.android.libraries.navigation.internal.ny.d) jVarA;
        this.f21930c.e(dVar.f29691a, dVar.f29692b, dVar.f29693c, dVar.f29694d);
        er erVar = this.f21928a;
        int i7 = 0;
        for (int i8 = 0; i8 < ((lr) erVar).f40144c; i8++) {
            com.google.android.libraries.navigation.internal.bs.bn bnVar = (com.google.android.libraries.navigation.internal.bs.bn) erVar.get(i8);
            com.google.android.libraries.geo.mapcore.api.model.z zVar2 = bnVar.f21035c;
            if (!bnVar.equals(this.f21929b) && com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, zVar2, this.f21931d, this.f21932e) && ((bnVar.f21036d != com.google.android.libraries.navigation.internal.zp.l.MANEUVER_UNKNOWN || bnVar.f21048p.toString().trim().length() != 0) && this.f21930c.f(this.f21931d))) {
                i7++;
            }
        }
        if (this.f21928a.isEmpty()) {
            return 0.0f;
        }
        return i7 / ((lr) this.f21928a).f40144c;
    }
}
