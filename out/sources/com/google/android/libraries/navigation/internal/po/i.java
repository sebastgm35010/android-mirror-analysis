package com.google.android.libraries.navigation.internal.po;

import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.w;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.v;
import com.google.android.libraries.navigation.internal.yc.ce;

/* JADX INFO: loaded from: classes4.dex */
final class i implements Runnable, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f32245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aw f32246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bx f32247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pq.f f32248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f32249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bw f32250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f32251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f32252h;

    public i(j jVar, w wVar, aw awVar, bx bxVar, com.google.android.libraries.navigation.internal.pq.f fVar, v vVar, bw bwVar, boolean z6) {
        this.f32245a = jVar;
        this.f32246b = awVar;
        this.f32247c = bxVar;
        this.f32248d = fVar;
        this.f32249e = vVar;
        this.f32250f = bwVar;
        this.f32251g = z6;
        if (wVar == null) {
            this.f32252h = 0.0f;
            return;
        }
        z zVarB = bxVar.b();
        int iN = zVarB.f3783a - wVar.n();
        float fO = zVarB.f3784b - wVar.o();
        float f7 = iN;
        this.f32252h = (f7 * f7) + (fO * fO);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        i iVar = (i) obj;
        return ce.h(Boolean.compare(j.v(iVar.f32246b), j.v(this.f32246b))).e(this.f32246b, iVar.f32246b).b(this.f32252h, iVar.f32252h).a();
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f32245a.r(this.f32247c, this.f32248d, this.f32249e, this.f32250f, this.f32251g);
    }
}
