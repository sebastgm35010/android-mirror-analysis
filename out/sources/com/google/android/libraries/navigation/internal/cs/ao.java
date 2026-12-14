package com.google.android.libraries.navigation.internal.cs;

import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.bs.cg;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ao implements com.google.android.libraries.navigation.internal.pt.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f21933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f21934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f21935c = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f21936d = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.bg f21937e = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f21938f = new float[8];

    public ao(Rect rect, List list) {
        this.f21934b = rect;
        this.f21933a = list;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.navigation.internal.ny.j jVarA = qVar.f32914i.a(qVar.f32913h, fVar, zVar, bVar);
        if (jVarA == null) {
            return 0.5f;
        }
        com.google.android.libraries.navigation.internal.ny.d dVar = (com.google.android.libraries.navigation.internal.ny.d) jVarA;
        this.f21935c.e(dVar.f29691a, dVar.f29692b, dVar.f29693c, dVar.f29694d);
        Iterator it = this.f21933a.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            com.google.android.libraries.geo.mapcore.api.model.r rVarN = ((cg) it.next()).n();
            if (rVarN != null) {
                if (com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, com.google.android.libraries.geo.mapcore.api.model.z.z(rVarN), this.f21937e, this.f21938f)) {
                    this.f21936d.e(this.f21937e.f3713b - (this.f21934b.width() / 2.0f), this.f21937e.f3714c - this.f21934b.height(), this.f21937e.f3713b + (this.f21934b.width() / 2.0f), this.f21937e.f3714c);
                    if (this.f21935c.g(this.f21936d)) {
                        i7++;
                    }
                }
            }
        }
        if (this.f21933a.isEmpty()) {
            return 0.0f;
        }
        return i7 / this.f21933a.size();
    }
}
